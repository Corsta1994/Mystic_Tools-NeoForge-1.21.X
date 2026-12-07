package net.corstagamingmods.mystictools.block.entity.pipe;

import net.corstagamingmods.mystictools.block.entity.machine.RedstoneMode;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.upgrades.PipeUpgradeItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.items.ItemStackHandler;

public class PipeEndpointConfig {
    public static final int MAX_FILTER_SLOTS = 36; // 4 rows x 9 columns

    public enum ConnectionMode {
        NORMAL,        // Passive connection (accepts auto-output pushes & acts as default destination)
        INPUT,         // Actively extracts/pulls from the attached inventory/tank into the pipe network
        OUTPUT,        // Receives from the pipe network into the attached inventory/tank (with priority & filter)
        DISCONNECTED   // Blocked on this side (won't connect to pipes or machines)
    }

    public enum RoutingMode {
        NEAREST("Nearest"),
        FURTHEST("Furthest"),
        ROUND_ROBIN("Round-Robin");

        public final String label;
        RoutingMode(String label) { this.label = label; }
        public RoutingMode next() {
            RoutingMode[] v = values();
            return v[(this.ordinal() + 1) % v.length];
        }
    }

    public ConnectionMode connectionMode = ConnectionMode.NORMAL;
    public boolean whitelist = true;
    public boolean matchComponents = false;
    public boolean matchMod = false;
    public RedstoneMode redstoneMode = RedstoneMode.IGNORED;
    public RoutingMode routingMode = RoutingMode.NEAREST;
    public int priority = 0;
    public int roundRobinIndex = 0;

    // 4 Upgrade Slots: [0]=Speed, [1]=Redstone, [2]=Filter, [3]=Filter Expansion (up to 8)
    public final ItemStackHandler upgrades = new ItemStackHandler(4) {
        @Override
        public int getSlotLimit(int slot) {
            return switch (slot) {
                case 0 -> MachinesConfig.PIPE_MAX_SPEED_UPGRADES.get();
                case 3 -> 8; // Up to 8 Filter Expansion Upgrades -> 1 + 8 = 9 columns x 4 rows = 36 slots
                default -> 1;
            };
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            if (!(stack.getItem() instanceof PipeUpgradeItem upg)) return false;
            return switch (slot) {
                case 0 -> upg.getType() == PipeUpgradeItem.Type.SPEED;
                case 1 -> upg.getType() == PipeUpgradeItem.Type.REDSTONE;
                case 2 -> upg.getType() == PipeUpgradeItem.Type.FILTER;
                case 3 -> upg.getType() == PipeUpgradeItem.Type.FILTER_EXPANSION;
                default -> false;
            };
        }
    };

    // 36 Ghost Filter Slots (4 rows x up to 9 columns)
    public final ItemStackHandler filterGhostItems = new ItemStackHandler(MAX_FILTER_SLOTS);

    public boolean hasRedstoneUpgrade() {
        return !upgrades.getStackInSlot(1).isEmpty();
    }

    public boolean hasFilterUpgrade() {
        return !upgrades.getStackInSlot(2).isEmpty();
    }

    public int getActiveFilterColumns() {
        if (!hasFilterUpgrade()) return 0;
        int expansions = Math.min(8, upgrades.getStackInSlot(3).getCount());
        return 1 + expansions; // 1 to 9 columns
    }

    public int getActiveFilterSlotCount() {
        return getActiveFilterColumns() * 4; // 4 to 36 slots
    }

    public int getSpeedUpgradeCount() {
        return upgrades.getStackInSlot(0).getCount();
    }

    public boolean matchesItemFilter(ItemStack candidate) {
        if (!hasFilterUpgrade() || candidate.isEmpty()) return true;
        int activeSlots = getActiveFilterSlotCount();
        boolean foundMatch = false;

        for (int i = 0; i < activeSlots; i++) {
            ItemStack ghost = filterGhostItems.getStackInSlot(i);
            if (ghost.isEmpty()) continue;

            if (matchMod) {
                String modA = BuiltInRegistries.ITEM.getKey(ghost.getItem()).getNamespace();
                String modB = BuiltInRegistries.ITEM.getKey(candidate.getItem()).getNamespace();
                if (modA.equals(modB)) { foundMatch = true; break; }
            } else if (matchComponents) {
                if (ItemStack.isSameItemSameComponents(ghost, candidate)) { foundMatch = true; break; }
            } else {
                if (ItemStack.isSameItem(ghost, candidate)) { foundMatch = true; break; }
            }
        }
        return whitelist == foundMatch;
    }

    public boolean matchesFluidFilter(FluidStack candidate) {
        if (!hasFilterUpgrade() || candidate.isEmpty()) return true;
        int activeSlots = getActiveFilterSlotCount();
        boolean foundMatch = false;

        for (int i = 0; i < activeSlots; i++) {
            ItemStack ghost = filterGhostItems.getStackInSlot(i);
            if (ghost.isEmpty()) continue;

            var ghostFluidOpt = FluidUtil.getFluidContained(ghost);
            if (ghostFluidOpt.isEmpty()) continue;
            FluidStack ghostFluid = ghostFluidOpt.get();

            if (matchMod) {
                String modA = BuiltInRegistries.FLUID.getKey(ghostFluid.getFluid()).getNamespace();
                String modB = BuiltInRegistries.FLUID.getKey(candidate.getFluid()).getNamespace();
                if (modA.equals(modB)) { foundMatch = true; break; }
            } else if (matchComponents) {
                if (FluidStack.isSameFluidSameComponents(ghostFluid, candidate)) { foundMatch = true; break; }
            } else {
                if (ghostFluid.getFluid() == candidate.getFluid()) { foundMatch = true; break; }
            }
        }
        return whitelist == foundMatch;
    }

    public CompoundTag save(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.putString("ConnMode", connectionMode.name());
        tag.putBoolean("Whitelist", whitelist);
        tag.putBoolean("MatchComp", matchComponents);
        tag.putBoolean("MatchMod", matchMod);
        tag.putString("Redstone", redstoneMode.name());
        tag.putString("Routing", routingMode.name());
        tag.putInt("Priority", priority);
        tag.put("Upgrades", upgrades.serializeNBT(registries));
        tag.put("Filter", filterGhostItems.serializeNBT(registries));
        return tag;
    }

    public void load(CompoundTag tag, HolderLookup.Provider registries) {
        if (tag.contains("ConnMode")) connectionMode = ConnectionMode.valueOf(tag.getString("ConnMode"));
        whitelist = tag.getBoolean("Whitelist");
        matchComponents = tag.getBoolean("MatchComp");
        matchMod = tag.getBoolean("MatchMod");
        if (tag.contains("Redstone")) redstoneMode = RedstoneMode.valueOf(tag.getString("Redstone"));
        if (tag.contains("Routing")) routingMode = RoutingMode.valueOf(tag.getString("Routing"));
        priority = tag.getInt("Priority");
        if (tag.contains("Upgrades")) upgrades.deserializeNBT(registries, tag.getCompound("Upgrades"));
        if (tag.contains("Filter")) filterGhostItems.deserializeNBT(registries, tag.getCompound("Filter"));
    }
}
