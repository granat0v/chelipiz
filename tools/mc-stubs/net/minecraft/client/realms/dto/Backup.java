package net.minecraft.client.realms.dto;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.JsonUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

public class Backup extends ValueObject {
	private static Logger LOGGER;
	public String backupId;
	public Instant lastModifiedDate;
	public long size;
	public boolean uploadedVersion;
	public Map<String, String> metadata;
	public Map<String, String> changeList;
	public Backup(String backupId, Instant lastModifiedDate, long size, Map<String, String> metadata) { throw new UnsupportedOperationException(); }
	public ZonedDateTime getLastModifiedTime() { throw new UnsupportedOperationException(); }
	public static Backup parse(JsonElement node) { throw new UnsupportedOperationException(); }
	public Backup() {}
}
