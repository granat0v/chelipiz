package aquamarine.aquamarine2.client.module.setting;

public final class BooleanSetting extends Setting {
    public boolean value;

    public BooleanSetting(String name, String desc, boolean def) {
        super(name, desc);
        value = def;
    }

    @Override
    public String serialize() {
        return Boolean.toString(value);
    }

    @Override
    public void deserialize(String v) {
        value = Boolean.parseBoolean(v);
    }

    @Override
    public float height() {
        return 22f;
    }
}
