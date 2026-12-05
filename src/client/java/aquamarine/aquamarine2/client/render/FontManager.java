package aquamarine.aquamarine2.client.render;

/**
 * Manages Primary UI fonts (Onest / Golos Text, weights 400/500/600) and Secondary Monospace font (JetBrains Mono).
 */
public final class FontManager implements AutoCloseable {
    public enum PrimaryFamily {
        ONEST("Onest"),
        GOLOS("Golos Text");

        private final String displayName;

        PrimaryFamily(String displayName) {
            this.displayName = displayName;
        }

        public String displayName() {
            return displayName;
        }
    }

    private PrimaryFamily activeFamily = PrimaryFamily.ONEST;
    private float sizeOffset = 0.0f;

    private final FontAtlas onestRegular = new FontAtlas("/assets/aquamarine2/fonts/Onest-Regular.ttf");
    private final FontAtlas onestMedium = new FontAtlas("/assets/aquamarine2/fonts/Onest-Medium.ttf");
    private final FontAtlas onestSemiBold = new FontAtlas("/assets/aquamarine2/fonts/Onest-SemiBold.ttf");

    private final FontAtlas golosRegular = new FontAtlas("/assets/aquamarine2/fonts/GolosText-Regular.ttf");
    private final FontAtlas golosMedium = new FontAtlas("/assets/aquamarine2/fonts/GolosText-Medium.ttf");
    private final FontAtlas golosSemiBold = new FontAtlas("/assets/aquamarine2/fonts/GolosText-SemiBold.ttf");

    private final FontAtlas monoRegular = new FontAtlas("/assets/aquamarine2/fonts/JetBrainsMono-Regular.ttf");
    private final FontAtlas monoMedium = new FontAtlas("/assets/aquamarine2/fonts/JetBrainsMono-Medium.ttf");

    public void updateScale(float pixelRatio) {
        if (activeFamily == PrimaryFamily.ONEST) {
            onestRegular.ensureBaked(pixelRatio);
            onestMedium.ensureBaked(pixelRatio);
            onestSemiBold.ensureBaked(pixelRatio);
        } else {
            golosRegular.ensureBaked(pixelRatio);
            golosMedium.ensureBaked(pixelRatio);
            golosSemiBold.ensureBaked(pixelRatio);
        }
        monoRegular.ensureBaked(pixelRatio);
        monoMedium.ensureBaked(pixelRatio);
    }

    public PrimaryFamily getActiveFamily() {
        return activeFamily;
    }

    public void setActiveFamily(PrimaryFamily family) {
        if (family != null) {
            this.activeFamily = family;
        }
    }

    public float getSizeOffset() {
        return sizeOffset;
    }

    public void setSizeOffset(float offset) {
        this.sizeOffset = Math.max(-2.0f, Math.min(3.0f, offset));
    }

    public FontAtlas regular() {
        return activeFamily == PrimaryFamily.ONEST ? onestRegular : golosRegular;
    }

    public FontAtlas medium() {
        return activeFamily == PrimaryFamily.ONEST ? onestMedium : golosMedium;
    }

    public FontAtlas semiBold() {
        return activeFamily == PrimaryFamily.ONEST ? onestSemiBold : golosSemiBold;
    }

    public FontAtlas mono() {
        return monoRegular;
    }

    public FontAtlas monoMedium() {
        return monoMedium;
    }

    @Override
    public void close() {
        onestRegular.close();
        onestMedium.close();
        onestSemiBold.close();
        golosRegular.close();
        golosMedium.close();
        golosSemiBold.close();
        monoRegular.close();
        monoMedium.close();
    }
}
