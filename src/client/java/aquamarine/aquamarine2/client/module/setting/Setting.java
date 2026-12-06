package aquamarine.aquamarine2.client.module.setting;

/** Base class for a module setting. Values serialize to strings for Config. */
public abstract class Setting {
    public final String name;
    public final String desc;

    protected Setting(String name, String desc) {
        this.name = name;
        this.desc = desc;
    }

    public abstract String serialize();

    public abstract void deserialize(String value);

    /** Rendered height in GUI pixels (for layout). */
    public abstract float height();
}
