package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.cauldron.CauldronBehavior;
import net.minecraft.entity.CollisionEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.event.GameEvent;

public class LeveledCauldronBlock extends AbstractCauldronBlock {
	public static MapCodec<LeveledCauldronBlock> CODEC;
	public static int MIN_LEVEL;
	public static int MAX_LEVEL;
	public static IntProperty LEVEL;
	private static int BASE_FLUID_HEIGHT;
	private static double FLUID_HEIGHT_PER_LEVEL;
	private static VoxelShape[] INSIDE_COLLISION_SHAPE_BY_LEVEL;
	private Biome.Precipitation precipitation;
	public MapCodec<LeveledCauldronBlock> getCodec() { throw new UnsupportedOperationException(); }
	public LeveledCauldronBlock(Biome.Precipitation precipitation, CauldronBehavior.CauldronBehaviorMap behaviorMap, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean isFull(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canBeFilledByDripstone(Fluid fluid) { throw new UnsupportedOperationException(); }
	protected double getFluidHeight(BlockState state) { throw new UnsupportedOperationException(); }
	private static double getFluidHeight(int level) { throw new UnsupportedOperationException(); }
	protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	private void onFireCollision(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void decrementFluidLevel(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void precipitationTick(BlockState state, World world, BlockPos pos, Biome.Precipitation precipitation) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected void fillFromDripstone(BlockState state, World world, BlockPos pos, Fluid fluid) { throw new UnsupportedOperationException(); }
	public LeveledCauldronBlock() {}
}
