package zombie.client.render.font;

/**
 * Typefaces of the client, all sharing one glyph atlas. A strict geometric hierarchy:
 * <ul>
 *   <li>Jost Book / Medium (OFL): the wide geometric body face — even, calm, engineering-clean.</li>
 *   <li>Jost Light: the wide thin display face — wordmark, page titles, the large captions.</li>
 *   <li>Fira Sans Medium: the narrower secondary face for names and HUD captions (the Discord nick).</li>
 *   <li>Fira Sans Regular: fallback for the rare glyphs the geometric face does not carry.</li>
 *   <li>Phosphor Regular (MIT): linear icons with an even stroke, compiled into a small font,
 *       see {@link Icons}.</li>
 * </ul>
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/zombie/fonts/";

    public static final SdfFont TEXT = new SdfFont("Jost Book", ROOT + "jost_book.ttf", ATLAS, 48f, 6, 0.22f);
    public static final SdfFont TEXT_BOLD = new SdfFont("Jost Medium", ROOT + "jost_medium.ttf", ATLAS, 48f, 6, 0.18f);
    public static final SdfFont DISPLAY = new SdfFont("Jost Book Display", ROOT + "jost_book.ttf", ATLAS, 48f, 6, 0.3f);
    public static final SdfFont BRAND = new SdfFont("Jost Light", ROOT + "jost_light.ttf", ATLAS, 52f, 6, 0.1f);
    public static final SdfFont NICK = new SdfFont("Fira Sans Medium", ROOT + "fira_medium.ttf", ATLAS, 48f, 6, 0.1f);
    public static final SdfFont FALLBACK = new SdfFont("Fira Sans Regular", ROOT + "fira_regular.ttf", ATLAS, 48f, 6, 0.1f);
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
