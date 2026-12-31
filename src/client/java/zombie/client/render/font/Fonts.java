package zombie.client.render.font;

/**
 * Typefaces of the client, all sharing one glyph atlas. One family plus a mono partner,
 * chosen for the product's world (an equipment plate over a live game screen, redesigned
 * following the unslop skill by Damir Sokolovsky, heydamir/unslop, CC BY 4.0):
 * <ul>
 *   <li>IBM Plex Sans (OFL): the interface voice — calm grotesk, weights up to about 600
 *       (the bold voice is the same face with a shader embolden). The variable font renders
 *       at its Regular instance.</li>
 *   <li>IBM Plex Mono (OFL): figures and meta — catalogue indices, bind chips, values,
 *       status readouts. Tabular by construction.</li>
 *   <li>Kelly Slab (OFL): the slab display face of the ClickGui — the wordmark, the window titles
 *       and the names of modules. Cyrillic included, so the product name and the Russian interface
 *       share one voice.</li>
 *   <li>Montserrat Medium / ExtraBold (OFL, subset to Latin + Cyrillic): the ClickGui voice — module names, panel headers and page titles.</li>
 *   <li>Phosphor Regular (MIT): linear icons with an even stroke, compiled into a small font,
 *       see {@link Icons}.</li>
 * </ul>
 * Glyphs a face does not carry (rare symbols) fall back to the sans face in the canvas.
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/zombie/fonts/";

    public static final SdfFont TEXT = new SdfFont("Plex Sans", ROOT + "plex-sans.ttf", ATLAS, 48f, 6, 0.08f);
    public static final SdfFont TEXT_BOLD = new SdfFont("Plex Sans SemiBold", ROOT + "plex-sans.ttf", ATLAS, 48f, 6, 0.30f);
    public static final SdfFont DISPLAY = new SdfFont("Plex Sans Display", ROOT + "plex-sans.ttf", ATLAS, 48f, 6, 0.05f);
    public static final SdfFont BRAND = new SdfFont("Plex Sans Brand", ROOT + "plex-sans.ttf", ATLAS, 48f, 6, 0.14f);
    public static final SdfFont NICK = new SdfFont("Plex Sans Medium", ROOT + "plex-sans.ttf", ATLAS, 48f, 6, 0.18f);
    public static final SdfFont MONO = new SdfFont("Plex Mono", ROOT + "plex-mono.ttf", ATLAS, 48f, 6, 0.05f);
    /** Kelly Slab (OFL): the slab display face — ClickGui wordmark, titles, module names. */
    public static final SdfFont SLAB = new SdfFont("Kelly Slab", ROOT + "kelly-slab.ttf", ATLAS, 56f, 9, 0.06f);
    /** Montserrat (OFL): the ClickGui voice — module names, headers, page titles. Medium is the body face. */
    public static final SdfFont MONT = new SdfFont("Montserrat Medium", ROOT + "montserrat-medium.ttf", ATLAS, 48f, 6, 0.05f);
    /** Montserrat ExtraBold: enabled module names, panel headers and the wordmark. */
    public static final SdfFont MONT_XB = new SdfFont("Montserrat ExtraBold", ROOT + "montserrat-extrabold.ttf", ATLAS, 48f, 6, 0.04f);
    public static final SdfFont FALLBACK = DISPLAY;
    public static final SdfFont ICONS = new SdfFont("Phosphor", ROOT + "phosphor_ui.ttf", ATLAS);

    public static final int LOGO_SIZE = 128;
    public static final int LOGO_SPREAD = 12;
    private static SdfFont.Glyph logoGlyph;
    private static boolean logoFailed;

    /** Exact 128x128 signed distance field of the Zombie head logo, packed into the shared glyph atlas. */
    public static SdfFont.Glyph logoGlyph() {
        if (logoGlyph != null) {
            return logoGlyph;
        }
        if (logoFailed) {
            return ICONS.glyph(Icons.LOGO);
        }
        try (java.io.InputStream in = Fonts.class.getResourceAsStream("/assets/zombie/textures/gui/logo_sdf.bin")) {
            if (in == null) {
                logoFailed = true;
                return ICONS.glyph(Icons.LOGO);
            }
            byte[] bytes = in.readAllBytes();
            if (bytes.length != LOGO_SIZE * LOGO_SIZE) {
                logoFailed = true;
                return ICONS.glyph(Icons.LOGO);
            }
            int[] pos = ATLAS.allocate(LOGO_SIZE, LOGO_SIZE);
            if (pos == null) {
                logoFailed = true;
                return ICONS.glyph(Icons.LOGO);
            }
            java.nio.ByteBuffer buf = org.lwjgl.system.MemoryUtil.memAlloc(bytes.length);
            try {
                buf.put(bytes).flip();
                ATLAS.upload(buf, pos[0], pos[1], LOGO_SIZE, LOGO_SIZE);
            } finally {
                org.lwjgl.system.MemoryUtil.memFree(buf);
            }
            float inv = 1f / GlyphAtlas.SIZE;
            logoGlyph = new SdfFont.Glyph(0, LOGO_SIZE, 0f, 0f, LOGO_SIZE, LOGO_SIZE,
                    pos[0] * inv, pos[1] * inv, (pos[0] + LOGO_SIZE) * inv, (pos[1] + LOGO_SIZE) * inv, false);
            return logoGlyph;
        } catch (java.io.IOException e) {
            logoFailed = true;
            return ICONS.glyph(Icons.LOGO);
        }
    }

    private Fonts() {
    }
}
