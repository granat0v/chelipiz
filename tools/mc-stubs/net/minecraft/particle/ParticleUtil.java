package net.minecraft.particle;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import java.util.function.Supplier;

public class ParticleUtil {
	private static double HALF_BLOCK;
	private static float SMASH_VELOCITY_SPREAD;
	private static float SMASH_RING_VELOCITY_SPREAD;
	private static double SMASH_RING_RADIUS;
	private static double SMASH_CENTER_Y_OFFSET;
	public static void spawnParticle(World world, BlockPos pos, ParticleEffect effect, IntProvider count) { throw new UnsupportedOperationException(); }
	public static void spawnParticles(World world, BlockPos pos, ParticleEffect effect, IntProvider count, Direction direction, Supplier<Vec3d> velocity, double offsetMultiplier) { throw new UnsupportedOperationException(); }
	private static Vec3d getRandomVelocity(Random random) { throw new UnsupportedOperationException(); }
	public static void spawnParticle(Direction.Axis axis, World world, BlockPos pos, double variance, ParticleEffect effect, UniformIntProvider range) { throw new UnsupportedOperationException(); }
	public static void spawnParticle(World world, BlockPos pos, Direction direction, ParticleEffect effect, Vec3d velocity, double offsetMultiplier) { throw new UnsupportedOperationException(); }
	public static void spawnParticle(World world, BlockPos pos, Random random, ParticleEffect effect) { throw new UnsupportedOperationException(); }
	public static void spawnParticlesAround(WorldAccess world, BlockPos pos, int count, ParticleEffect effect) { throw new UnsupportedOperationException(); }
	public static void spawnParticlesAround(WorldAccess world, BlockPos pos, int count, double horizontalOffset, double verticalOffset, boolean force, ParticleEffect effect) { throw new UnsupportedOperationException(); }
	public static void spawnSmashAttackParticles(WorldAccess world, BlockPos pos, int count) { throw new UnsupportedOperationException(); }
}
