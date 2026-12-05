package net.minecraft.block;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.block.OrientationHelper;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public class RedstoneTorchBlock extends AbstractTorchBlock {
	public static MapCodec<RedstoneTorchBlock> CODEC;
	public static BooleanProperty LIT;
	private static Map<BlockView, List<RedstoneTorchBlock.BurnoutEntry>> BURNOUT_MAP;
	public static int BURNOUT_WINDOW_TICKS;
	public static int MAX_BURNOUT_COUNT;
	public static int BURNOUT_RELIGHT_DELAY;
	private static int SCHEDULED_TICK_DELAY;
	public MapCodec<? extends RedstoneTorchBlock> getCodec() { throw new UnsupportedOperationException(); }
	public RedstoneTorchBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	private void update(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected boolean shouldUnpower(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	private static boolean isBurnedOut(World world, BlockPos pos, boolean addNew) { throw new UnsupportedOperationException(); }
	protected WireOrientation getEmissionOrientation(World world, BlockState state) { throw new UnsupportedOperationException(); }
	public static class BurnoutEntry {
		public BlockPos pos;
		public long time;
		public BurnoutEntry(BlockPos pos, long time) { throw new UnsupportedOperationException(); }
		public BurnoutEntry() {}
	}
	public RedstoneTorchBlock() {}
}
