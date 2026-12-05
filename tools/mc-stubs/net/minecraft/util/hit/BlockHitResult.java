package net.minecraft.util.hit;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class BlockHitResult extends HitResult {
	private Direction side;
	private BlockPos blockPos;
	private boolean missed;
	private boolean insideBlock;
	private boolean againstWorldBorder;
	public static BlockHitResult createMissed(Vec3d pos, Direction side, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public BlockHitResult(Vec3d pos, Direction side, BlockPos blockPos, boolean insideBlock) { throw new UnsupportedOperationException(); }
	public BlockHitResult(Vec3d pos, Direction side, BlockPos blockPos, boolean insideBlock, boolean againstWorldBorder) { throw new UnsupportedOperationException(); }
	public BlockHitResult(boolean missed, Vec3d pos, Direction side, BlockPos blockPos, boolean insideBlock, boolean againstWorldBorder) { throw new UnsupportedOperationException(); }
	public BlockHitResult withSide(Direction side) { throw new UnsupportedOperationException(); }
	public BlockHitResult withBlockPos(BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public BlockHitResult againstWorldBorder() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public Direction getSide() { throw new UnsupportedOperationException(); }
	public Type getType() { throw new UnsupportedOperationException(); }
	public boolean isInsideBlock() { throw new UnsupportedOperationException(); }
	public boolean isAgainstWorldBorder() { throw new UnsupportedOperationException(); }
	public BlockHitResult() {}
}
