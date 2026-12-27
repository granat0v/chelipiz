package zombie.client.util;

import net.minecraft.client.MinecraftClient;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;

/**
 * The head of the client tick — where vanilla itself processes clicks. Grim judges every
 * attack, block place and item use against the rotation of the FOLLOWING movement packet,
 * and flags actions that leave AFTER the movement packet of their own tick (its "Post"
 * check). Vanilla clicks happen first and the tick's movement packet follows carrying the
 * look — so that is exactly where this client's actions run too. One movement packet per
 * tick, ever.
 */
public final class TickOrder {

    private TickOrder() {
    }

    /** START_CLIENT_TICK hook: every enabled module gets its head-of-tick action phase. */
    public static void start(MinecraftClient client) {
        Rotations.beginTick();
        for (Module module : ModuleManager.all()) {
            if (module.isEnabled()) {
                try {
                    module.onTickStart();
                } catch (Exception ignored) {
                    // one broken module must never kill the tick for the rest
                }
            }
        }
    }
}
