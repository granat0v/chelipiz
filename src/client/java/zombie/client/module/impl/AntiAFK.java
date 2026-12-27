package zombie.client.module.impl;

import net.minecraft.util.Hand;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;

/** Moves periodically when idle so the server does not kick you. */
public final class AntiAFK extends Module {
    private final NumberSetting delay = add(new NumberSetting("Delay", 10, 3, 300, 1).suffix(" s"));
    private final ModeSetting action = add(new ModeSetting("Action", "Both", "Swing", "Rotate", "Both"));

    private long lastActionMillis;

    public AntiAFK() {
        super("AntiAFK", "Moves periodically when idle so the server does not kick you", Category.PLAYER);
    }

    @Override
    protected void onEnable() {
        lastActionMillis = System.currentTimeMillis();
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        boolean active = mc.options.forwardKey.isPressed()
                || mc.options.backKey.isPressed()
                || mc.options.leftKey.isPressed()
                || mc.options.rightKey.isPressed()
                || mc.options.jumpKey.isPressed()
                || mc.options.attackKey.isPressed()
                || mc.options.useKey.isPressed();
        long now = System.currentTimeMillis();
        if (active) {
            lastActionMillis = now;
            return;
        }
        if (now - lastActionMillis < delay.getInt() * 1000L) {
            return;
        }
        if (action.is("Swing") || action.is("Both")) {
            mc.player.swingHand(Hand.MAIN_HAND);
        }
        if (action.is("Rotate") || action.is("Both")) {
            mc.player.setYaw(mc.player.getYaw() + 45.0f);
        }
        lastActionMillis = now;
    }
}
