package net.minecraft.entity.boss.dragon;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.*;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.EndPortalBlockEntity;
import net.minecraft.block.pattern.BlockPattern;
import net.minecraft.block.pattern.BlockPatternBuilder;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.boss.dragon.phase.PhaseType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.predicate.block.BlockPredicate;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ChunkLevelType;
import net.minecraft.server.world.ChunkTicketType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.gen.feature.EndConfiguredFeatures;
import net.minecraft.world.gen.feature.EndPortalFeature;
import net.minecraft.world.gen.feature.EndSpikeFeature;
import net.minecraft.world.gen.feature.FeatureConfig;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Predicate;

public class EnderDragonFight {
	private static Logger LOGGER;
	private static int CHECK_DRAGON_SEEN_INTERVAL;
	private static int CRYSTAL_COUNTING_INTERVAL;
	public static int PLAYER_UPDATE_INTERVAL;
	private static int ISLAND_SIZE;
	public static int DRAGON_CHUNK_TICKET_LEVEL;
	private static int GATEWAY_PLACEMENT_RADIUS;
	private static int GATEWAY_COUNT;
	public static int SPAWN_Y;
	private static int GATEWAY_Y;
	private static int BEDROCK_SEARCH_DEPTH;
	private static int PORTAL_CHUNK_LIGHTING_RADIUS;
	private static int PORTAL_CHUNK_LIGHTING_CHUNK_SIZE;
	private static double BOSS_BAR_SHOW_RADIUS;
	private static int PORTAL_PATTERN_CENTER;
	private Predicate<Entity> showBossBarPredicate;
	private ServerBossBar bossBar;
	private ServerWorld world;
	private BlockPos origin;
	private ObjectArrayList<Integer> gateways;
	private BlockPattern endPortalPattern;
	private int dragonSeenTimer;
	private int endCrystalsAlive;
	private int crystalCountTimer;
	private int playerUpdateTimer;
	private boolean dragonKilled;
	private boolean previouslyKilled;
	private boolean skipChunksLoadedCheck;
	private UUID dragonUuid;
	private boolean doLegacyCheck;
	private BlockPos exitPortalLocation;
	private EnderDragonSpawnState dragonSpawnState;
	private int spawnStateTimer;
	private List<EndCrystalEntity> crystals;
	public EnderDragonFight(ServerWorld world, long gatewaysSeed, EnderDragonFight.Data data) { throw new UnsupportedOperationException(); }
	public EnderDragonFight(ServerWorld world, long gatewaysSeed, EnderDragonFight.Data data, BlockPos origin) { throw new UnsupportedOperationException(); }
	public void setSkipChunksLoadedCheck() { throw new UnsupportedOperationException(); }
	public EnderDragonFight.Data toData() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void convertFromLegacy() { throw new UnsupportedOperationException(); }
	private void checkDragonSeen() { throw new UnsupportedOperationException(); }
	protected void setSpawnState(EnderDragonSpawnState spawnState) { throw new UnsupportedOperationException(); }
	private boolean worldContainsEndPortal() { throw new UnsupportedOperationException(); }
	private BlockPattern.Result findEndPortal() { throw new UnsupportedOperationException(); }
	private boolean areChunksLoaded() { throw new UnsupportedOperationException(); }
	private void updatePlayers() { throw new UnsupportedOperationException(); }
	private void countAliveCrystals() { throw new UnsupportedOperationException(); }
	public void dragonKilled(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void clearGatewaysList() { throw new UnsupportedOperationException(); }
	private void generateNewEndGateway() { throw new UnsupportedOperationException(); }
	private void generateEndGateway(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void generateEndPortal(boolean previouslyKilled) { throw new UnsupportedOperationException(); }
	private EnderDragonEntity createDragon() { throw new UnsupportedOperationException(); }
	public void updateFight(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public int getAliveEndCrystals() { throw new UnsupportedOperationException(); }
	public void crystalDestroyed(EndCrystalEntity enderCrystal, DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean hasPreviouslyKilled() { throw new UnsupportedOperationException(); }
	public void respawnDragon() { throw new UnsupportedOperationException(); }
	private void respawnDragon(List<EndCrystalEntity> crystals) { throw new UnsupportedOperationException(); }
	public void resetEndCrystals() { throw new UnsupportedOperationException(); }
	public UUID getDragonUuid() { throw new UnsupportedOperationException(); }
	public record Data(boolean needsStateScanning, boolean dragonKilled, boolean previouslyKilled, boolean isRespawning, Optional<UUID> dragonUUID, Optional<BlockPos> exitPortalLocation, Optional<List<Integer>> gateways) {
		public static Codec<EnderDragonFight.Data> CODEC;
		public static EnderDragonFight.Data DEFAULT;
	}
	public EnderDragonFight() {}
}
