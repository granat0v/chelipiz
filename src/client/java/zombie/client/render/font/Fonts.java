package zombie.client.render.font;

/**
 * Typefaces of the client, all sharing one glyph atlas. Two families, no template grotesk:
 * <ul>
 *   <li>Jost (OFL, Futura-like geometric): the wide, thin, strict voice — body text, bold labels,
 *       display titles, and the light wide wordmark.</li>
 *   <li>Onest (OFL): the secondary, narrower humanist face for descriptions, names and HUD captions
 *       — the same calm voice, without the width.</li>
 *   <li>Phosphor Regular (MIT): linear icons with an even stroke, compiled into a small font,
 *       see {@link Icons}.</li>
 * </ul>
 * Inter is retained only as a fallback for codepoints missing from Jost or Onest.
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/zombie/fonts/";

    /** Existing Inter face is used only when Jost/Onest does not contain a codepoint. */
    private static final SdfFont FALLBACK = new SdfFont("Inter Medium", ROOT + "inter_medium.ttf", ATLAS);

    public static final SdfFont TEXT = new SdfFont("Jost", ROOT + "jost_regular.ttf", ATLAS);
    public static final SdfFont TEXT_BOLD = new SdfFont("Jost Medium", ROOT + "jost_medium.ttf", ATLAS);
    public static final SdfFont DISPLAY = new SdfFont("Jost", ROOT + "jost_regular.ttf", ATLAS);
    public static final SdfFont BRAND = new SdfFont("Jost Light", ROOT + "jost_light.ttf", ATLAS);
    /** Secondary copy is deliberately narrower than the primary face, without becoming monospace. */
    public static final SdfFont SECONDARY = new SdfFont("Onest", ROOT + "onest_regular.ttf", ATLAS);
    public static final SdfFont NICK = new SdfFont("Onest Medium", ROOT + "onest_medium.ttf", ATLAS);
    public static final SdfFont ICONS = new SdfFont("Phosphor", ROOT + "phosphor_ui.ttf", ATLAS);

    static {
        TEXT.setFallback(FALLBACK);
        TEXT_BOLD.setFallback(FALLBACK);
        DISPLAY.setFallback(FALLBACK);
        BRAND.setFallback(FALLBACK);
        SECONDARY.setFallback(FALLBACK);
        NICK.setFallback(FALLBACK);
    }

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
                    pos[0] * inv, pos[1] * inv, (pos[0] + LOGO_SIZE) * inv, (pos[1] + LOGO_SIZE) * inv, false, null);
            return logoGlyph;
        } catch (java.io.IOException e) {
            logoFailed = true;
            return ICONS.glyph(Icons.LOGO);
        }
    }

    private Fonts() {
    }
}
