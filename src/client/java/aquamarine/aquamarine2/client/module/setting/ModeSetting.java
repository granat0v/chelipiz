package aquamarine.aquamarine2.client.module.setting;

public final class ModeSetting extends Setting {
    public final String[] options;
    public int index;

    public ModeSetting(String name, String desc, int defIndex, String... options) {
        super(name, desc);
        this.options = options;
        index = defIndex;
    }

    public String get() {
        return options[index];
    }

    public void cycle() {
        index = (index + 1) % options.length;
    }

    @Override
    public String serialize() {
        return Integer.toString(index);
    }

    @Override
    public void deserialize(String v) {
        try {
            index = Math.max(0, Math.min(options.length - 1, Integer.parseInt(v)));
        } catch (NumberFormatException ignored) {
        }
    }

    @Override
    public float height() {
        return 22f;
    }
}
