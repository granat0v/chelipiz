package aquamarine.aquamarine2.client;

import net.fabricmc.api.ClientModInitializer;
import zombie.client.AquaClient;

public class Aquamarine2Client implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        AquaClient.init();
    }
}
