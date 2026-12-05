package net.minecraft.client.render.chunk;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.List;

public interface AbstractChunkRenderData extends AutoCloseable {
	default boolean hasPosition(NormalizedRelativePos pos) { throw new UnsupportedOperationException(); }
	default boolean hasData() { throw new UnsupportedOperationException(); }
	default boolean hasTranslucentLayers() { throw new UnsupportedOperationException(); }
	default boolean containsLayer(BlockRenderLayer layer) { throw new UnsupportedOperationException(); }
	default List<BlockEntity> getBlockEntities() { throw new UnsupportedOperationException(); }
	boolean isVisibleThrough(Direction from, Direction to);
	default Buffers getBuffersForLayer(BlockRenderLayer layer) { throw new UnsupportedOperationException(); }
	default void close() { throw new UnsupportedOperationException(); }
}
