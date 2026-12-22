package zombie.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import zombie.client.module.Modules;

/**
 * Инициализация клиента: реестр модулей + тик-события.
 */
public final class AquaClient {

    private AquaClient() {
    }

    public static void init() {
        Modules.get().create();
        ClientTickEvents.END_CLIENT_TICK.register(Modules.get()::onTick);
    }
}
