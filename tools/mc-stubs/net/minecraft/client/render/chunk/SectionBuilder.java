package net.minecraft.client.render.chunk;

import com.mojang.blaze3d.systems.VertexSorter;
import com.mojang.blaze3d.vertex.VertexFormat;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class SectionBuilder {
	private BlockRenderManager blockRenderManager;
	private BlockEntityRenderManager blockEntityRenderDispatcher;
	public SectionBuilder(BlockRenderManager blockRenderManager, BlockEntityRenderManager blockEntityRenderDispatcher) { throw new UnsupportedOperationException(); }
	public SectionBuilder.RenderData build(ChunkSectionPos sectionPos, ChunkRendererRegion renderRegion, VertexSorter vertexSorter, BlockBufferAllocatorStorage allocatorStorage) { throw new UnsupportedOperationException(); }
	private BufferBuilder beginBufferBuilding(Map<BlockRenderLayer, BufferBuilder> builders, BlockBufferAllocatorStorage allocatorStorage, BlockRenderLayer layer) { throw new UnsupportedOperationException(); }
	private <E extends BlockEntity>void addBlockEntity(SectionBuilder.RenderData data, E blockEntity) { throw new UnsupportedOperationException(); }
	public static final class RenderData {
		public List<BlockEntity> blockEntities;
		public Map<BlockRenderLayer, BuiltBuffer> buffers;
		public ChunkOcclusionData chunkOcclusionData;
		public BuiltBuffer.SortState translucencySortingData;
		public void close() { throw new UnsupportedOperationException(); }
	}
	public SectionBuilder() {}
}
