package net.minecraft.block.entity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;

public interface StructureBoxRendering {
	RenderMode getRenderMode();
	StructureBox getStructureBox();
	enum RenderMode {
		NONE, BOX, BOX_AND_INVISIBLE_BLOCKS;
	}
	record StructureBox(BlockPos localPos, Vec3i size) {
		public static StructureBox create(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	}
}
