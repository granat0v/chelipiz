package net.minecraft.world.dimension;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.NetherPortalBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.BlockLocating;
import net.minecraft.world.Heightmap;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.poi.PointOfInterest;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestTypes;
import java.util.Comparator;
import java.util.Optional;

public class PortalForcer {
	public static int PORTAL_WIDTH;
	private static int NETHER_SEARCH_RADIUS;
	private static int OVERWORLD_SEARCH_RADIUS;
	private static int PORTAL_HEIGHT;
	private static int FRAME_SIDE_START;
	private static int FRAME_SIDE_END;
	private static int FRAME_DEPTH_START;
	private static int FRAME_DEPTH_END;
	private static int FRAME_BOTTOM_OFFSET;
	private static int FRAME_TOP_OFFSET;
	private static int FRAME_CLEARANCE;
	private static int FORCED_PORTAL_MIN_Y;
	private ServerWorld world;
	public PortalForcer(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Optional<BlockPos> getPortalPos(BlockPos pos, boolean destIsNether, WorldBorder worldBorder) { throw new UnsupportedOperationException(); }
	public Optional<BlockLocating.Rectangle> createPortal(BlockPos pos, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	private BlockPos buildForcedPortalBase(BlockPos pos, Direction portalDir, int maxY, BlockPos.Mutable temp) { throw new UnsupportedOperationException(); }
	private void buildObsidianFrame(BlockPos portalBase, Direction portalDir, BlockPos.Mutable temp) { throw new UnsupportedOperationException(); }
	private boolean isBlockStateValid(BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	private boolean isValidPortalPos(BlockPos pos, BlockPos.Mutable temp, Direction portalDirection, int orthogonalOffset) { throw new UnsupportedOperationException(); }
	public PortalForcer() {}
}
