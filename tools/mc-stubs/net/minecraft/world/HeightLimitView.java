package net.minecraft.world;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;

public interface HeightLimitView {
	int getHeight();
	int getBottomY();
	default int getTopYInclusive() { throw new UnsupportedOperationException(); }
	default int countVerticalSections() { throw new UnsupportedOperationException(); }
	default int getBottomSectionCoord() { throw new UnsupportedOperationException(); }
	default int getTopSectionCoord() { throw new UnsupportedOperationException(); }
	default boolean isInHeightLimit(int y) { throw new UnsupportedOperationException(); }
	default boolean isOutOfHeightLimit(BlockPos pos) { throw new UnsupportedOperationException(); }
	default boolean isOutOfHeightLimit(int y) { throw new UnsupportedOperationException(); }
	default int getSectionIndex(int y) { throw new UnsupportedOperationException(); }
	default int sectionCoordToIndex(int coord) { throw new UnsupportedOperationException(); }
	default int sectionIndexToCoord(int index) { throw new UnsupportedOperationException(); }
	static HeightLimitView create(int bottomY, int height) { throw new UnsupportedOperationException(); }
}
