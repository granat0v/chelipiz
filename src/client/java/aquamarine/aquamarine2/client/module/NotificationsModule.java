package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;

/** Controls animated toast notifications in the bottom-right corner. */
public final class NotificationsModule extends Module {
    public final BooleanSetting moduleToggles = new BooleanSetting("Module Toggle Toasts", true);

    public NotificationsModule() {
        super("Notifications", Category.HUD, "Animated slide-in toast notifications with lifetime bar");
        addSetting(moduleToggles);
        enabled = true;
    }

    @Override
    public void onClientTick() {
        Aquamarine.get().themes().settings().toggleNotifications = enabled && moduleToggles.get();
    }

    @Override
    protected void onToggle(boolean enabled) {
        Aquamarine.get().themes().settings().toggleNotifications = enabled && moduleToggles.get();
    }
}
