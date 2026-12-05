package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class CaveVinesHeadBlock extends AbstractPlantStemBlock implements CaveVines {
	public static MapCodec<CaveVinesHeadBlock> CODEC;
	private static float GROW_CHANCE;
	public MapCodec<CaveVinesHeadBlock> getCodec() { throw new UnsupportedOperationException(); }
	public CaveVinesHeadBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected int getGrowthLength(Random random) { throw new UnsupportedOperationException(); }
	protected boolean chooseStemState(BlockState state) { throw new UnsupportedOperationException(); }
	protected Block getPlant() { throw new UnsupportedOperationException(); }
	protected BlockState copyState(BlockState from, BlockState to) { throw new UnsupportedOperationException(); }
	protected BlockState age(BlockState state, Random random) { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public CaveVinesHeadBlock() {}
}
