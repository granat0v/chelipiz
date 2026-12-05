package net.minecraft.client.render;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.chunk.AbstractChunkRenderData;
import net.minecraft.client.render.chunk.ChunkBuilder;
import net.minecraft.client.render.chunk.ChunkRenderData;
import net.minecraft.client.render.chunk.Octree;
import net.minecraft.server.network.ChunkFilter;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.*;
import net.minecraft.world.HeightLimitView;
import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

public class ChunkRenderingDataPreparer {
	private static Logger LOGGER;
	private static Direction[] DIRECTIONS;
	private static int DEFAULT_SECTION_DISTANCE;
	private static int SECTION_DISTANCE;
	private static double CHUNK_INNER_DIAGONAL_LENGTH;
	private boolean terrainUpdateScheduled;
	private Future<?> terrainUpdateFuture;
	private BuiltChunkStorage builtChunkStorage;
	private AtomicReference<ChunkRenderingDataPreparer.PreparerState> state;
	private AtomicReference<ChunkRenderingDataPreparer.Events> events;
	private AtomicBoolean needsUpdate;
	public void setStorage(BuiltChunkStorage storage) { throw new UnsupportedOperationException(); }
	public void scheduleTerrainUpdate() { throw new UnsupportedOperationException(); }
	public void collectChunks(Frustum frustum, List<ChunkBuilder.BuiltChunk> builtChunks, List<ChunkBuilder.BuiltChunk> nearbyChunks) { throw new UnsupportedOperationException(); }
	public boolean updateFrustum() { throw new UnsupportedOperationException(); }
	public void addNeighbors(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public void schedulePropagationFrom(ChunkBuilder.BuiltChunk builtChunk) { throw new UnsupportedOperationException(); }
	public void updateSectionOcclusionGraph(boolean cullChunks, Camera camera, Frustum frustum, List<ChunkBuilder.BuiltChunk> builtChunk, LongOpenHashSet activeSections) { throw new UnsupportedOperationException(); }
	private void updateTerrain(boolean cullChunks, Camera camera, Vec3d cameraPos, LongOpenHashSet activeSections) { throw new UnsupportedOperationException(); }
	private void updateNow(boolean cullChunks, Frustum frustum, List<ChunkBuilder.BuiltChunk> builtChunks, Vec3d cameraPos, LongOpenHashSet activeSections) { throw new UnsupportedOperationException(); }
	private void scheduleNew(ChunkRenderingDataPreparer.PreparerState preparerState) { throw new UnsupportedOperationException(); }
	private void addNeighbors(ChunkRenderingDataPreparer.Events events, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private void scheduleLater(Camera camera, Queue<ChunkRenderingDataPreparer.ChunkInfo> queue) { throw new UnsupportedOperationException(); }
	private void update(ChunkRenderingDataPreparer.RenderableChunks renderableChunks, Vec3d pos, Queue<ChunkRenderingDataPreparer.ChunkInfo> queue, boolean cullChunks, Consumer<ChunkBuilder.BuiltChunk> consumer, LongOpenHashSet longOpenHashSet) { throw new UnsupportedOperationException(); }
	private boolean isWithinViewDistance(long centerSectionPos, long otherSectionPos) { throw new UnsupportedOperationException(); }
	private ChunkBuilder.BuiltChunk getRenderedChunk(long sectionPos, ChunkBuilder.BuiltChunk chunk, Direction direction) { throw new UnsupportedOperationException(); }
	public ChunkRenderingDataPreparer.ChunkInfo getInfo(ChunkBuilder.BuiltChunk chunk) { throw new UnsupportedOperationException(); }
	public Octree getOctree() { throw new UnsupportedOperationException(); }
	public static class ChunkInfo {
		protected ChunkBuilder.BuiltChunk chunk;
		private byte direction;
		public byte cullingState;
		public int propagationLevel;
		public ChunkInfo(ChunkBuilder.BuiltChunk builtChunk, Direction fromDirection, int level) { throw new UnsupportedOperationException(); }
		void updateCullingState(byte parentCullingState, Direction from) { throw new UnsupportedOperationException(); }
		boolean canCull(Direction from) { throw new UnsupportedOperationException(); }
		void addDirection(Direction direction) { throw new UnsupportedOperationException(); }
		public boolean hasDirection(int ordinal) { throw new UnsupportedOperationException(); }
		boolean hasAnyDirection() { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public ChunkInfo() {}
	}
	static class ChunkInfoList {
		private ChunkRenderingDataPreparer.ChunkInfo[] current;
		public ChunkInfoList(int size) { throw new UnsupportedOperationException(); }
		public void setInfo(ChunkBuilder.BuiltChunk chunk, ChunkRenderingDataPreparer.ChunkInfo info) { throw new UnsupportedOperationException(); }
		public ChunkRenderingDataPreparer.ChunkInfo getInfo(ChunkBuilder.BuiltChunk chunk) { throw new UnsupportedOperationException(); }
		public ChunkInfoList() {}
	}
	record Events(LongSet chunksWhichReceivedNeighbors, BlockingQueue<ChunkBuilder.BuiltChunk> sectionsToPropagateFrom) {
	}
	record PreparerState(ChunkRenderingDataPreparer.RenderableChunks storage, ChunkRenderingDataPreparer.Events events) {
	}
	static class RenderableChunks {
		public ChunkRenderingDataPreparer.ChunkInfoList infoList;
		public Octree octree;
		public Long2ObjectMap<List<ChunkBuilder.BuiltChunk>> queue;
		public RenderableChunks(BuiltChunkStorage storage) { throw new UnsupportedOperationException(); }
		public RenderableChunks() {}
	}
}
