package aquamarine.aquamarine2.client.api;

import com.google.gson.JsonElement;

/**
 * Base class for a module setting. Each setting knows how to serialise/deserialise
 * its own value so the config system stays generic.
 */
public abstract class Setting {

    public final String name;

    public Setting(String name) {
        this.name = name;
    }

    public abstract JsonElement write();

    public abstract void read(JsonElement e);
}
