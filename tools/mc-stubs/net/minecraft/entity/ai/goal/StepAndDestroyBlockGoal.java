package net.minecraft.entity.ai.goal;

import net.minecraft.block.Block;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;

public class StepAndDestroyBlockGoal extends MoveToTargetPosGoal {
	private static int MAX_COOLDOWN;
	private static int DESTROY_TICKS;
	private static int STEP_INTERVAL;
	private static int TICK_INTERVAL;
	private static int POOF_COUNT;
	private static double PARTICLE_SPREAD;
	private static double PARTICLE_SPEED;
	private static double JUMP_UP_VELOCITY;
	private static double JUMP_DOWN_VELOCITY;
	private static double EGG_PARTICLE_SPREAD;
	private Block targetBlock;
	private MobEntity stepAndDestroyMob;
	private int counter;
	public StepAndDestroyBlockGoal(Block targetBlock, PathAwareEntity mob, double speed, int maxYDifference) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void tickStepping(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onDestroyBlock(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private BlockPos tweakToProperPos(BlockPos pos, BlockView world) { throw new UnsupportedOperationException(); }
	protected boolean isTargetPos(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public StepAndDestroyBlockGoal() {}
}
