package net.minecraft.block.spawner;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.TrialSpawnerBlock;
import net.minecraft.block.dispenser.ItemDispenserBehavior;
import net.minecraft.block.enums.TrialSpawnerState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.slf4j.Logger;
import java.util.Optional;
import java.util.UUID;

public final class TrialSpawnerLogic {
	private static Logger LOGGER;
	public static int OMINOUS_ACTIVATION_DELAY_TICKS;
	private static int DEFAULT_COOLDOWN_LENGTH;
	private static int DEFAULT_ENTITY_DETECTION_RANGE;
	private static int MAX_ENTITY_DISTANCE;
	private static int MAX_ENTITY_DISTANCE_SQUARED;
	private static float SOUND_RATE_PER_TICK;
	private TrialSpawnerData data;
	private TrialSpawnerLogic.FullConfig fullConfig;
	private TrialSpawnerLogic.TrialSpawner trialSpawner;
	private EntityDetector entityDetector;
	private EntityDetector.Selector entitySelector;
	private boolean forceActivate;
	private boolean ominous;
	public TrialSpawnerLogic(TrialSpawnerLogic.FullConfig fullConfig, TrialSpawnerLogic.TrialSpawner trialSpawner, EntityDetector entityDetector, EntityDetector.Selector entitySelector) { throw new UnsupportedOperationException(); }
	public TrialSpawnerConfig getConfig() { throw new UnsupportedOperationException(); }
	public TrialSpawnerConfig getNormalConfig() { throw new UnsupportedOperationException(); }
	public TrialSpawnerConfig getOminousConfig() { throw new UnsupportedOperationException(); }
	public void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void setOminous(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void setNotOminous(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isOminous() { throw new UnsupportedOperationException(); }
	public int getCooldownLength() { throw new UnsupportedOperationException(); }
	public int getDetectionRadius() { throw new UnsupportedOperationException(); }
	public TrialSpawnerState getSpawnerState() { throw new UnsupportedOperationException(); }
	public TrialSpawnerData getData() { throw new UnsupportedOperationException(); }
	public void setSpawnerState(World world, TrialSpawnerState spawnerState) { throw new UnsupportedOperationException(); }
	public void updateListeners() { throw new UnsupportedOperationException(); }
	public EntityDetector getEntityDetector() { throw new UnsupportedOperationException(); }
	public EntityDetector.Selector getEntitySelector() { throw new UnsupportedOperationException(); }
	public boolean canActivate(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Optional<UUID> trySpawnMob(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void ejectLootTable(ServerWorld world, BlockPos pos, RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	public void tickClient(World world, BlockPos pos, boolean ominous) { throw new UnsupportedOperationException(); }
	public void tickServer(ServerWorld world, BlockPos pos, boolean ominous) { throw new UnsupportedOperationException(); }
	private static boolean shouldRemoveMobFromData(ServerWorld world, BlockPos pos, UUID uuid) { throw new UnsupportedOperationException(); }
	private static boolean hasLineOfSight(World world, Vec3d spawnerPos, Vec3d spawnPos) { throw new UnsupportedOperationException(); }
	public static void addMobSpawnParticles(World world, BlockPos pos, Random random, SimpleParticleType particle) { throw new UnsupportedOperationException(); }
	public static void addTrialOmenParticles(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static void addDetectionParticles(World world, BlockPos pos, Random random, int playerCount, ParticleEffect particle) { throw new UnsupportedOperationException(); }
	public static void addEjectItemParticles(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public void setEntityType(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
	public void setEntityDetector(EntityDetector detector) { throw new UnsupportedOperationException(); }
	public void forceActivate() { throw new UnsupportedOperationException(); }
	public record FullConfig(RegistryEntry<TrialSpawnerConfig> normal, RegistryEntry<TrialSpawnerConfig> ominous, int targetCooldownLength, int requiredPlayerRange) {
		public static MapCodec<TrialSpawnerLogic.FullConfig> CODEC;
		public static TrialSpawnerLogic.FullConfig DEFAULT;
		public TrialSpawnerLogic.FullConfig withEntityType(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	}
	public interface TrialSpawner {
		void setSpawnerState(World world, TrialSpawnerState spawnerState);
		TrialSpawnerState getSpawnerState();
		void updateListeners();
	}
	public enum Type {
		NORMAL, OMINOUS;
		Type() {}
		public SimpleParticleType particle;
		Type(SimpleParticleType particle) { throw new UnsupportedOperationException(); }
		public static TrialSpawnerLogic.Type fromIndex(int index) { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
	}
	public TrialSpawnerLogic() {}
}
