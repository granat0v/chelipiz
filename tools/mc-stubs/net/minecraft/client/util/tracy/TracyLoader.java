package net.minecraft.client.util.tracy;

import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogListeners;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.event.Level;

public class TracyLoader {
	private static int COLOR_DEBUG;
	private static int COLOR_WARN;
	private static int COLOR_ERROR;
	private static int COLOR_DEFAULT;
	private static boolean loaded;
	public static void load() { throw new UnsupportedOperationException(); }
	private static int getColor(Level level) { throw new UnsupportedOperationException(); }
}
