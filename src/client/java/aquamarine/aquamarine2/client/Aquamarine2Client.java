package aquamarine.aquamarine2.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class Aquamarine2Client implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        HudManager.load();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                ModuleManager.tick();
            }
            HudManager.tick(client);
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            ModuleManager.save();
            aquamarine.aquamarine2.client.media.MediaSession.shutdown();
        });
    }
}
