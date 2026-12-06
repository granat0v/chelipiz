package aquamarine.aquamarine2.client.ui;

/** Palette of the interface. Flat colors only; the accent is configurable from the ClickGui module. */
public final class Theme {
    public static int accent = 0xFF62E6C4;

    public static final int PANEL_TINT = 0xC20E1215;
    public static final int DOCK_TINT = 0xB80E1215;
    public static final int SHADOW = 0x66000000;
    public static final int HAIRLINE = 0x16FFFFFF;
    /** Recessed content area of the ClickGui; the active page bubble is part of it. */
    public static final int WELL = 0x38000000;

    public static final int SURFACE = 0x0DFFFFFF;
    public static final int SURFACE_HOVER = 0x17FFFFFF;
    public static final int SURFACE_ACTIVE = 0x21FFFFFF;
    public static final int CONTROL = 0x1FFFFFFF;

    public static final int TEXT = 0xFFEDF2F1;
    public static final int TEXT_DIM = 0xFF96A3A1;
    public static final int TEXT_FAINT = 0xFF5E6A68;
    public static final int ON_ACCENT = 0xFF0B1513;
    /** Warnings in the HUD: low health, worn armor. */
    public static final int WARN = 0xFFF2B35B;

    private Theme() {
    }
}
