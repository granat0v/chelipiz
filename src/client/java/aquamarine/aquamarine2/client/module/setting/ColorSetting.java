package aquamarine.aquamarine2.client.module.setting;

public final class ColorSetting extends Setting {
    public int value;

    public ColorSetting(String name, String desc, int def) {
        super(name, desc);
        value = def;
    }

    @Override
    public String serialize() {
        return Integer.toString(value);
    }

    @Override
    public void deserialize(String v) {
        try {
            value = Integer.parseInt(v);
        } catch (NumberFormatException ignored) {
        }
    }

    @Override
    public float height() {
        return 22f;
    }
}
