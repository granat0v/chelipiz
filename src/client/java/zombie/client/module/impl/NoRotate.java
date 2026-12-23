package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;

/** Keeps your look when the server teleports or rotates you. */
public final class NoRotate extends Module {
    public NoRotate() {
        super("NoRotate", "Сервер не меняет ваш взгляд при телепортах", Category.MOVEMENT);
    }

    public static boolean isActive() {
        NoRotate module = ModuleManager.get(NoRotate.class);
        return module != null && module.isEnabled();
    }
}
