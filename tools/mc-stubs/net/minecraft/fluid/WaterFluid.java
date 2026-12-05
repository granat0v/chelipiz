package net.minecraft.fluid;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.entity.BlockEntity;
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
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public abstract class WaterFluid extends FlowableFluid {
	private static int FLOWING_SOUND_CHANCE;
	private static int UNDERWATER_PARTICLE_CHANCE;
	private static int STILL_LEVEL;
	private static int LEVEL_DECREASE;
	private static int TICK_RATE;
	private static int MAX_FLOW_DISTANCE;
	public Fluid getFlowing() { throw new UnsupportedOperationException(); }
	public Fluid getStill() { throw new UnsupportedOperationException(); }
	public Item getBucketItem() { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(World world, BlockPos pos, FluidState state, Random random) { throw new UnsupportedOperationException(); }
	public ParticleEffect getParticle() { throw new UnsupportedOperationException(); }
	protected boolean isInfinite(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void beforeBreakingBlock(WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) { throw new UnsupportedOperationException(); }
	public int getMaxFlowDistance(WorldView world) { throw new UnsupportedOperationException(); }
	public BlockState toBlockState(FluidState state) { throw new UnsupportedOperationException(); }
	public boolean matchesType(Fluid fluid) { throw new UnsupportedOperationException(); }
	public int getLevelDecreasePerBlock(WorldView world) { throw new UnsupportedOperationException(); }
	public int getTickRate(WorldView world) { throw new UnsupportedOperationException(); }
	public boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction) { throw new UnsupportedOperationException(); }
	protected float getBlastResistance() { throw new UnsupportedOperationException(); }
	public Optional<SoundEvent> getBucketFillSound() { throw new UnsupportedOperationException(); }
	public static class Flowing extends WaterFluid {
		protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) { throw new UnsupportedOperationException(); }
		public int getLevel(FluidState state) { throw new UnsupportedOperationException(); }
		public boolean isStill(FluidState state) { throw new UnsupportedOperationException(); }
	}
	public static class Still extends WaterFluid {
		public int getLevel(FluidState state) { throw new UnsupportedOperationException(); }
		public boolean isStill(FluidState state) { throw new UnsupportedOperationException(); }
	}
}
