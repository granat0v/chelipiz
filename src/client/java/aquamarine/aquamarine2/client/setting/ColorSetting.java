package aquamarine.aquamarine2.client.setting;

public final class ColorSetting extends Setting<Integer> {
    private final boolean allowAlpha;

    public ColorSetting(String id, String nameRu, String nameEn, int defaultArgb, boolean allowAlpha) {
        super(id, nameRu, nameEn, defaultArgb);
        this.allowAlpha = allowAlpha;
    }

    public boolean allowAlpha() {
        return allowAlpha;
    }
}
