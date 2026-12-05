package net.minecraft.world.chunk.light;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.ChunkNibbleArray;
import org.jspecify.annotations.Nullable;

public interface ChunkLightingView extends LightingView {
	ChunkNibbleArray getLightSection(ChunkSectionPos pos);
	int getLightLevel(BlockPos pos);
	enum Empty implements ChunkLightingView {
		INSTANCE;
		public ChunkNibbleArray getLightSection(ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
		public int getLightLevel(BlockPos pos) { throw new UnsupportedOperationException(); }
		public void checkBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean hasUpdates() { throw new UnsupportedOperationException(); }
		public int doLightUpdates() { throw new UnsupportedOperationException(); }
		public void setSectionStatus(ChunkSectionPos pos, boolean notReady) { throw new UnsupportedOperationException(); }
		public void setColumnEnabled(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
		public void propagateLight(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	}
}
