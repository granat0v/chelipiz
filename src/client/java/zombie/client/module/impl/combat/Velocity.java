package zombie.client.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import zombie.client.module.Module;
import zombie.client.module.ModuleCategory;
import zombie.client.module.setting.NumberSetting;

/**
 * Уменьшает отбрасывание при получении урона (Velocity).
 * Логика применяется в {@code zombie.client.mixin.client.VelocityMixin}.
 */
public class Velocity extends Module {

    private static Velocity instance;

    public final NumberSetting horizontal = add(new NumberSetting("Horizontal", 0, 0, 100, 1));

    public Velocity() {
        super("Velocity", "Уменьшает отбрасывание при получении урона", ModuleCategory.COMBAT);
        instance = this;
    }

    public static Velocity get() {
        return instance;
    }

    /**
     * Множитель силы отбрасывания (0.0..1.0) для локального игрока.
     */
    public float knockbackScale() {
        return horizontal.getFloat() / 100.0f;
    }

    @Override
    protected void onTick(MinecraftClient client) {
        // Модуль работает через миксин, тик не требуется.
    }
}
