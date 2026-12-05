package net.minecraft.structure;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.Heightmap;
import net.minecraft.world.WorldAccess;

public abstract class ShiftableStructurePiece extends StructurePiece {
	private static int UNSET_HEIGHT;
	protected int width;
	protected int height;
	protected int depth;
	protected int hPos;
	public ShiftableStructurePiece(StructurePieceType type, int x, int y, int z, int width, int height, int depth, Direction orientation) { throw new UnsupportedOperationException(); }
	public ShiftableStructurePiece(StructurePieceType type, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected boolean adjustToAverageHeight(WorldAccess world, BlockBox boundingBox, int deltaY) { throw new UnsupportedOperationException(); }
	protected boolean adjustToMinHeight(WorldAccess world, int yOffset) { throw new UnsupportedOperationException(); }
	public ShiftableStructurePiece() {}
}
