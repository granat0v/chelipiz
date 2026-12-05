package net.minecraft.world.chunk.light;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkProvider;
import org.jspecify.annotations.Nullable;

public class LightingProvider implements LightingView {
	public static int MAX_LIGHT_LEVEL;
	public static LightingProvider DEFAULT;
	protected HeightLimitView world;
	private ChunkLightProvider<?, ?> blockLightProvider;
	private ChunkLightProvider<?, ?> skyLightProvider;
	public LightingProvider(ChunkProvider chunkProvider, boolean hasBlockLight, boolean hasSkyLight) { throw new UnsupportedOperationException(); }
	public LightingProvider() { throw new UnsupportedOperationException(); }
	public void checkBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean hasUpdates() { throw new UnsupportedOperationException(); }
	public int doLightUpdates() { throw new UnsupportedOperationException(); }
	public void setSectionStatus(ChunkSectionPos pos, boolean notReady) { throw new UnsupportedOperationException(); }
	public void setColumnEnabled(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
	public void propagateLight(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public ChunkLightingView get(LightType lightType) { throw new UnsupportedOperationException(); }
	public String displaySectionLevel(LightType lightType, ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	public LightStorage.Status getStatus(LightType lightType, ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	public void enqueueSectionData(LightType lightType, ChunkSectionPos pos, ChunkNibbleArray nibbles) { throw new UnsupportedOperationException(); }
	public void setRetainData(ChunkPos pos, boolean retainData) { throw new UnsupportedOperationException(); }
	public int getLight(BlockPos pos, int ambientDarkness) { throw new UnsupportedOperationException(); }
	public boolean isLightingEnabled(long sectionPos) { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getBottomY() { throw new UnsupportedOperationException(); }
	public int getTopY() { throw new UnsupportedOperationException(); }
}
