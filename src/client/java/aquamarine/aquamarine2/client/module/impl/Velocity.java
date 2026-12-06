package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import net.minecraft.util.math.Vec3d;

/** Scales the knockback the server applies to the player: hits and explosions. */
public final class Velocity extends Module {
    private final NumberSetting horizontal = add(new NumberSetting("По горизонтали", 0, 0, 100, 1, "%"));
    private final NumberSetting vertical = add(new NumberSetting("По вертикали", 0, 0, 100, 1, "%"));

    public Velocity() {
        super("Velocity", "Ослабляет отбрасывание от ударов и взрывов", Category.COMBAT);
    }

    @Override
    public String suffix() {
        return horizontal.get().intValue() + "% " + vertical.get().intValue() + "%";
    }

    public static Velocity active() {
        Velocity v = ModuleManager.get(Velocity.class);
        return v.isEnabled() ? v : null;
    }

    /** New velocity for an absolute velocity update: only the given share of the change is applied. */
    public Vec3d blend(Vec3d current, Vec3d incoming) {
        double h = horizontal.get() / 100.0;
        double v = vertical.get() / 100.0;
        return new Vec3d(current.x + (incoming.x - current.x) * h,
                current.y + (incoming.y - current.y) * v,
                current.z + (incoming.z - current.z) * h);
    }

    /** Scales an additive push such as explosion knockback. */
    public Vec3d scale(Vec3d push) {
        double h = horizontal.get() / 100.0;
        double v = vertical.get() / 100.0;
        return new Vec3d(push.x * h, push.y * v, push.z * h);
    }
}
