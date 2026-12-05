package net.minecraft.client.realms.util;

import com.google.gson.annotations.SerializedName;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.realms.CheckedGson;
import net.minecraft.client.realms.RealmsSerializable;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class RealmsPersistence {
	private static String FILE_NAME;
	private static CheckedGson CHECKED_GSON;
	private static Logger LOGGER;
	public RealmsPersistence.RealmsPersistenceData load() { throw new UnsupportedOperationException(); }
	public void save(RealmsPersistence.RealmsPersistenceData data) { throw new UnsupportedOperationException(); }
	public static RealmsPersistence.RealmsPersistenceData readFile() { throw new UnsupportedOperationException(); }
	public static void writeFile(RealmsPersistence.RealmsPersistenceData data) { throw new UnsupportedOperationException(); }
	private static Path getFile() { throw new UnsupportedOperationException(); }
	public static class RealmsPersistenceData implements RealmsSerializable {
		public String newsLink;
		public boolean hasUnreadNews;
	}
}
