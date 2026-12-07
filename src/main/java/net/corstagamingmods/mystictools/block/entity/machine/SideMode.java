package net.corstagamingmods.mystictools.block.entity.machine;

public enum SideMode {
    NONE("Disabled", 0xFF555555),
    INPUT("Input", 0xFF3377FF),
    OUTPUT("Output", 0xFFFF8822),
    BOTH("Input / Output", 0xFFAA44FF);

    private final String label;
    private final int color;

    SideMode(String label, int color) {
        this.label = label;
        this.color = color;
    }

    public String getLabel() { return label; }
    public int getColor() { return color; }
    public boolean canInput() { return this == INPUT || this == BOTH; }
    public boolean canOutput() { return this == OUTPUT || this == BOTH; }

    public SideMode next() {
        return values()[(this.ordinal() + 1) % values().length];
    }
}
