package net.minecraft.fluid;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.state.StateManager;
import net.minecraft.util.collection.IdList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public abstract class Fluid {
	public static IdList<FluidState> STATE_IDS;
	protected StateManager<Fluid, FluidState> stateManager;
	private FluidState defaultState;
	private RegistryEntry.Reference<Fluid> registryEntry;
	public Fluid() { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) { throw new UnsupportedOperationException(); }
	public StateManager<Fluid, FluidState> getStateManager() { throw new UnsupportedOperationException(); }
	protected final void setDefaultState(FluidState state) { throw new UnsupportedOperationException(); }
	public final FluidState getDefaultState() { throw new UnsupportedOperationException(); }
	public abstract Item getBucketItem();
	protected void randomDisplayTick(World world, BlockPos pos, FluidState state, Random random) { throw new UnsupportedOperationException(); }
	protected void onScheduledTick(ServerWorld world, BlockPos pos, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	protected void onRandomTick(ServerWorld world, BlockPos pos, FluidState state, Random random) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) { throw new UnsupportedOperationException(); }
	protected ParticleEffect getParticle() { throw new UnsupportedOperationException(); }
	protected abstract boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction);
	protected abstract Vec3d getVelocity(BlockView world, BlockPos pos, FluidState state);
	public abstract int getTickRate(WorldView world);
	protected boolean hasRandomTicks() { throw new UnsupportedOperationException(); }
	protected boolean isEmpty() { throw new UnsupportedOperationException(); }
	protected abstract float getBlastResistance();
	public abstract float getHeight(FluidState state, BlockView world, BlockPos pos);
	public abstract float getHeight(FluidState state);
	protected abstract BlockState toBlockState(FluidState state);
	public abstract boolean isStill(FluidState state);
	public abstract int getLevel(FluidState state);
	public boolean matchesType(Fluid fluid) { throw new UnsupportedOperationException(); }
	public boolean isIn(TagKey<Fluid> tag) { throw new UnsupportedOperationException(); }
	public abstract VoxelShape getShape(FluidState state, BlockView world, BlockPos pos);
	public Box getCollisionBox(FluidState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Optional<SoundEvent> getBucketFillSound() { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<Fluid> getRegistryEntry() { throw new UnsupportedOperationException(); }
}
