package aquamarine.aquamarine2.client.module.setting;

public final class ButtonSetting extends Setting {
    public final Runnable action;

    public ButtonSetting(String name, String desc, Runnable action) {
        super(name, desc);
        this.action = action;
    }

    @Override
    public String serialize() {
        return "";
    }

    @Override
    public void deserialize(String v) {
    }

    @Override
    public float height() {
        return 24f;
    }
}
