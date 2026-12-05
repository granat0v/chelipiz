package aquamarine.aquamarine2;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Aquamarine2 implements ModInitializer {
    public static final String MOD_ID = "aquamarine2";
    public static final String CLIENT_NAME = "Aquamarine";
    public static final String CLIENT_VERSION = "1.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(CLIENT_NAME);

    @Override
    public void onInitialize() {
        LOGGER.info("{} {} initialized.", CLIENT_NAME, CLIENT_VERSION);
    }
}
