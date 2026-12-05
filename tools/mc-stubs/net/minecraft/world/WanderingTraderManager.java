package net.minecraft.world;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnLocation;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.passive.TraderLlamaEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.level.ServerWorldProperties;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestTypes;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.spawner.SpecialSpawner;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class WanderingTraderManager implements SpecialSpawner {
	private static int SPAWN_TIMER_INTERVAL;
	public static int DEFAULT_SPAWN_DELAY;
	private static int MIN_SPAWN_CHANCE;
	private static int MAX_SPAWN_CHANCE;
	private static int SPAWN_SEARCH_RADIUS;
	private static int LLAMA_SPAWN_RADIUS;
	private static int LLAMA_COUNT;
	private static int MAX_SPAWN_ATTEMPTS;
	private static int SPAWN_RANDOM_SKIP_CHANCE;
	private static int DESPAWN_DELAY_TICKS;
	private static int WANDER_TARGET_RANGE;
	private Random random;
	private ServerWorldProperties properties;
	private int spawnTimer;
	private int spawnDelay;
	private int spawnChance;
	public WanderingTraderManager(ServerWorldProperties properties) { throw new UnsupportedOperationException(); }
	public void spawn(ServerWorld world, boolean spawnMonsters) { throw new UnsupportedOperationException(); }
	private boolean trySpawn(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void spawnLlama(ServerWorld world, WanderingTraderEntity wanderingTrader, int range) { throw new UnsupportedOperationException(); }
	private BlockPos getNearbySpawnPos(WorldView world, BlockPos center, int range) { throw new UnsupportedOperationException(); }
	private boolean doesNotSuffocateAt(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public WanderingTraderManager() {}
}
