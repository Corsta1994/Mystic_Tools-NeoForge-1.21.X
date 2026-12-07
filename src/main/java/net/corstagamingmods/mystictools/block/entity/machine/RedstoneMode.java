package net.corstagamingmods.mystictools.block.entity.machine;

public enum RedstoneMode {
    IGNORED("Ignore Redstone", "R: Ignored", 0xFF888888),
    HIGH("Active with Signal", "R: High", 0xFFCC2222),
    LOW("Active without Signal", "R: Low", 0xFF22AA44);

    private final String tooltip;
    private final String shortLabel;
    private final int color;

    RedstoneMode(String tooltip, String shortLabel, int color) {
        this.tooltip = tooltip;
        this.shortLabel = shortLabel;
        this.color = color;
    }

    public String getTooltip() { return tooltip; }
    public String getShortLabel() { return shortLabel; }
    public int getColor() { return color; }

    public boolean canRun(boolean hasSignal) {
        return switch (this) {
            case IGNORED -> true;
            case HIGH -> hasSignal;
            case LOW -> !hasSignal;
        };
    }

    public RedstoneMode next() {
        return values()[(this.ordinal() + 1) % values().length];
    }
}
