package net.minecraft.util;

public class CuboidBlockIterator {
	public static int EDGE_COORD_NONE;
	public static int EDGE_COORD_ONE;
	public static int EDGE_COORD_TWO;
	public static int EDGE_COORD_THREE;
	private int startX;
	private int startY;
	private int startZ;
	private int sizeX;
	private int sizeY;
	private int sizeZ;
	private int totalSize;
	private int blocksIterated;
	private int x;
	private int y;
	private int z;
	public CuboidBlockIterator(int startX, int startY, int startZ, int endX, int endY, int endZ) { throw new UnsupportedOperationException(); }
	public boolean step() { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getZ() { throw new UnsupportedOperationException(); }
	public int getEdgeCoordinatesCount() { throw new UnsupportedOperationException(); }
	public CuboidBlockIterator() {}
}
