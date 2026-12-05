package aquamarine.aquamarine2.util;

import net.minecraft.client.MinecraftClient;

/** Reads the client FPS (smoothed by MC itself). */
public final class FpsCounter {
    private FpsCounter() {}

    public static int get() {
        try {
            return MinecraftClient.getInstance().getCurrentFps();
        } catch (Throwable t) {
            return 0;
        }
    }
}
