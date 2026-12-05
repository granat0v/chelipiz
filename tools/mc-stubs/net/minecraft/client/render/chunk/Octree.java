package net.minecraft.client.render.chunk;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.*;
import org.jspecify.annotations.Nullable;

public class Octree {
	private Octree.Branch root;
	public BlockPos centerPos;
	public Octree(ChunkSectionPos sectionPos, int viewDistance, int sizeY, int bottomY) { throw new UnsupportedOperationException(); }
	public boolean add(ChunkBuilder.BuiltChunk chunk) { throw new UnsupportedOperationException(); }
	public void visit(Octree.Visitor visitor, Frustum frustum, int margin) { throw new UnsupportedOperationException(); }
	boolean isCenterWithin(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int margin) { throw new UnsupportedOperationException(); }
	enum AxisOrder {
		XYZ, XZY, YXZ, YZX, ZXY, ZYX;
		AxisOrder() {}
		public int x;
		public int y;
		public int z;
		AxisOrder(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public static Octree.AxisOrder fromPos(int x, int y, int z) { throw new UnsupportedOperationException(); }
	}
	class Branch implements Octree.Node {
		private Octree.Node[] children;
		private BlockBox box;
		private int centerX;
		private int centerY;
		private int centerZ;
		private Octree.AxisOrder axisOrder;
		private boolean easternSide;
		private boolean topSide;
		private boolean southernSide;
		public Branch(BlockBox box) { throw new UnsupportedOperationException(); }
		public boolean add(ChunkBuilder.BuiltChunk chunk) { throw new UnsupportedOperationException(); }
		private static int getIndex(Octree.AxisOrder axisOrder, boolean sameRelativeSideX, boolean sameRelativeSideY, boolean sameRelativeSideZ) { throw new UnsupportedOperationException(); }
		private boolean areChildrenLeaves() { throw new UnsupportedOperationException(); }
		private BlockBox getChildBox(boolean western, boolean bottom, boolean northern) { throw new UnsupportedOperationException(); }
		public void visit(Octree.Visitor visitor, boolean skipVisibilityCheck, Frustum frustum, int depth, int margin, boolean nearCenter) { throw new UnsupportedOperationException(); }
		public ChunkBuilder.BuiltChunk getBuiltChunk() { throw new UnsupportedOperationException(); }
		public Box getBoundingBox() { throw new UnsupportedOperationException(); }
		public Branch() {}
	}
	final class Leaf implements Octree.Node {
		private ChunkBuilder.BuiltChunk chunk;
		public Leaf(ChunkBuilder.BuiltChunk chunk) { throw new UnsupportedOperationException(); }
		public void visit(Octree.Visitor visitor, boolean skipVisibilityCheck, Frustum frustum, int depth, int margin, boolean nearCenter) { throw new UnsupportedOperationException(); }
		public ChunkBuilder.BuiltChunk getBuiltChunk() { throw new UnsupportedOperationException(); }
		public Box getBoundingBox() { throw new UnsupportedOperationException(); }
		public Leaf() {}
	}
	public interface Node {
		void visit(Octree.Visitor visitor, boolean skipVisibilityCheck, Frustum frustum, int depth, int margin, boolean nearCenter);
		ChunkBuilder.BuiltChunk getBuiltChunk();
		Box getBoundingBox();
	}
	public interface Visitor {
		void visit(Octree.Node node, boolean skipVisibilityCheck, int depth, boolean nearCenter);
	}
	public Octree() {}
}
