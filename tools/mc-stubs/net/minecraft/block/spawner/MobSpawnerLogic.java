package net.minecraft.block.spawner;

import com.mojang.logging.LogUtils;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Optional;

public abstract class MobSpawnerLogic {
	private static Logger LOGGER;
	public static String SPAWN_DATA_KEY;
	private static int MIN_SPAWN_COUNT;
	private static int DEFAULT_SPAWN_DELAY;
	private static int DEFAULT_MIN_SPAWN_DELAY;
	private static int DEFAULT_MAX_SPAWN_DELAY;
	private static int DEFAULT_SPAWN_COUNT;
	private static int DEFAULT_MAX_NEARBY_ENTITIES;
	private static int DEFAULT_REQUIRED_PLAYER_RANGE;
	private static int DEFAULT_SPAWN_RANGE;
	private int spawnDelay;
	private Pool<MobSpawnerEntry> spawnPotentials;
	private MobSpawnerEntry spawnEntry;
	private double rotation;
	private double lastRotation;
	private int minSpawnDelay;
	private int maxSpawnDelay;
	private int spawnCount;
	private Entity renderedEntity;
	private int maxNearbyEntities;
	private int requiredPlayerRange;
	private int spawnRange;
	public void setEntityId(EntityType<?> type, World world, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isPlayerInRange(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void clientTick(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void updateSpawns(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void readData(World world, BlockPos pos, ReadView view) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public Entity getRenderedEntity(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean handleStatus(World world, int status) { throw new UnsupportedOperationException(); }
	protected void setSpawnEntry(World world, BlockPos pos, MobSpawnerEntry spawnEntry) { throw new UnsupportedOperationException(); }
	private MobSpawnerEntry getSpawnEntry(World world, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public abstract void sendStatus(World world, BlockPos pos, int status);
	public double getRotation() { throw new UnsupportedOperationException(); }
	public double getLastRotation() { throw new UnsupportedOperationException(); }
}
