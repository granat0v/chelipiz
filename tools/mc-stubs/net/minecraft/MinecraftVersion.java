package net.minecraft;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import net.minecraft.resource.PackVersion;
import net.minecraft.util.JsonHelper;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.UUID;

public class MinecraftVersion {
	private static Logger LOGGER;
	public static GameVersion DEVELOPMENT;
	public static GameVersion create(String id, String name) { throw new UnsupportedOperationException(); }
	public static GameVersion create(String id, String name, boolean stable) { throw new UnsupportedOperationException(); }
	private static GameVersion fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	public static GameVersion create() { throw new UnsupportedOperationException(); }
}
