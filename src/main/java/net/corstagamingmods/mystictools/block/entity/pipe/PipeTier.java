package net.corstagamingmods.mystictools.block.entity.pipe;


import net.corstagamingmods.mystictools.config.MachinesConfig;

public enum PipeTier {
    BASIC("basic"),
    STEEL("steel"),
    RED_STEEL("red_steel"),
    MYSTIC("mystic"),
    MYTHIC("mythic"),
    CREATIVE("creative");

    public final String idPrefix;

    PipeTier(String idPrefix) {
        this.idPrefix = idPrefix;
    }

    public int getItemRate() {
        return switch (this) {
            case BASIC -> MachinesConfig.ITEM_PIPE_BASIC_RATE.get();
            case STEEL -> MachinesConfig.ITEM_PIPE_STEEL_RATE.get();
            case RED_STEEL -> MachinesConfig.ITEM_PIPE_RED_STEEL_RATE.get();
            case MYSTIC -> MachinesConfig.ITEM_PIPE_MYSTIC_RATE.get();
            case MYTHIC, CREATIVE -> MachinesConfig.ITEM_PIPE_MYTHIC_RATE.get();
        };
    }

    public int getItemInterval() {
        return switch (this) {
            case BASIC -> MachinesConfig.ITEM_PIPE_BASIC_TICKS.get();
            case STEEL -> MachinesConfig.ITEM_PIPE_STEEL_TICKS.get();
            case RED_STEEL -> MachinesConfig.ITEM_PIPE_RED_STEEL_TICKS.get();
            case MYSTIC -> MachinesConfig.ITEM_PIPE_MYSTIC_TICKS.get();
            case MYTHIC, CREATIVE -> MachinesConfig.ITEM_PIPE_MYTHIC_TICKS.get();
        };
    }

    public int getFluidRate() {
        return switch (this) {
            case BASIC -> MachinesConfig.FLUID_PIPE_BASIC_RATE.get();
            case STEEL -> MachinesConfig.FLUID_PIPE_STEEL_RATE.get();
            case RED_STEEL -> MachinesConfig.FLUID_PIPE_RED_STEEL_RATE.get();
            case MYSTIC -> MachinesConfig.FLUID_PIPE_MYSTIC_RATE.get();
            case MYTHIC -> MachinesConfig.FLUID_PIPE_MYTHIC_RATE.get();
            case CREATIVE -> Integer.MAX_VALUE;
        };
    }

    public int getFluidInterval() {
        return switch (this) {
            case BASIC -> MachinesConfig.FLUID_PIPE_BASIC_TICKS.get();
            case STEEL -> MachinesConfig.FLUID_PIPE_STEEL_TICKS.get();
            case RED_STEEL -> MachinesConfig.FLUID_PIPE_RED_STEEL_TICKS.get();
            case MYSTIC -> MachinesConfig.FLUID_PIPE_MYSTIC_TICKS.get();
            case MYTHIC, CREATIVE -> MachinesConfig.FLUID_PIPE_MYTHIC_TICKS.get();
        };
    }

    public long getEnergyRate() {
        return switch (this) {
            case BASIC -> MachinesConfig.ENERGY_PIPE_BASIC_RATE.get();
            case STEEL -> MachinesConfig.ENERGY_PIPE_STEEL_RATE.get();
            case RED_STEEL -> MachinesConfig.ENERGY_PIPE_RED_STEEL_RATE.get();
            case MYSTIC -> MachinesConfig.ENERGY_PIPE_MYSTIC_RATE.get();
            case MYTHIC -> MachinesConfig.ENERGY_PIPE_MYTHIC_RATE.get();
            case CREATIVE -> MachinesConfig.CREATIVE_ENERGY_TRANSFER.get();
        };
    }
}
