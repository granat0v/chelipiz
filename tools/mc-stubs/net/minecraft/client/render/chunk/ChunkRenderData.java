package net.minecraft.client.render.chunk;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ChunkRenderData implements AbstractChunkRenderData {
	public static AbstractChunkRenderData HIDDEN;
	public static AbstractChunkRenderData READY;
	private List<BlockEntity> blockEntities;
	private ChunkOcclusionData chunkOcclusionData;
	private BuiltBuffer.SortState translucencySortingData;
	private NormalizedRelativePos pos;
	private Map<BlockRenderLayer, Buffers> buffersByLayer;
	public ChunkRenderData(NormalizedRelativePos pos, SectionBuilder.RenderData renderData) { throw new UnsupportedOperationException(); }
	public void setPos(NormalizedRelativePos pos) { throw new UnsupportedOperationException(); }
	public boolean hasPosition(NormalizedRelativePos pos) { throw new UnsupportedOperationException(); }
	public boolean hasData() { throw new UnsupportedOperationException(); }
	public boolean containsLayer(BlockRenderLayer layer) { throw new UnsupportedOperationException(); }
	public List<BlockEntity> getBlockEntities() { throw new UnsupportedOperationException(); }
	public boolean isVisibleThrough(Direction from, Direction to) { throw new UnsupportedOperationException(); }
	public Buffers getBuffersForLayer(BlockRenderLayer layer) { throw new UnsupportedOperationException(); }
	public void upload(BlockRenderLayer layer, BuiltBuffer builtBuffer, long sectionPos) { throw new UnsupportedOperationException(); }
	public void uploadIndexBuffer(BlockRenderLayer layer, BufferAllocator.CloseableBuffer buffer, long sectionPos) { throw new UnsupportedOperationException(); }
	public boolean hasTranslucentLayers() { throw new UnsupportedOperationException(); }
	public BuiltBuffer.SortState getTranslucencySortingData() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public ChunkRenderData() {}
}
