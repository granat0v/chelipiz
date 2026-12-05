package net.minecraft.world;

import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.block.enums.WireConnection;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import org.jspecify.annotations.Nullable;
import java.util.ArrayDeque;
import java.util.Deque;

public class ExperimentalRedstoneController extends RedstoneController {
	private static int POWER_MASK;
	private static int ORIENTATION_SHIFT;
	private static int ABSENT;
	private static int FLAG_NO_NEIGHBOR_DROPS;
	private static int FLAG_BLOCK_UPDATE;
	private Deque<BlockPos> powerIncreaseQueue;
	private Deque<BlockPos> powerDecreaseQueue;
	private Object2IntMap<BlockPos> wireOrientationsAndPowers;
	public ExperimentalRedstoneController(RedstoneWireBlock redstoneWireBlock) { throw new UnsupportedOperationException(); }
	public void update(World world, BlockPos pos, BlockState state, WireOrientation orientation, boolean blockAdded) { throw new UnsupportedOperationException(); }
	private void applyNeighborUpdates(World world) { throw new UnsupportedOperationException(); }
	private static boolean canProvidePowerTo(BlockState wireState, Direction direction) { throw new UnsupportedOperationException(); }
	private static WireOrientation tweakOrientation(World world, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	private void propagatePowerUpdates(World world, BlockPos pos, WireOrientation orientation) { throw new UnsupportedOperationException(); }
	private static int packOrientationAndPower(WireOrientation orientation, int power) { throw new UnsupportedOperationException(); }
	private static WireOrientation unpackOrientation(int packed) { throw new UnsupportedOperationException(); }
	private static int unpackPower(int packed) { throw new UnsupportedOperationException(); }
	private void updatePowerAt(BlockPos pos, int power, WireOrientation defaultOrientation) { throw new UnsupportedOperationException(); }
	private void spreadPowerUpdateToNeighbors(World world, BlockPos pos, int power, WireOrientation orientation, boolean canIncreasePower) { throw new UnsupportedOperationException(); }
	private void spreadPowerUpdateTo(World world, BlockPos neighborPos, int power, WireOrientation orientation, boolean canIncreasePower) { throw new UnsupportedOperationException(); }
	protected int getWirePowerAt(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public ExperimentalRedstoneController() {}
}
