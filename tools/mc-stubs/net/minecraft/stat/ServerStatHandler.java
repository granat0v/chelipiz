package net.minecraft.stat;

import com.google.common.collect.Sets;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.network.packet.s2c.play.StatisticsS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.Util;
import net.minecraft.util.path.PathUtil;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ServerStatHandler extends StatHandler {
	private static Gson GSON;
	private static Logger LOGGER;
	private static Codec<Map<Stat<?>, Integer>> CODEC;
	private Path path;
	private Set<Stat<?>> pendingStats;
	public ServerStatHandler(MinecraftServer server, Path path) { throw new UnsupportedOperationException(); }
	public void save() { throw new UnsupportedOperationException(); }
	public void setStat(PlayerEntity player, Stat<?> stat, int value) { throw new UnsupportedOperationException(); }
	public void parse(DataFixer dataFixer, JsonElement json) { throw new UnsupportedOperationException(); }
	protected JsonElement asJson() { throw new UnsupportedOperationException(); }
	public void updateStatSet() { throw new UnsupportedOperationException(); }
	public void sendStats(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private Set<Stat<?>> takePendingStats() { throw new UnsupportedOperationException(); }
	private static <T>Codec<Map<Stat<?>, Integer>> createCodec(StatType<T> statType) { throw new UnsupportedOperationException(); }
	public ServerStatHandler() {}
}
