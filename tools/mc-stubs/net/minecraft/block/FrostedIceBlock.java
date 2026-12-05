package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;

public class FrostedIceBlock extends IceBlock {
	public static MapCodec<FrostedIceBlock> CODEC;
	public static int MAX_AGE;
	public static IntProperty AGE;
	private static int NEIGHBORS_CHECKED_ON_SCHEDULED_TICK;
	private static int NEIGHBORS_CHECKED_ON_NEIGHBOR_UPDATE;
	public MapCodec<FrostedIceBlock> getCodec() { throw new UnsupportedOperationException(); }
	public FrostedIceBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private boolean increaseAge(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private boolean canMelt(BlockView world, BlockPos pos, int maxNeighbors) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	public FrostedIceBlock() {}
}
