package zombie.client.module.impl.misc;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import zombie.client.module.Module;
import zombie.client.module.ModuleCategory;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;

/**
 * Периодически двигается при бездействии, чтобы не быть кикнутым за AFK.
 */
public class AntiAFK extends Module {

    public final NumberSetting delay = add(new NumberSetting("Delay", 10, 3, 120, 1));
    public final ModeSetting action = add(new ModeSetting("Action", "Both", "Swing", "Rotate", "Both"));

    private long lastActionMillis;

    public AntiAFK() {
        super("AntiAFK", "Периодически двигается, чтобы не быть кикнутым за бездействие", ModuleCategory.MISC);
    }

    @Override
    protected void onEnable() {
        lastActionMillis = System.currentTimeMillis();
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        boolean active = client.options.forwardKey.isPressed()
                || client.options.backKey.isPressed()
                || client.options.leftKey.isPressed()
                || client.options.rightKey.isPressed()
                || client.options.jumpKey.isPressed()
                || client.options.attackKey.isPressed()
                || client.options.useKey.isPressed();
        long now = System.currentTimeMillis();
        if (active) {
            lastActionMillis = now;
            return;
        }
        if (now - lastActionMillis < delay.getInt() * 1000L) {
            return;
        }
        if (action.is("Swing") || action.is("Both")) {
            client.player.swingHand(Hand.MAIN_HAND);
        }
        if (action.is("Rotate") || action.is("Both")) {
            client.player.setYaw(client.player.getYaw() + 45.0f);
        }
        lastActionMillis = now;
    }
}
