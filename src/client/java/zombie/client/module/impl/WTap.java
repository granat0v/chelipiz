package zombie.client.module.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.NumberSetting;

/** Resets sprint on a hit to boost the knockback you deal (W-tap). */
public final class WTap extends Module {
    private static WTap instance;

    private final NumberSetting hold = add(new NumberSetting("Hold", 2, 1, 6, 1, " ticks"));

    private boolean wasSwinging;
    private long resetUntil;

    public WTap() {
        super("WTap", "Resets sprint on hit to boost knockback", Category.MOVEMENT);
        instance = this;
    }

    /** True while this module owns the short forward/sprint release. */
    public static boolean isResetting() {
        return instance != null && instance.isEnabled() && System.currentTimeMillis() < instance.resetUntil;
    }

    @Override
    protected void onDisable() {
        resetUntil = 0L;
        wasSwinging = false;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null) {
            return;
        }
        boolean swinging = player.handSwinging;
        if (swinging && !wasSwinging && client.crosshairTarget instanceof EntityHitResult) {
            resetUntil = System.currentTimeMillis() + hold.getInt() * 50L;
        }
        wasSwinging = swinging;
        if (System.currentTimeMillis() < resetUntil) {
            player.setSprinting(false);
        }
    }
}
