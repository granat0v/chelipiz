package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.chunk.ChunkBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class BuiltChunkStorage {
	protected WorldRenderer worldRenderer;
	protected World world;
	protected int sizeY;
	protected int sizeX;
	protected int sizeZ;
	private int viewDistance;
	private ChunkSectionPos sectionPos;
	public ChunkBuilder.BuiltChunk[] chunks;
	public BuiltChunkStorage(ChunkBuilder chunkBuilder, World world, int viewDistance, WorldRenderer worldRenderer) { throw new UnsupportedOperationException(); }
	protected void createChunks(ChunkBuilder chunkBuilder) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	private int getChunkIndex(int x, int y, int z) { throw new UnsupportedOperationException(); }
	protected void setViewDistance(int viewDistance) { throw new UnsupportedOperationException(); }
	public int getViewDistance() { throw new UnsupportedOperationException(); }
	public HeightLimitView getWorld() { throw new UnsupportedOperationException(); }
	public void updateCameraPosition(ChunkSectionPos sectionPos) { throw new UnsupportedOperationException(); }
	public ChunkSectionPos getSectionPos() { throw new UnsupportedOperationException(); }
	public void scheduleRebuild(int x, int y, int z, boolean important) { throw new UnsupportedOperationException(); }
	protected ChunkBuilder.BuiltChunk getRenderedChunk(BlockPos blockPos) { throw new UnsupportedOperationException(); }
	protected ChunkBuilder.BuiltChunk getRenderedChunk(long sectionPos) { throw new UnsupportedOperationException(); }
	private ChunkBuilder.BuiltChunk getRenderedChunk(int sectionX, int sectionY, int sectionZ) { throw new UnsupportedOperationException(); }
	private boolean isSectionWithinViewDistance(int sectionX, int sectionY, int sectionZ) { throw new UnsupportedOperationException(); }
	public BuiltChunkStorage() {}
}
