package zombie.client.module.impl.misc;

import zombie.client.module.Module;
import zombie.client.module.ModuleCategory;

/**
 * Уведомления в чате о событиях клиента (например, о переключении модулей).
 */
public class Notifications extends Module {

    private static Notifications instance;

    public Notifications() {
        super("Notifications", "Показывает уведомления о событиях клиента в чате", ModuleCategory.MISC);
        instance = this;
        setEnabled(true);
    }

    public static boolean active() {
        return instance != null && instance.isEnabled();
    }
}
