package net.minecraft.block.enums;

import net.minecraft.block.ShapeContext;
import net.minecraft.block.spawner.TrialSpawnerConfig;
import net.minecraft.block.spawner.TrialSpawnerData;
import net.minecraft.block.spawner.TrialSpawnerLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.OminousItemSpawnerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Stream;

public enum TrialSpawnerState implements StringIdentifiable {
	INACTIVE, WAITING_FOR_PLAYERS, ACTIVE, WAITING_FOR_REWARD_EJECTION, EJECTING_REWARD, COOLDOWN;
	TrialSpawnerState() {}
	private static float START_EJECTING_REWARDS_COOLDOWN;
	private static int BETWEEN_EJECTING_REWARDS_COOLDOWN;
	private String id;
	private int luminance;
	private double displayRotationSpeed;
	private TrialSpawnerState.ParticleEmitter particleEmitter;
	private boolean playsSound;
	TrialSpawnerState(String id, int luminance, TrialSpawnerState.ParticleEmitter particleEmitter, double displayRotationSpeed, boolean playsSound) { throw new UnsupportedOperationException(); }
	public TrialSpawnerState tick(BlockPos pos, TrialSpawnerLogic logic, ServerWorld world) { throw new UnsupportedOperationException(); }
	private void spawnOminousItemSpawner(ServerWorld world, BlockPos pos, TrialSpawnerLogic logic) { throw new UnsupportedOperationException(); }
	private static Optional<Vec3d> getPosToSpawnItemSpawner(ServerWorld world, BlockPos pos, TrialSpawnerLogic logic, TrialSpawnerData data) { throw new UnsupportedOperationException(); }
	private static Optional<Vec3d> getPosAbove(Entity entity, ServerWorld world) { throw new UnsupportedOperationException(); }
	private static Entity getRandomEntity(List<PlayerEntity> players, Set<UUID> entityUuids, TrialSpawnerLogic logic, BlockPos pos, ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean shouldCooldownEnd(ServerWorld world, TrialSpawnerData data) { throw new UnsupportedOperationException(); }
	public int getLuminance() { throw new UnsupportedOperationException(); }
	public double getDisplayRotationSpeed() { throw new UnsupportedOperationException(); }
	public boolean doesDisplayRotate() { throw new UnsupportedOperationException(); }
	public boolean playsSound() { throw new UnsupportedOperationException(); }
	public void emitParticles(World world, BlockPos pos, boolean ominous) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	static class DisplayRotationSpeed {
		static double NONE;
		static double SLOW;
		static double FAST;
		public DisplayRotationSpeed() { throw new UnsupportedOperationException(); }
	}
	static class Luminance {
		static int NONE;
		static int LOW;
		static int HIGH;
		public Luminance() { throw new UnsupportedOperationException(); }
	}
	interface ParticleEmitter {
		public static final ParticleEmitter NONE = null;
		public static final ParticleEmitter WAITING = null;
		public static final ParticleEmitter ACTIVE = null;
		public static final ParticleEmitter COOLDOWN = null;
		private static void emitParticle(SimpleParticleType type, Vec3d pos, World world) { throw new UnsupportedOperationException(); }
		void emit(World world, Random random, BlockPos pos, boolean ominous);
	}
}
