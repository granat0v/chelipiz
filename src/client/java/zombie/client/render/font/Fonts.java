package zombie.client.render.font;

/**
 * Typefaces of the client, all sharing one glyph atlas.
 * <ul>
 *   <li>NT Somic (OFL): text and display face, a grotesk with its own Cyrillic forms.</li>
 *   <li>Unbounded Medium (OFL): wide, soft geometric face for the wordmark and the HUD block headers;
 *       its round terminals follow the blob of the logo.</li>
 *   <li>MingCute Fill (Apache-2.0): solid icons, compiled into a small font, see {@link Icons}.</li>
 * </ul>
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/zombie/fonts/";

    public static final SdfFont TEXT = new SdfFont("NT Somic Medium", ROOT + "nt_somic_medium.ttf", ATLAS);
    public static final SdfFont TEXT_BOLD = new SdfFont("NT Somic SemiBold", ROOT + "nt_somic_semibold.ttf", ATLAS);
    public static final SdfFont DISPLAY = new SdfFont("NT Somic Bold", ROOT + "nt_somic_bold.ttf", ATLAS);
    public static final SdfFont BRAND = new SdfFont("Unbounded Medium", ROOT + "unbounded_medium.ttf", ATLAS);
    public static final SdfFont ICONS = new SdfFont("MingCute", ROOT + "mingcute_ui.ttf", ATLAS);

    // Plants vs. Zombies menu faces: carved playful display + warm hand-lettered UI + Minecraft-style nametag pixel font
    public static final SdfFont PVZ_TITLE = new SdfFont("Underdog", ROOT + "underdog_regular.ttf", ATLAS, 48f, 5, 0.08f);
    public static final SdfFont PVZ_UI = new SdfFont("Balsamiq Sans Bold", "/assets/zombie/font/balsamiq_bold.ttf", ATLAS, 44f, 5, 0f);
    public static final SdfFont PVZ_TEXT = new SdfFont("Balsamiq Sans", ROOT + "balsamiq_regular.ttf", ATLAS, 44f, 5, 0f);
    public static final SdfFont MC_TAG = new SdfFont("Press Start 2P", ROOT + "mc_pixel.ttf", ATLAS, 32f, 3, 0f);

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
