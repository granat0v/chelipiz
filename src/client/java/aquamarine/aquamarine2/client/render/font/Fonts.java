package aquamarine.aquamarine2.client.render.font;

/**
 * Typefaces of the client, all sharing one glyph atlas.
 * <ul>
 *   <li>NT Somic (OFL): text and display face, a grotesk with its own Cyrillic forms.</li>
 *   <li>Unbounded Medium (OFL): wide, soft geometric face for the wordmark and the HUD block headers;
 *       its round terminals follow the blob of the logo.</li>
 *   <li>MingCute Fill (Apache-2.0): solid icons, compiled into a small font, see {@link Icons}.</li>
 *   <li>Great Vibes (OFL): the flowing hand used for the name written by hand on the loading screen.</li>
 * </ul>
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/aquamarine2/fonts/";

    public static final SdfFont TEXT = new SdfFont("NT Somic Medium", ROOT + "nt_somic_medium.ttf", ATLAS);
    public static final SdfFont TEXT_BOLD = new SdfFont("NT Somic SemiBold", ROOT + "nt_somic_semibold.ttf", ATLAS);
    public static final SdfFont DISPLAY = new SdfFont("NT Somic Bold", ROOT + "nt_somic_bold.ttf", ATLAS);
    public static final SdfFont BRAND = new SdfFont("Unbounded Medium", ROOT + "unbounded_medium.ttf", ATLAS);
    public static final SdfFont ICONS = new SdfFont("MingCute", ROOT + "mingcute_ui.ttf", ATLAS);
    public static final SdfFont SCRIPT = new SdfFont("Great Vibes", ROOT + "great_vibes.ttf", ATLAS, 72f, 10, 0f);

    private Fonts() {
    }
}
