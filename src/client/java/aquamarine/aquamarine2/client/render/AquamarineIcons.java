package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.util.Color;

/**
 * Icon atlas access. Icons live in a 4x5 grid texture (assets/aquamarine2/textures/icons.png).
 */
public class AquamarineIcons {
    public static Texture ATLAS;

    // Grid: 4 columns, 5 rows
    public static final int COLS = 4;
    public static final int ROWS = 5;

    // Indices
    public static final int LOGO = -1;      // logo.png (separate texture)
    public static final int EYE = 0;
    public static final int PLAYER = 1;
    public static final int GRID = 2;
    public static final int LAYERS = 3;
    public static final int PALETTE = 4;
    public static final int GEAR = 5;
    public static final int SEARCH = 6;
    public static final int TARGET = 7;
    public static final int CLOSE = 8;
    public static final int PLUS = 9;
    public static final int CHECK = 10;
    public static final int KEY = 11;
    public static final int CLOCK = 12;
    public static final int FLASK = 13;
    public static final int INFO = 14;
    public static final int SLIDERS = 15;
    public static final int CHEVRON = 16;
    public static final int LIST = 17;

    public static Texture LOGO_TEXTURE;

    private AquamarineIcons() {}

    public static void init() {
        if (ATLAS == null) {
            // No flip: our UV scheme expects the PNG's top row at v = 0
            ATLAS = Texture.readResource("/assets/aquamarine2/textures/icons.png", false, com.mojang.blaze3d.textures.FilterMode.LINEAR);
            LOGO_TEXTURE = Texture.readResource("/assets/aquamarine2/textures/logo.png", false, com.mojang.blaze3d.textures.FilterMode.LINEAR);
        }
    }

    /** Draws an icon scaled to fit size x size box. */
    public static void draw(Renderer2D r, int index, double x, double y, double size, Color color) {
        if (ATLAS == null) return;

        int col = index % COLS;
        int row = index / COLS;

        float u0 = (float) col / COLS;
        float v0 = (float) row / ROWS;
        float u1 = (float) (col + 1) / COLS;
        float v1 = (float) (row + 1) / ROWS;

        r.texRegion(ATLAS, x, y, size, size, u0, v0, u1, v1, color);
    }

    public static void drawLogo(Renderer2D r, double x, double y, double size, Color color) {
        if (LOGO_TEXTURE == null) return;
        r.texture(LOGO_TEXTURE, x, y, size, size, color);
    }
}
