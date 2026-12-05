package aquamarine.aquamarine2.client.modules.render;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;

public class NoHurtCam extends Module {
    private static NoHurtCam instance;

    public NoHurtCam() {
        super(Category.RENDER, "NoHurtCam", "Убирает тряску камеры при получении урона");
        instance = this;
    }

    public static NoHurtCam get() {
        return instance;
    }

    public static boolean shouldCancel() {
        NoHurtCam m = get();
        return m != null && m.isEnabled();
    }
}
