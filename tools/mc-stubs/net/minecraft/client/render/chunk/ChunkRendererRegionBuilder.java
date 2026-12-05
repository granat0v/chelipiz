package net.minecraft.client.render.chunk;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;

public class ChunkRendererRegionBuilder {
	private Long2ObjectMap<RenderedChunk> renderedChunksByPos;
	public ChunkRendererRegion build(World world, long sectionPos) { throw new UnsupportedOperationException(); }
	private RenderedChunk getRenderedChunk(World world, int sectionX, int sectionY, int sectionZ) { throw new UnsupportedOperationException(); }
}
