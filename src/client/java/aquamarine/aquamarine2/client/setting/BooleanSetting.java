package aquamarine.aquamarine2.client.setting;

public final class BooleanSetting extends Setting<Boolean> {
    public float toggleAnim = 0.0f;

    public BooleanSetting(String id, String nameRu, String nameEn, boolean defaultValue) {
        super(id, nameRu, nameEn, defaultValue);
        this.toggleAnim = defaultValue ? 1.0f : 0.0f;
    }

    public void toggle() {
        set(!get());
    }
}
