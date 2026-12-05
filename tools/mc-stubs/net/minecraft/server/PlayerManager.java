package net.minecraft.server;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import net.minecraft.advancement.PlayerAdvancementTracker;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SentMessage;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.network.state.PlayStateFactories;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.ServerDynamicRegistryType;
import net.minecraft.registry.tag.TagPacketSerializer;
import net.minecraft.scoreboard.*;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.dedicated.management.listener.ManagementListener;
import net.minecraft.server.network.ConnectedClientData;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.ServerStatHandler;
import net.minecraft.stat.Stats;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.NameToIdCache;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.path.PathUtil;
import net.minecraft.world.PlayerSaveHandler;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import net.minecraft.world.WorldProperties;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.border.WorldBorderListener;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class PlayerManager {
	public static File BANNED_PLAYERS_FILE;
	public static File BANNED_IPS_FILE;
	public static File OPERATORS_FILE;
	public static File WHITELIST_FILE;
	public static Text FILTERED_FULL_TEXT;
	public static Text DUPLICATE_LOGIN_TEXT;
	private static Logger LOGGER;
	private static int LATENCY_UPDATE_INTERVAL;
	private static SimpleDateFormat DATE_FORMATTER;
	private MinecraftServer server;
	private List<ServerPlayerEntity> players;
	private Map<UUID, ServerPlayerEntity> playerMap;
	private BannedPlayerList bannedProfiles;
	private BannedIpList bannedIps;
	private OperatorList ops;
	private Whitelist whitelist;
	private Map<UUID, ServerStatHandler> statisticsMap;
	private Map<UUID, PlayerAdvancementTracker> advancementTrackers;
	private PlayerSaveHandler saveHandler;
	private CombinedDynamicRegistries<ServerDynamicRegistryType> registryManager;
	private int viewDistance;
	private int simulationDistance;
	private boolean cheatsAllowed;
	private int latencyUpdateTimer;
	public PlayerManager(MinecraftServer server, CombinedDynamicRegistries<ServerDynamicRegistryType> registryManager, PlayerSaveHandler saveHandler, ManagementListener managementListener) { throw new UnsupportedOperationException(); }
	public void onPlayerConnect(ClientConnection connection, ServerPlayerEntity player, ConnectedClientData clientData) { throw new UnsupportedOperationException(); }
	protected void sendScoreboard(ServerScoreboard scoreboard, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void setMainWorld(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Optional<NbtCompound> loadPlayerData(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	protected void savePlayerData(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void remove(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public Text checkCanJoin(SocketAddress address, PlayerConfigEntry configEntry) { throw new UnsupportedOperationException(); }
	public boolean disconnectDuplicateLogins(UUID uuid) { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity respawnPlayer(ServerPlayerEntity player, boolean alive, Entity.RemovalReason removalReason) { throw new UnsupportedOperationException(); }
	public void sendStatusEffects(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void sendStatusEffects(LivingEntity entity, ServerPlayNetworkHandler networkHandler) { throw new UnsupportedOperationException(); }
	public void sendCommandTree(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void updatePlayerLatency() { throw new UnsupportedOperationException(); }
	public void sendToAll(Packet<?> packet) { throw new UnsupportedOperationException(); }
	public void sendToDimension(Packet<?> packet, RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
	public void sendToTeam(PlayerEntity source, Text message) { throw new UnsupportedOperationException(); }
	public void sendToOtherTeams(PlayerEntity source, Text message) { throw new UnsupportedOperationException(); }
	public String[] getPlayerNames() { throw new UnsupportedOperationException(); }
	public BannedPlayerList getUserBanList() { throw new UnsupportedOperationException(); }
	public BannedIpList getIpBanList() { throw new UnsupportedOperationException(); }
	public void addToOperators(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public void addToOperators(PlayerConfigEntry player, Optional<LeveledPermissionPredicate> permissionLevel, Optional<Boolean> canBypassPlayerLimit) { throw new UnsupportedOperationException(); }
	public void removeFromOperators(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	private void sendCommandTree(ServerPlayerEntity player, LeveledPermissionPredicate permissions) { throw new UnsupportedOperationException(); }
	public boolean isWhitelisted(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public boolean isOperator(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayer(String name) { throw new UnsupportedOperationException(); }
	public void sendToAround(PlayerEntity player, double x, double y, double z, double distance, RegistryKey<World> worldKey, Packet<?> packet) { throw new UnsupportedOperationException(); }
	public void saveAllPlayerData() { throw new UnsupportedOperationException(); }
	public Whitelist getWhitelist() { throw new UnsupportedOperationException(); }
	public String[] getWhitelistedNames() { throw new UnsupportedOperationException(); }
	public OperatorList getOpList() { throw new UnsupportedOperationException(); }
	public String[] getOpNames() { throw new UnsupportedOperationException(); }
	public void reloadWhitelist() { throw new UnsupportedOperationException(); }
	public void sendWorldInfo(ServerPlayerEntity player, ServerWorld world) { throw new UnsupportedOperationException(); }
	public void sendPlayerStatus(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public int getCurrentPlayerCount() { throw new UnsupportedOperationException(); }
	public int getMaxPlayerCount() { throw new UnsupportedOperationException(); }
	public boolean isWhitelistEnabled() { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayersByIp(String ip) { throw new UnsupportedOperationException(); }
	public int getViewDistance() { throw new UnsupportedOperationException(); }
	public int getSimulationDistance() { throw new UnsupportedOperationException(); }
	public MinecraftServer getServer() { throw new UnsupportedOperationException(); }
	public NbtCompound getUserData() { throw new UnsupportedOperationException(); }
	public void setCheatsAllowed(boolean cheatsAllowed) { throw new UnsupportedOperationException(); }
	public void disconnectAllPlayers() { throw new UnsupportedOperationException(); }
	public void broadcast(Text message, boolean overlay) { throw new UnsupportedOperationException(); }
	public void broadcast(Text message, Function<ServerPlayerEntity, Text> playerMessageFactory, boolean overlay) { throw new UnsupportedOperationException(); }
	public void broadcast(SignedMessage message, ServerCommandSource source, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	public void broadcast(SignedMessage message, ServerPlayerEntity sender, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	private void broadcast(SignedMessage message, Predicate<ServerPlayerEntity> shouldSendFiltered, ServerPlayerEntity sender, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	private boolean verify(SignedMessage message) { throw new UnsupportedOperationException(); }
	public ServerStatHandler createStatHandler(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private Path locateStatFilePath(GameProfile profile) { throw new UnsupportedOperationException(); }
	public PlayerAdvancementTracker getAdvancementTracker(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void setViewDistance(int viewDistance) { throw new UnsupportedOperationException(); }
	public void setSimulationDistance(int simulationDistance) { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayerList() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayer(UUID uuid) { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity isAlreadyConnected(String playerName) { throw new UnsupportedOperationException(); }
	public boolean canBypassPlayerLimit(PlayerConfigEntry configEntry) { throw new UnsupportedOperationException(); }
	public void onDataPacksReloaded() { throw new UnsupportedOperationException(); }
	public boolean areCheatsAllowed() { throw new UnsupportedOperationException(); }
	public PlayerManager() {}
}
