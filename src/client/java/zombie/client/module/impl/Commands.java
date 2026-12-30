package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.StringSetting;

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
            return "Prefix must be 1 to 3 characters";
        }
        if (p.startsWith("/")) {
            return "The prefix cannot start with /: those are server commands";
        }
        if (p.chars().anyMatch(Character::isWhitespace)) {
            return "The prefix cannot contain spaces";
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
