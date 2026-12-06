package aquamarine.aquamarine2.client.render.font;

/**
 * Typefaces of the client.
 * Onest is the text face (UI labels, values), Unbounded is the display face (titles, headings),
 * Lucide provides line icons. All of them share one glyph atlas.
 */
public final class Fonts {
    public static final GlyphAtlas ATLAS = new GlyphAtlas();

    private static final String ROOT = "/assets/aquamarine2/fonts/";

    public static final SdfFont TEXT = new SdfFont("Onest Medium", ROOT + "onest_medium.ttf", ATLAS);
    public static final SdfFont TEXT_BOLD = new SdfFont("Onest SemiBold", ROOT + "onest_semibold.ttf", ATLAS);
    public static final SdfFont DISPLAY = new SdfFont("Unbounded Medium", ROOT + "unbounded_medium.ttf", ATLAS);
    public static final SdfFont ICONS = new SdfFont("Lucide", ROOT + "lucide_ui.ttf", ATLAS);

    private Fonts() {
    }
}
