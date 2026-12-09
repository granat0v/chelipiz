package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.StringSetting;

/** Settings of the chat commands: the prefix. Settings only, on the Settings page of the ClickGui. */
public final class Commands extends Module {
    public final StringSetting prefix = add(new StringSetting("Command prefix", ".")
            .editable(3, cp -> cp > 32 && cp != '/' && cp != 127).notEmpty()
            .describe("Commands start with it: .help, .cfg, .gps, .friends"));

    private static Commands instance;

    public Commands() {
        super("Commands", "Chat commands of the client", Category.CLIENT);
        instance = this;
    }

    @Override
    public boolean isSettingsOnly() {
        return true;
    }

    private static Commands get() {
        if (instance == null) {
            try {
                instance = ModuleManager.get(Commands.class);
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
        return instance;
    }

    public static String prefix() {
        Commands c = get();
        String p = c == null ? "." : c.prefix.get();
        return p == null || p.isEmpty() ? "." : p;
    }

    /** Why {@code p} cannot be the prefix, or null. */
    public static String refusal(String p) {
        if (p == null || p.isEmpty() || p.length() > 3) {
            return "Префикс: от 1 до 3 символов";
        }
        if (p.startsWith("/")) {
            return "Префикс не может начинаться с /: это команды сервера";
        }
        if (p.chars().anyMatch(Character::isWhitespace)) {
            return "В префиксе не может быть пробелов";
        }
        return null;
    }

    public static void setPrefix(String p) {
        Commands c = get();
        if (c != null) {
            c.prefix.set(p);
        }
    }
}
