package aquamarine.aquamarine2.client.modules.player;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;
import net.minecraft.client.MinecraftClient;

public class AutoRespawn extends Module {
    private static AutoRespawn instance;

    public AutoRespawn() {
        super(Category.PLAYER, "AutoRespawn", "Мгновенно возрождается после смерти");
        instance = this;
    }

    public static AutoRespawn get() {
        return instance;
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player != null && !mc.player.isAlive() && mc.player.getHealth() <= 0.0f) {
            if (mc.player.deathTime > 10) {
                mc.player.requestRespawn();
                mc.setScreen(null);
            }
        }
    }
}
