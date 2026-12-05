package net.minecraft.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;

public class QuickPlayLogger {
	private static QuickPlayLogger NOOP;
	private static Logger LOGGER;
	private static Gson GSON;
	private Path path;
	private QuickPlayWorld world;
	public QuickPlayLogger(String relativePath) { throw new UnsupportedOperationException(); }
	public static QuickPlayLogger create(String relativePath) { throw new UnsupportedOperationException(); }
	public void setWorld(WorldType worldType, String id, String name) { throw new UnsupportedOperationException(); }
	public void save(MinecraftClient client) { throw new UnsupportedOperationException(); }
	record Log(QuickPlayWorld quickPlayWorld, Instant lastPlayedTime, GameMode gameMode) {
		static Codec<Log> CODEC;
	}
	record QuickPlayWorld(WorldType type, String id, String name) {
		static MapCodec<QuickPlayWorld> CODEC;
	}
	public enum WorldType implements StringIdentifiable {
		SINGLEPLAYER, MULTIPLAYER, REALMS;
		WorldType() {}
		static Codec<WorldType> CODEC;
		private String id;
		WorldType(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public QuickPlayLogger() {}
}
