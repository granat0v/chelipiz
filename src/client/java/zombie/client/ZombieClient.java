package zombie.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import zombie.client.hud.HudManager;
import zombie.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ZombieClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // the interface is Russian: settings of the ported effects carry English keys translated from lang/ru.json
        zombie.client.i18n.Lang.set(zombie.client.i18n.Lang.Language.RU);
        ModuleManager.init();
        HudManager.load();
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                zombie.client.util.TickOrder.start(client);
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                zombie.client.render.fx.FxEvents.tick();
                zombie.client.dev.FxBench.tick();
                ModuleManager.tick();
            }
            HudManager.tick(client);
        });
        // the offline account chosen last time is put back once the game is up
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> zombie.client.account.AccountManager.INSTANCE.restoreRemembered());
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            ModuleManager.save();
            zombie.client.media.MediaSession.shutdown();
        });
    }
}
