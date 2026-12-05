package net.minecraft.block;

import com.google.common.collect.Lists;
import net.minecraft.block.enums.RailShape;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class RailPlacementHelper {
	private World world;
	private BlockPos pos;
	private AbstractRailBlock block;
	private BlockState state;
	private boolean forbidCurves;
	private List<BlockPos> neighbors;
	public RailPlacementHelper(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public List<BlockPos> getNeighbors() { throw new UnsupportedOperationException(); }
	private void computeNeighbors(RailShape shape) { throw new UnsupportedOperationException(); }
	private void updateNeighborPositions() { throw new UnsupportedOperationException(); }
	private boolean isVerticallyNearRail(BlockPos pos) { throw new UnsupportedOperationException(); }
	private RailPlacementHelper getNeighboringRail(BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isNeighbor(RailPlacementHelper other) { throw new UnsupportedOperationException(); }
	private boolean isNeighbor(BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getNeighborCount() { throw new UnsupportedOperationException(); }
	private boolean canConnect(RailPlacementHelper placementHelper) { throw new UnsupportedOperationException(); }
	private void computeRailShape(RailPlacementHelper placementHelper) { throw new UnsupportedOperationException(); }
	private boolean canConnect(BlockPos pos) { throw new UnsupportedOperationException(); }
	public RailPlacementHelper updateBlockState(boolean powered, boolean forceUpdate, RailShape railShape) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	public RailPlacementHelper() {}
}
