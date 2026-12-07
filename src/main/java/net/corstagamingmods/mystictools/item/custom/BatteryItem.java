package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.MachineUpgradeItem;
import net.corstagamingmods.mystictools.screen.custom.BatteryMenu;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public class BatteryItem extends Item implements ICurioItem {
    public static final int MAX_POSSIBLE_SLOTS = 16;

    private final int tier;
    private final LongSupplier baseCapacitySupplier;
    private final LongSupplier baseTransferSupplier;
    private final IntSupplier upgradeSlotsSupplier;
    private final boolean isCreative;

    public BatteryItem(int tier, LongSupplier baseCapacitySupplier, LongSupplier baseTransferSupplier, IntSupplier upgradeSlotsSupplier) {
        this(tier, baseCapacitySupplier, baseTransferSupplier, upgradeSlotsSupplier, false);
    }

    private BatteryItem(int tier, LongSupplier baseCapacitySupplier, LongSupplier baseTransferSupplier, IntSupplier upgradeSlotsSupplier, boolean isCreative) {
        super(new Item.Properties().stacksTo(1));
        this.tier = tier;
        this.baseCapacitySupplier = baseCapacitySupplier;
        this.baseTransferSupplier = baseTransferSupplier;
        this.upgradeSlotsSupplier = upgradeSlotsSupplier;
        this.isCreative = isCreative;
    }

    public static BatteryItem creative() {
        return new BatteryItem(99, MachinesConfig.CREATIVE_ENERGY_TRANSFER::get, MachinesConfig.CREATIVE_ENERGY_TRANSFER::get, () -> 0, true);
    }

    public int getTier() { return tier; }
    public boolean isCreative() { return isCreative; }

    public int getAllowedUpgradeSlots() {
        if (isCreative) return 0;
        return Math.max(1, Math.min(MAX_POSSIBLE_SLOTS, upgradeSlotsSupplier.getAsInt()));
    }

    // --- State Helpers ---
    public static boolean isEnabled(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().getBoolean("BatteryEnabled");
    }

    public static void setEnabled(ItemStack stack, boolean enabled) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putBoolean("BatteryEnabled", enabled));
    }

    public static long getStoredEnergy(ItemStack stack) {
        if (stack.getItem() instanceof BatteryItem b && b.isCreative) {
            return MachinesConfig.CREATIVE_ENERGY_TRANSFER.get();
        }
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? data.copyTag().getLong("Energy") : 0L;
    }

    public static void setStoredEnergy(ItemStack stack, long energy, long maxCapacity) {
        if (stack.getItem() instanceof BatteryItem b && b.isCreative) return;
        long clamped = Math.max(0L, Math.min(maxCapacity, energy));
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putLong("Energy", clamped));
    }

    public static ItemStackHandler getUpgradeInventory(ItemStack batteryStack, HolderLookup.Provider registries) {
        int slotCount = batteryStack.getItem() instanceof BatteryItem b ? b.getAllowedUpgradeSlots() : 1;
        ItemStackHandler handler = new ItemStackHandler(Math.max(1, slotCount)) {
            @Override
            public int getSlotLimit(int slot) {
                return CuriosAndUtilityConfig.BATTERY_MAX_UPGRADES_PER_SLOT.get();
            }

            @Override
            public boolean isItemValid(int slot, ItemStack stack) {
                if (batteryStack.getItem() instanceof BatteryItem b && b.isCreative) return false;
                return stack.getItem() instanceof MachineUpgradeItem upg && upg.getType() == MachineUpgradeItem.Type.CAPACITY;
            }

            @Override
            protected void onContentsChanged(int slot) {
                saveUpgradeInventory(batteryStack, this, registries);
                if (batteryStack.getItem() instanceof BatteryItem b && !b.isCreative) {
                    long newMax = b.getEffectiveCapacity(batteryStack, registries);
                    if (getStoredEnergy(batteryStack) > newMax) {
                        setStoredEnergy(batteryStack, newMax, newMax);
                    }
                }
            }
        };

        CustomData data = batteryStack.get(DataComponents.CUSTOM_DATA);
        if (data != null && data.copyTag().contains("Upgrades")) {
            CompoundTag invTag = data.copyTag().getCompound("Upgrades").copy();
            if (invTag.getInt("Size") < handler.getSlots()) {
                invTag.putInt("Size", handler.getSlots());
            }
            handler.deserializeNBT(registries, invTag);
        }
        return handler;
    }

    public static void saveUpgradeInventory(ItemStack batteryStack, ItemStackHandler handler, HolderLookup.Provider registries) {
        CompoundTag serialized = handler.serializeNBT(registries);
        CustomData.update(DataComponents.CUSTOM_DATA, batteryStack, tag -> tag.put("Upgrades", serialized));
    }

    public int getTotalCapacityUpgrades(ItemStack stack, @Nullable HolderLookup.Provider registries) {
        if (isCreative) return 0;
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || !data.copyTag().contains("Upgrades")) return 0;

        int total = 0;
        var itemsList = data.copyTag().getCompound("Upgrades").getList("Items", 10);
        for (int i = 0; i < itemsList.size(); i++) {
            CompoundTag itemTag = itemsList.getCompound(i);
            int count = itemTag.contains("count") ? itemTag.getInt("count") : itemTag.getByte("Count");
            total += Math.max(0, count);
        }
        return total;
    }

    public long getEffectiveCapacity(ItemStack stack, @Nullable HolderLookup.Provider registries) {
        if (isCreative) return MachinesConfig.CREATIVE_ENERGY_TRANSFER.get();
        int upgrades = getTotalCapacityUpgrades(stack, registries);
        double mult = 1.0 + (upgrades * MachinesConfig.ENERGY_CELL_CAPACITY_UPGRADE_MULTIPLIER.get());
        return Math.max(1L, Math.round(baseCapacitySupplier.getAsLong() * mult));
    }

    public long getEffectiveTransfer(ItemStack stack, @Nullable HolderLookup.Provider registries) {
        if (isCreative) return MachinesConfig.CREATIVE_ENERGY_TRANSFER.get();
        int upgrades = getTotalCapacityUpgrades(stack, registries);
        double mult = 1.0 + (upgrades * MachinesConfig.ENERGY_CELL_TRANSFER_UPGRADE_MULTIPLIER.get());
        return Math.max(1L, Math.round(baseTransferSupplier.getAsLong() * mult));
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return isEnabled(stack) || super.isFoil(stack);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        if (isCreative) return 13;
        long max = Math.max(1L, getEffectiveCapacity(stack, null));
        long stored = getStoredEnergy(stack);
        double ratio = (double) stored / (double) max;
        return (int) Math.round(13.0 * Math.max(0.0, Math.min(1.0, ratio)));
    }

    @Override
    public int getBarColor(ItemStack stack) {
        if (isCreative) return 0xFFAA33FF;
        return isEnabled(stack) ? 0xFF33EEFF : 0xFFCC2222;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            if (player.isShiftKeyDown() && !isCreative) {
                int slotIndex = hand == InteractionHand.MAIN_HAND ? player.getInventory().selected : 40;
                serverPlayer.openMenu(
                        new SimpleMenuProvider(
                                (id, inv, p) -> new BatteryMenu(id, inv, slotIndex),
                                stack.getHoverName()
                        ),
                        buf -> buf.writeInt(slotIndex)
                );
            } else {
                boolean nextState = !isEnabled(stack);
                setEnabled(stack, nextState);
                level.playSound(null, player.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.5F, nextState ? 1.4F : 0.8F);
                player.displayClientMessage(
                        Component.literal("Battery Charging: " + (nextState ? "ENABLED" : "DISABLED"))
                                .withStyle(nextState ? ChatFormatting.AQUA : ChatFormatting.GRAY),
                        true
                );
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide() && entity instanceof Player player) {
            chargePlayerItems(stack, player);
        }
    }
    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        if (!slotContext.entity().level().isClientSide() && slotContext.entity() instanceof Player player) {
            chargePlayerItems(stack, player);
        }
    }
    private void chargePlayerItems(ItemStack batteryStack, Player player) {
        if (!isEnabled(batteryStack)) return;
        long stored = getStoredEnergy(batteryStack);
        if (stored <= 0L) return;
        long maxCap = getEffectiveCapacity(batteryStack, player.registryAccess());
        long transferRate = getEffectiveTransfer(batteryStack, player.registryAccess());
        long budget = Math.min(stored, transferRate);
        for (int i = 0; i < player.getInventory().getContainerSize() && budget > 0L; i++) {
            ItemStack target = player.getInventory().getItem(i);
            if (target.isEmpty() || target == batteryStack || target.getItem() instanceof BatteryItem) continue;
            IEnergyStorage targetEnergy = target.getCapability(Capabilities.EnergyStorage.ITEM);
            if (targetEnergy != null && targetEnergy.canReceive()) {
                int toSend = (int) Math.min(Integer.MAX_VALUE, budget);
                int accepted = targetEnergy.receiveEnergy(toSend, false);
                if (accepted > 0) {
                    if (!isCreative) stored -= accepted;
                    budget -= accepted;
                }
            }
        }
        if (budget > 0L) {
            final long[] shared = {stored, budget};
            CuriosApi.getCuriosInventory(player).ifPresent(curiosInv -> {
                var handler = curiosInv.getEquippedCurios();
                for (int i = 0; i < handler.getSlots() && shared[1] > 0L; i++) {
                    ItemStack target = handler.getStackInSlot(i);
                    if (target.isEmpty() || target == batteryStack || target.getItem() instanceof BatteryItem) continue;

                    IEnergyStorage targetEnergy = target.getCapability(Capabilities.EnergyStorage.ITEM);
                    if (targetEnergy != null && targetEnergy.canReceive()) {
                        int toSend = (int) Math.min(Integer.MAX_VALUE, shared[1]);
                        int accepted = targetEnergy.receiveEnergy(toSend, false);
                        if (accepted > 0) {
                            if (!isCreative) shared[0] -= accepted;
                            shared[1] -= accepted;
                        }
                    }
                }
            });
            stored = shared[0];
        }

        if (!isCreative && stored != getStoredEnergy(batteryStack)) {
            setStoredEnergy(batteryStack, stored, maxCap);
        }
    }
    public IEnergyStorage createEnergyCapability(ItemStack stack) {
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int toReceive, boolean simulate) {
                if (isCreative || toReceive <= 0) return 0;
                long maxCap = getEffectiveCapacity(stack, null);
                long maxTrans = getEffectiveTransfer(stack, null);
                long stored = getStoredEnergy(stack);
                long accepted = Math.min(maxCap - stored, Math.min(maxTrans, (long) toReceive));
                if (!simulate && accepted > 0L) {
                    setStoredEnergy(stack, stored + accepted, maxCap);
                }
                return (int) Math.min(Integer.MAX_VALUE, accepted);
            }
            @Override
            public int extractEnergy(int toExtract, boolean simulate) {
                if (toExtract <= 0) return 0;
                long maxCap = getEffectiveCapacity(stack, null);
                long maxTrans = getEffectiveTransfer(stack, null);
                long stored = getStoredEnergy(stack);
                long extracted = Math.min(stored, Math.min(maxTrans, (long) toExtract));
                if (!isCreative && !simulate && extracted > 0L) {
                    setStoredEnergy(stack, stored - extracted, maxCap);
                }
                return (int) Math.min(Integer.MAX_VALUE, extracted);
            }
            @Override public int getEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, getStoredEnergy(stack)); }
            @Override public int getMaxEnergyStored() { return (int) Math.min(Integer.MAX_VALUE, getEffectiveCapacity(stack, null)); }
            @Override public boolean canExtract() { return true; }
            @Override public boolean canReceive() { return true; }
        };
    }
    public static void setBoundCrystal(ItemStack stack, net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> dim, net.minecraft.core.BlockPos pos) {
        net.minecraft.world.item.component.CustomData existing = stack.get(net.minecraft.core.component.DataComponents.CUSTOM_DATA);
        net.minecraft.nbt.CompoundTag tag = existing != null ? existing.copyTag() : new net.minecraft.nbt.CompoundTag();
        tag.putString("BoundCrystalDim", dim.location().toString());
        tag.putInt("BoundCrystalX", pos.getX());
        tag.putInt("BoundCrystalY", pos.getY());
        tag.putInt("BoundCrystalZ", pos.getZ());
        net.minecraft.world.item.component.CustomData.set(net.minecraft.core.component.DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static void clearBoundCrystal(ItemStack stack) {
        net.minecraft.world.item.component.CustomData existing = stack.get(net.minecraft.core.component.DataComponents.CUSTOM_DATA);
        if (existing == null) return;
        net.minecraft.nbt.CompoundTag tag = existing.copyTag();
        tag.remove("BoundCrystalDim");
        tag.remove("BoundCrystalX");
        tag.remove("BoundCrystalY");
        tag.remove("BoundCrystalZ");
        net.minecraft.world.item.component.CustomData.set(net.minecraft.core.component.DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static boolean isBoundToCrystal(ItemStack stack) {
        net.minecraft.world.item.component.CustomData data = stack.get(net.minecraft.core.component.DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().contains("BoundCrystalDim");
    }

    public static boolean isBoundToSpecificCrystal(ItemStack stack, net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> dim, net.minecraft.core.BlockPos pos) {
        net.minecraft.world.item.component.CustomData data = stack.get(net.minecraft.core.component.DataComponents.CUSTOM_DATA);
        if (data == null) return false;
        net.minecraft.nbt.CompoundTag tag = data.copyTag();
        return dim.location().toString().equals(tag.getString("BoundCrystalDim"))
                && tag.getInt("BoundCrystalX") == pos.getX()
                && tag.getInt("BoundCrystalY") == pos.getY()
                && tag.getInt("BoundCrystalZ") == pos.getZ();
    }


    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        long transfer = getEffectiveTransfer(stack, context.registries());
        boolean enabled = isEnabled(stack);
        if (isCreative) {
            tooltip.add(Component.literal("Energy: INFINITE (Creative)").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD));
            tooltip.add(Component.literal(String.format("Max Output: %,d FE/t", transfer)).withStyle(ChatFormatting.AQUA));
            tooltip.add(Component.literal("Status: " + (enabled ? "ENABLED (Auto-Charging)" : "DISABLED"))
                    .withStyle(enabled ? ChatFormatting.YELLOW : ChatFormatting.GRAY));
            tooltip.add(Component.literal("Right-Click: Toggle Charging").withStyle(ChatFormatting.DARK_GRAY));
        } else {
            long stored = getStoredEnergy(stack);
            long maxCap = getEffectiveCapacity(stack, context.registries());
            int upgrades = getTotalCapacityUpgrades(stack, context.registries());
            tooltip.add(Component.literal(String.format("Energy: %,d / %,d FE", stored, maxCap)).withStyle(ChatFormatting.GREEN));
            tooltip.add(Component.literal(String.format("Max I/O: %,d FE/t", transfer)).withStyle(ChatFormatting.AQUA));
            tooltip.add(Component.literal("Status: " + (enabled ? "ENABLED (Auto-Charging)" : "DISABLED"))
                    .withStyle(enabled ? ChatFormatting.YELLOW : ChatFormatting.GRAY));
            tooltip.add(Component.literal("Capacity Upgrades Installed: " + upgrades + " (" + getAllowedUpgradeSlots() + " slots)")
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.literal("Right-Click: Toggle • Sneak + Right-Click: Upgrades")
                    .withStyle(ChatFormatting.DARK_GRAY));
        if (isBoundToCrystal(stack)) {
            net.minecraft.nbt.CompoundTag tag = stack.get(net.minecraft.core.component.DataComponents.CUSTOM_DATA).copyTag();
            if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
                tooltip.add(Component.literal("Bound Crystal: " + tag.getString("BoundCrystalDim"))
                        .withStyle(net.minecraft.ChatFormatting.GREEN));
                tooltip.add(Component.literal("Coords: [" + tag.getInt("BoundCrystalX") + ", " + tag.getInt("BoundCrystalY") + ", " + tag.getInt("BoundCrystalZ") + "]")
                        .withStyle(net.minecraft.ChatFormatting.AQUA));
            } else {
                tooltip.add(Component.literal("Bound to Charging Crystal (Hold Shift for Coords)")
                        .withStyle(net.minecraft.ChatFormatting.GREEN));
            }
            super.appendHoverText(stack, context, tooltip, flag);
        }
        }
    }
}