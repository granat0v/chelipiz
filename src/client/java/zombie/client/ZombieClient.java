package zombie.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import zombie.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ZombieClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // the interface is English: the language tables only translate when something asks for them
        ModuleManager.init();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                zombie.client.render.fx.FxEvents.tick();
                zombie.client.dev.FxBench.tick();
                ModuleManager.tick();
            }
            zombie.client.discord.DiscordIpc.tick(client);
        });
        // the offline account chosen last time is put back once the game is up
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            zombie.client.account.AccountManager.INSTANCE.restoreRemembered();
            zombie.client.discord.DiscordIpc.start();
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            ModuleManager.save();
            zombie.client.media.MediaSession.shutdown();
        });
    }
}
