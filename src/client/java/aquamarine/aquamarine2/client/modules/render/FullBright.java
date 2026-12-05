package aquamarine.aquamarine2.client.modules.render;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;

public class FullBright extends Module {
    private static FullBright instance;

    public FullBright() {
        super(Category.RENDER, "FullBright", "Максимальная яркость, не зависит от освещения");
        instance = this;
    }

    public static FullBright get() {
        return instance;
    }

    /** Called by the gamma mixin. */
    public static double overrideGamma(double original) {
        FullBright fb = get();
        if (fb != null && fb.isEnabled()) return 16.0;
        return original;
    }
}
