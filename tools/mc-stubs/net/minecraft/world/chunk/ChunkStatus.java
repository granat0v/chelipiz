package net.minecraft.world.chunk;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;

public class ChunkStatus {
	public static int RADIUS;
	private static EnumSet<Heightmap.Type> WORLD_GEN_HEIGHTMAP_TYPES;
	public static EnumSet<Heightmap.Type> NORMAL_HEIGHTMAP_TYPES;
	public static ChunkStatus EMPTY;
	public static ChunkStatus STRUCTURE_STARTS;
	public static ChunkStatus STRUCTURE_REFERENCES;
	public static ChunkStatus BIOMES;
	public static ChunkStatus NOISE;
	public static ChunkStatus SURFACE;
	public static ChunkStatus CARVERS;
	public static ChunkStatus FEATURES;
	public static ChunkStatus INITIALIZE_LIGHT;
	public static ChunkStatus LIGHT;
	public static ChunkStatus SPAWN;
	public static ChunkStatus FULL;
	public static Codec<ChunkStatus> CODEC;
	private int index;
	private ChunkStatus previous;
	private ChunkType chunkType;
	private EnumSet<Heightmap.Type> heightMapTypes;
	private static ChunkStatus register(String id, ChunkStatus previous, EnumSet<Heightmap.Type> heightMapTypes, ChunkType chunkType) { throw new UnsupportedOperationException(); }
	public static List<ChunkStatus> createOrderedList() { throw new UnsupportedOperationException(); }
	public ChunkStatus(ChunkStatus previous, EnumSet<Heightmap.Type> heightMapTypes, ChunkType chunkType) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public ChunkStatus getPrevious() { throw new UnsupportedOperationException(); }
	public ChunkType getChunkType() { throw new UnsupportedOperationException(); }
	public static ChunkStatus byId(String id) { throw new UnsupportedOperationException(); }
	public EnumSet<Heightmap.Type> getHeightmapTypes() { throw new UnsupportedOperationException(); }
	public boolean isAtLeast(ChunkStatus other) { throw new UnsupportedOperationException(); }
	public boolean isLaterThan(ChunkStatus other) { throw new UnsupportedOperationException(); }
	public boolean isAtMost(ChunkStatus other) { throw new UnsupportedOperationException(); }
	public boolean isEarlierThan(ChunkStatus other) { throw new UnsupportedOperationException(); }
	public static ChunkStatus max(ChunkStatus a, ChunkStatus b) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public ChunkStatus() {}
}
