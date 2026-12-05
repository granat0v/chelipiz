package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class ConcretePowderBlock extends FallingBlock {
	public static MapCodec<ConcretePowderBlock> CODEC;
	private Block hardenedState;
	public MapCodec<ConcretePowderBlock> getCodec() { throw new UnsupportedOperationException(); }
	public ConcretePowderBlock(Block hardened, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onLanding(World world, BlockPos pos, BlockState fallingBlockState, BlockState currentStateInPos, FallingBlockEntity fallingBlockEntity) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	private static boolean shouldHarden(BlockView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean hardensOnAnySide(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean hardensIn(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public int getColor(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ConcretePowderBlock() {}
}
