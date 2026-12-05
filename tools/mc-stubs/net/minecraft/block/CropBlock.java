package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.rule.GameRules;

public class CropBlock extends PlantBlock implements Fertilizable {
	public static MapCodec<CropBlock> CODEC;
	public static int MAX_AGE;
	public static IntProperty AGE;
	private static VoxelShape[] SHAPES_BY_AGE;
	public MapCodec<? extends CropBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CropBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected IntProperty getAgeProperty() { throw new UnsupportedOperationException(); }
	public int getMaxAge() { throw new UnsupportedOperationException(); }
	public int getAge(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState withAge(int age) { throw new UnsupportedOperationException(); }
	public final boolean isMature(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public void applyGrowth(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected int getGrowthAmount(World world) { throw new UnsupportedOperationException(); }
	protected static float getAvailableMoisture(Block block, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected static boolean hasEnoughLightAt(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean firstCollision) { throw new UnsupportedOperationException(); }
	protected ItemConvertible getSeedsItem() { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public CropBlock() {}
}
