package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.PedestalBlockEntity;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.recipe.AltarInfusionRecipe;
import net.corstagamingmods.mystictools.recipe.AltarInfusionRecipeInput;
import net.corstagamingmods.mystictools.recipe.CustomRecipes;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MysticAltarBlockEntity extends BlockEntity {

    public final ItemStackHandler inventory = new ItemStackHandler(1) {
        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }

        @Override
        protected void onContentsChanged(int slot) {
            syncToClient();
        }
    };

    private long storedEnergy = 0L;
    private int progress = 0;
    private int maxProgress = 100;
    private boolean crafting = false;
    private boolean autoStart = false;
    private boolean wasRedstonePowered = false;
    private boolean pickedUpByWrench = false;

    // Hook for your future Wireless Energy Crystal system
    private boolean wirelessCrystalLinked = false;

    public MysticAltarBlockEntity(BlockPos pos, BlockState state) {
        super(CustomBlockEntities.MYSTIC_ALTAR_BE.get(), pos, state);
    }

    public boolean isCrafting() { return crafting; }
    public int getProgress() { return progress; }
    public int getMaxProgress() { return Math.max(1, maxProgress); }
    public boolean isAutoStart() { return autoStart; }
    public long getStoredEnergy() { return storedEnergy; }
    public long getMaxEnergyCapacity() { return MachinesConfig.ALTAR_BASE_CAPACITY.get(); }
    public boolean isPickedUpByWrench() { return pickedUpByWrench; }
    public void setPickedUpByWrench(boolean pickedUpByWrench) { this.pickedUpByWrench = pickedUpByWrench; }
    public void setWirelessCrystalLinked(boolean linked) { this.wirelessCrystalLinked = linked; setChanged(); }

    public void toggleAutoStart(@Nullable Player player) {
        this.autoStart = !this.autoStart;
        syncToClient();
        if (player != null) {
            player.displayClientMessage(
                    Component.literal("Altar Mode: ").withStyle(ChatFormatting.GRAY)
                            .append(Component.literal(autoStart ? "Auto-Start" : "Manual / Redstone")
                                    .withStyle(autoStart ? ChatFormatting.GREEN : ChatFormatting.AQUA, ChatFormatting.BOLD)),
                    true
            );
        }
    }

    public void syncToClient() {
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    // --- Sided Capabilities (Item & Energy) ---
    public IItemHandler getItemHandler(@Nullable Direction side) {
        return new IItemHandler() {
            @Override public int getSlots() { return 1; }
            @Override public ItemStack getStackInSlot(int slot) { return inventory.getStackInSlot(0); }
            @Override public int getSlotLimit(int slot) { return 1; }
            @Override public boolean isItemValid(int slot, ItemStack stack) { return !crafting; }

            @Override
            public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
                if (crafting || stack.isEmpty() || !inventory.getStackInSlot(0).isEmpty()) return stack;
                if (!simulate) {
                    inventory.setStackInSlot(0, stack.copyWithCount(1));
                }
                return stack.copyWithCount(stack.getCount() - 1);
            }

            @Override
            public ItemStack extractItem(int slot, int amount, boolean simulate) {
                // Prevent pipes from pulling the center catalyst out mid-ritual!
                if (crafting || amount <= 0 || inventory.getStackInSlot(0).isEmpty()) return ItemStack.EMPTY;
                ItemStack out = inventory.getStackInSlot(0).copyWithCount(1);
                if (!simulate) {
                    inventory.setStackInSlot(0, ItemStack.EMPTY);
                }
                return out;
            }
        };
    }

    public IEnergyStorage getEnergyStorage(@Nullable Direction side) {
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                if (toReceive <= 0) return 0;
                long cap = getMaxEnergyCapacity();
                long maxIn = MachinesConfig.ALTAR_MAX_TRANSFER.get();
                long accepted = Math.min(cap - storedEnergy, Math.min(maxIn, (long) toReceive));
                if (!simulate && accepted > 0L) {
                    storedEnergy += accepted;
                    setChanged();
                }
                return (int) Math.min(Integer.MAX_VALUE, accepted);
            }

            @Override public int extractEnergy(int maxExtract, boolean simulate) { return 0; }
            @Override public int getEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, storedEnergy); }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, getMaxEnergyCapacity()); }
            @Override public boolean canExtract() { return false; }
            @Override public boolean canReceive() { return true; }
        };
    }

    /** Direct long-energy injection helper for your future Wireless Energy Crystals! */
    public long receiveLongEnergy(long amount, boolean simulate) {
        if (amount <= 0L) return 0L;
        long accepted = Math.min(getMaxEnergyCapacity() - storedEnergy, amount);
        if (!simulate && accepted > 0L) {
            storedEnergy += accepted;
            setChanged();
        }
        return accepted;
    }

    // --- Scanning Surrounding Pedestals & Fluid Tanks ---
    public List<PedestalBlockEntity> findNearbyPedestals() {
        List<PedestalBlockEntity> list = new ArrayList<>();
        if (level == null) return list;
        int r = MachinesConfig.ALTAR_SCAN_RADIUS.get();
        for (BlockPos p : BlockPos.betweenClosed(worldPosition.offset(-r, -1, -r), worldPosition.offset(r, 2, r))) {
            if (p.equals(worldPosition)) continue;
            if (level.getBlockEntity(p) instanceof PedestalBlockEntity ped) {
                list.add(ped);
            }
        }
        return list;
    }

    public List<FluidTankBlockEntity> findNearbyFluidTanks() {
        List<FluidTankBlockEntity> list = new ArrayList<>();
        if (level == null) return list;
        int r = MachinesConfig.ALTAR_SCAN_RADIUS.get();
        for (BlockPos p : BlockPos.betweenClosed(worldPosition.offset(-r, -1, -r), worldPosition.offset(r, 2, r))) {
            if (p.equals(worldPosition)) continue;
            if (level.getBlockEntity(p) instanceof FluidTankBlockEntity tank) {
                list.add(tank);
            }
        }
        return list;
    }

    private AltarInfusionRecipeInput buildRecipeInput(List<PedestalBlockEntity> pedestals, List<FluidTankBlockEntity> tanks) {
        ItemStack[] pedItems = new ItemStack[pedestals.size()];
        for (int i = 0; i != pedestals.size(); i++) {
            pedItems[i] = pedestals.get(i).inventory.getStackInSlot(0);
        }

        List<FluidStack> fluids = new ArrayList<>();
        for (FluidTankBlockEntity tank : tanks) {
            IFluidHandler handler = tank.getSidedFluid(null);
            if (handler != null && !handler.getFluidInTank(0).isEmpty()) {
                fluids.add(handler.getFluidInTank(0).copy());
            }
        }

        return new AltarInfusionRecipeInput(
                inventory.getStackInSlot(0),
                pedItems,
                fluids.toArray(new FluidStack[0]),
                wirelessCrystalLinked
        );
    }

    public @Nullable AltarInfusionRecipe findMatchingRecipe() {
        if (level == null || inventory.getStackInSlot(0).isEmpty()) return null;
        var pedestals = findNearbyPedestals();
        var tanks = findNearbyFluidTanks();
        AltarInfusionRecipeInput input = buildRecipeInput(pedestals, tanks);

        for (var holder : level.getRecipeManager().getAllRecipesFor(CustomRecipes.ALTAR_INFUSION_TYPE.get())) {
            if (holder.value().matches(input, level)) {
                return holder.value();
            }
        }
        return null;
    }
    // --- Trigger Crafting (Called by Right-Click, Redstone Pulse, Auto-Start, or AE2/RS Altar Bridge!) ---
    public boolean tryStartCraft(@Nullable Player player) {
        if (level == null || level.isClientSide() || crafting) return false;
        ItemStack center = inventory.getStackInSlot(0);
        if (center.isEmpty()) return false;
        AltarInfusionRecipe recipe = findMatchingRecipe();
        if (recipe == null) {
            if (player != null) {
                reportMissingRequirements(player, center);
            }
            return false;
        }
        if (storedEnergy < recipe.energyCost()) {
            if (player != null) {
                player.displayClientMessage(
                        Component.literal(String.format("Insufficient Energy: %,d / %,d FE", storedEnergy, recipe.energyCost()))
                                .withStyle(ChatFormatting.RED),
                        true
                );
            }
            return false;
        }
        this.crafting = true;
        this.progress = 0;
        this.maxProgress = Math.max(1, recipe.craftTime());
        level.playSound(null, worldPosition, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 0.8F, 1.2F);
        syncToClient();
        return true;
    }
    private void reportMissingRequirements(Player player, ItemStack center) {
        if (level == null) return;
        for (var holder : level.getRecipeManager().getAllRecipesFor(CustomRecipes.ALTAR_INFUSION_TYPE.get())) {
            AltarInfusionRecipe r = holder.value();
            if (!r.center().test(center)) continue;
            if (r.requireCrystal() && !wirelessCrystalLinked) {
                player.displayClientMessage(Component.literal("Requires Wireless Energy Crystal Link!").withStyle(ChatFormatting.LIGHT_PURPLE), true);
                return;
            }
            if (!r.fluids().isEmpty()) {
                FluidStack f = r.fluids().get(0);
                player.displayClientMessage(
                        Component.literal("Missing Pedestal items or Fluid (" + f.getAmount() + " mB " + f.getHoverName().getString() + ")")
                                .withStyle(ChatFormatting.YELLOW),
                        true
                );
                return;
            }
            player.displayClientMessage(Component.literal("Missing required Pedestal items!").withStyle(ChatFormatting.YELLOW), true);
            return;
        }
        player.displayClientMessage(Component.literal("No Infusion Recipe for this center item.").withStyle(ChatFormatting.GRAY), true);
    }
    // --- Server Tick ---
    public static void serverTick(Level level, BlockPos pos, BlockState state, MysticAltarBlockEntity altar) {
        boolean powered = level.hasNeighborSignal(pos);
        boolean redstonePulse = powered && !altar.wasRedstonePowered;
        altar.wasRedstonePowered = powered;
        if (!altar.crafting) {
            if (redstonePulse || (altar.autoStart && level.getGameTime() % 10 == 0)) {
                altar.tryStartCraft(null);
            }
            return;
        }
// Validate recipe is still intact while crafting
        AltarInfusionRecipe recipe = altar.findMatchingRecipe();
        if (recipe == null) {
            altar.crafting = false;
            altar.progress = 0;
            altar.syncToClient();
            return;
        }
        long energyPerTick = Math.max(1L, recipe.energyCost() / Math.max(1, recipe.craftTime()));
        if (altar.storedEnergy < energyPerTick) {
            return; // Pauses cleanly until more FE arrives
        }
        altar.storedEnergy -= energyPerTick;
        altar.progress++;
// Spawn in-world ritual particles every 2 ticks
        if (level instanceof ServerLevel serverLevel && level.getGameTime() % 2 == 0) {
            altar.spawnRitualParticles(serverLevel);
        }
        if (altar.progress >= altar.maxProgress) {
            altar.completeInfusion(level, recipe);
        } else {
            altar.setChanged();
        }
    }
    private void completeInfusion(Level level, AltarInfusionRecipe recipe) {
// 1. Consume 1 item per pedestal ingredient from surrounding occupied pedestals
        var pedestals = findNearbyPedestals();
        for (Ingredient req : recipe.pedestals()) {
            for (PedestalBlockEntity ped : pedestals) {
                ItemStack s = ped.inventory.getStackInSlot(0);
                if (!s.isEmpty() && req.test(s)) {
                    ped.inventory.setStackInSlot(0, ItemStack.EMPTY);
                    ped.setChanged();
                    level.sendBlockUpdated(ped.getBlockPos(), ped.getBlockState(), ped.getBlockState(), 3);
                    break;
                }
            }
        }
// 2. Drain required fluids from surrounding Fluid Tanks
        var tanks = findNearbyFluidTanks();
        for (FluidStack reqFluid : recipe.fluids()) {
            int remaining = reqFluid.getAmount();
            for (FluidTankBlockEntity tank : tanks) {
                if (remaining <= 0) break;
                IFluidHandler handler = tank.getSidedFluid(null);
                if (handler == null) continue;
                FluidStack inTank = handler.getFluidInTank(0);
                if (!inTank.isEmpty() && FluidStack.isSameFluidSameComponents(inTank, reqFluid)) {
                    FluidStack drained = handler.drain(remaining, IFluidHandler.FluidAction.EXECUTE);
                    remaining -= drained.getAmount();
                }
            }
        }
// 3. Replace Center Catalyst with Result ItemStack (preserving modules, enchants, custom name & FE!)
        ItemStack catalyst = inventory.getStackInSlot(0);
        ItemStack output = recipe.result().copy();
        if (catalyst.getItem() instanceof net.corstagamingmods.mystictools.item.armor.MysticArmorItem) {
            net.corstagamingmods.mystictools.item.armor.MysticArmorItem.copyUpgradeDataFromCatalyst(catalyst, output);
        }
        if (catalyst.getItem() instanceof net.corstagamingmods.mystictools.item.armor.MysticArmorItem
                || catalyst.getItem() instanceof net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool) {
            net.corstagamingmods.mystictools.item.armor.MysticArmorItem.copyUpgradeDataFromCatalyst(catalyst, output);
        }
        inventory.setStackInSlot(0, output);
        syncToClient();
    }
    private void spawnRitualParticles(ServerLevel serverLevel) {
        double cx = worldPosition.getX() + 0.5;
        double cy = worldPosition.getY() + 1.25;
        double cz = worldPosition.getZ() + 0.5;
        for (PedestalBlockEntity ped : findNearbyPedestals()) {
            if (!ped.inventory.getStackInSlot(0).isEmpty()) {
                double px = ped.getBlockPos().getX() + 0.5;
                double py = ped.getBlockPos().getY() + 1.15;
                double pz = ped.getBlockPos().getZ() + 0.5;
                serverLevel.sendParticles(ParticleTypes.ENCHANT,
                        cx, cy, cz, 0, px - cx, py - cy, pz - cz, 1.0);
            }
        }
        for (FluidTankBlockEntity tank : findNearbyFluidTanks()) {
            IFluidHandler h = tank.getSidedFluid(null);
            if (h != null && !h.getFluidInTank(0).isEmpty()) {
                double tx = tank.getBlockPos().getX() + 0.5;
                double ty = tank.getBlockPos().getY() + 0.8;
                double tz = tank.getBlockPos().getZ() + 0.5;
                serverLevel.sendParticles(ParticleTypes.WITCH,
                        tx, ty, tz, 1, (cx - tx) * 0.1, (cy - ty) * 0.1, (cz - tz) * 0.1, 0.05);
            }
        }
    }
    public void drops() {
        if (level == null || pickedUpByWrench) return;
        ItemStack s = inventory.getStackInSlot(0);
        if (!s.isEmpty()) {
            Containers.dropItemStack(level, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(), s);
        }
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", inventory.serializeNBT(registries));
        tag.putLong("StoredEnergy", storedEnergy);
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
        tag.putBoolean("Crafting", crafting);
        tag.putBoolean("AutoStart", autoStart);
        tag.putBoolean("CrystalLinked", wirelessCrystalLinked);
    }
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Inventory")) inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        storedEnergy = tag.getLong("StoredEnergy");
        progress = tag.getInt("Progress");
        maxProgress = Math.max(1, tag.getInt("MaxProgress"));
        crafting = tag.getBoolean("Crafting");
        autoStart = tag.getBoolean("AutoStart");
        wirelessCrystalLinked = tag.getBoolean("CrystalLinked");
    }
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }
    @Override
    public @Nullable Packet getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}

