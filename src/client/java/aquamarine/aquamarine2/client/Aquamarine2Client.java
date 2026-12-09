package aquamarine.aquamarine2.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class Aquamarine2Client implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // the interface is Russian: settings of the ported effects carry English keys translated from lang/ru.json
        aquamarine.aquamarine2.client.i18n.Lang.set(aquamarine.aquamarine2.client.i18n.Lang.Language.RU);
        ModuleManager.init();
        HudManager.load();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                aquamarine.aquamarine2.client.render.fx.FxEvents.tick();
                aquamarine.aquamarine2.client.dev.FxBench.tick();
                ModuleManager.tick();
            }
            HudManager.tick(client);
        });
        // the offline account chosen last time is put back once the game is up
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> aquamarine.aquamarine2.client.account.AccountManager.INSTANCE.restoreRemembered());
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            ModuleManager.save();
            aquamarine.aquamarine2.client.media.MediaSession.shutdown();
        });
    }
}
