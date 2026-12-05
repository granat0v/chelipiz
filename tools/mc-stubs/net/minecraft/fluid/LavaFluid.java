package net.minecraft.fluid;

import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.entity.CollisionEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public abstract class LavaFluid extends FlowableFluid {
	public static float MIN_HEIGHT_TO_REPLACE;
	private static int EXTINGUISH_WORLD_EVENT;
	private static int LAVA_PARTICLE_CHANCE;
	private static int LAVA_AMBIENT_SOUND_CHANCE;
	private static int FIRE_SPREAD_ATTEMPTS;
	public Fluid getFlowing() { throw new UnsupportedOperationException(); }
	public Fluid getStill() { throw new UnsupportedOperationException(); }
	public Item getBucketItem() { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(World world, BlockPos pos, FluidState state, Random random) { throw new UnsupportedOperationException(); }
	public void onRandomTick(ServerWorld world, BlockPos pos, FluidState state, Random random) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) { throw new UnsupportedOperationException(); }
	private boolean canLightFire(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean hasBurnableBlock(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ParticleEffect getParticle() { throw new UnsupportedOperationException(); }
	protected void beforeBreakingBlock(WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public int getMaxFlowDistance(WorldView world) { throw new UnsupportedOperationException(); }
	public BlockState toBlockState(FluidState state) { throw new UnsupportedOperationException(); }
	public boolean matchesType(Fluid fluid) { throw new UnsupportedOperationException(); }
	public int getLevelDecreasePerBlock(WorldView world) { throw new UnsupportedOperationException(); }
	public boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction) { throw new UnsupportedOperationException(); }
	public int getTickRate(WorldView world) { throw new UnsupportedOperationException(); }
	public int getNextTickDelay(World world, BlockPos pos, FluidState oldState, FluidState newState) { throw new UnsupportedOperationException(); }
	private void playExtinguishEvent(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean isInfinite(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void flow(WorldAccess world, BlockPos pos, BlockState state, Direction direction, FluidState fluidState) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks() { throw new UnsupportedOperationException(); }
	protected float getBlastResistance() { throw new UnsupportedOperationException(); }
	public Optional<SoundEvent> getBucketFillSound() { throw new UnsupportedOperationException(); }
	private static boolean shouldLavaFlowFaster(WorldView world) { throw new UnsupportedOperationException(); }
	public static class Flowing extends LavaFluid {
		protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) { throw new UnsupportedOperationException(); }
		public int getLevel(FluidState state) { throw new UnsupportedOperationException(); }
		public boolean isStill(FluidState state) { throw new UnsupportedOperationException(); }
	}
	public static class Still extends LavaFluid {
		public int getLevel(FluidState state) { throw new UnsupportedOperationException(); }
		public boolean isStill(FluidState state) { throw new UnsupportedOperationException(); }
	}
}
