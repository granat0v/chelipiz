package zombie.client.render.font;

/**
 * Typefaces of the client, all sharing one glyph atlas. A strict two-voice hierarchy:
 * <ul>
 *   <li>Onest Regular (OFL): the text face — calm, narrow, engineering-grade at small sizes.
 *       The variable font renders at its Regular instance; the bold voice is the same face
 *       with a small shader embolden.</li>
 *   <li>Unbounded Regular (OFL): the wide display face for titles and the module list.</li>
 *   <li>Unbounded Light: the wide thin face — wordmark and large captions.</li>
 *   <li>Phosphor Regular (MIT): linear icons with an even stroke, compiled into a small font,
 *       see {@link Icons}.</li>
 * </ul>
 * Glyphs a face does not carry (rare symbols) fall back to Unbounded in the canvas.
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/zombie/fonts/";

    public static final SdfFont TEXT = new SdfFont("Onest", ROOT + "onest.ttf", ATLAS, 48f, 6, 0.12f);
    public static final SdfFont TEXT_BOLD = new SdfFont("Onest Bold", ROOT + "onest.ttf", ATLAS, 48f, 6, 0.42f);
    public static final SdfFont DISPLAY = new SdfFont("Unbounded Regular", ROOT + "unbounded_regular.ttf", ATLAS, 48f, 6, 0.05f);
    public static final SdfFont BRAND = new SdfFont("Unbounded Light", ROOT + "unbounded_light.ttf", ATLAS, 52f, 6, 0.05f);
    public static final SdfFont NICK = new SdfFont("Onest Medium", ROOT + "onest.ttf", ATLAS, 48f, 6, 0.22f);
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
