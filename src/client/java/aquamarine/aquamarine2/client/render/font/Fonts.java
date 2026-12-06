package aquamarine.aquamarine2.client.render.font;

/**
 * Typefaces of the client, all sharing one glyph atlas.
 * <ul>
 *   <li>NT Somic (OFL): text and display face, a grotesk with its own Cyrillic forms.</li>
 *   <li>Ballet (OFL, optical size 16 instance): Spencerian pointed-pen script, used only for the wordmark.
 *       Its hairlines are generated at a higher resolution and slightly emboldened so they stay visible
 *       at HUD sizes.</li>
 *   <li>MingCute Fill (Apache-2.0): solid icons, compiled into a small font, see {@link Icons}.</li>
 * </ul>
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/aquamarine2/fonts/";

    public static final SdfFont TEXT = new SdfFont("NT Somic Medium", ROOT + "nt_somic_medium.ttf", ATLAS);
    public static final SdfFont TEXT_BOLD = new SdfFont("NT Somic SemiBold", ROOT + "nt_somic_semibold.ttf", ATLAS);
    public static final SdfFont DISPLAY = new SdfFont("NT Somic Bold", ROOT + "nt_somic_bold.ttf", ATLAS);
    public static final SdfFont SCRIPT = new SdfFont("Ballet", ROOT + "ballet_script.ttf", ATLAS, 112f, 10, 0.18f);
    public static final SdfFont ICONS = new SdfFont("MingCute", ROOT + "mingcute_ui.ttf", ATLAS);

    private Fonts() {
    }
}
