package zombie.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import zombie.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ZombieClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // the interface is Russian: settings of the ported effects carry English keys translated from lang/ru.json
        zombie.client.i18n.Lang.set(zombie.client.i18n.Lang.Language.RU);
        zombie.client.aqua.render.AquaPipelines.init();
        ModuleManager.init();
        zombie.client.aqua.config.ConfigManager.load();
        zombie.client.aqua.hud.HudManager.INSTANCE.register();
        zombie.client.aqua.hud.MediaSessionTracker.INSTANCE.start();
        zombie.client.module.Module.watchToggles((module, enabled) ->
                zombie.client.aqua.hud.NotificationManager.INSTANCE.onModuleToggled(module));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                zombie.client.render.fx.FxEvents.tick();
                zombie.client.dev.FxBench.tick();
                ModuleManager.tick();
                zombie.client.aqua.hud.HudManager.INSTANCE.onClientTick(client);
            }
            zombie.client.discord.DiscordIpc.tick(client);
        });
        // the offline account chosen last time is put back once the game is up
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            zombie.client.account.AccountManager.INSTANCE.restoreRemembered();
            zombie.client.discord.DiscordIpc.start();
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            zombie.client.aqua.config.ConfigManager.save();
            zombie.client.aqua.hud.MediaSessionTracker.INSTANCE.stop();
            zombie.client.media.MediaSession.shutdown();
        });
    }
}
