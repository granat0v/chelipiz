package net.minecraft.datafixer.fix;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.*;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.collection.Int2ObjectBiMap;
import net.minecraft.util.math.WordPackedArray;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.ByteBuffer;
import java.util.*;

public class ChunkPalettedStorageFix extends DataFix {
	private static int SIDE_FLAG_NORTH_WEST;
	private static int SIDE_FLAG_WEST;
	private static int SIDE_FLAG_SOUTH_WEST;
	private static int SIDE_FLAG_SOUTH;
	private static int SIDE_FLAG_SOUTH_EAST;
	private static int SIDE_FLAG_EAST;
	private static int SIDE_FLAG_NORTH_EAST;
	private static int SIDE_FLAG_NORTH;
	static Logger LOGGER;
	private static int BLOCKS_PER_SECTION;
	public ChunkPalettedStorageFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public static String getName(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public static String getProperty(Dynamic<?> dynamic, String propertyKey) { throw new UnsupportedOperationException(); }
	public static int addTo(Int2ObjectBiMap<Dynamic<?>> int2ObjectBiMap, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixChunk(Dynamic<?> chunkDynamic) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static int getSideToUpgradeFlag(boolean west, boolean east, boolean north, boolean south) { throw new UnsupportedOperationException(); }
	static class ChunkNibbleArray {
		private static int CONTENTS_LENGTH;
		private static int NIBBLE_BITS;
		private byte[] contents;
		public ChunkNibbleArray() { throw new UnsupportedOperationException(); }
		public ChunkNibbleArray(byte[] contents) { throw new UnsupportedOperationException(); }
		public int get(int x, int y, int z) { throw new UnsupportedOperationException(); }
		private boolean usesLowNibble(int index) { throw new UnsupportedOperationException(); }
		private int getRawIndex(int index) { throw new UnsupportedOperationException(); }
	}
	public enum Facing {
		DOWN, UP, NORTH, SOUTH, WEST, EAST;
		Facing() {}
		private ChunkPalettedStorageFix.Facing.Axis axis;
		private ChunkPalettedStorageFix.Facing.Direction direction;
		Facing(ChunkPalettedStorageFix.Facing.Direction direction, ChunkPalettedStorageFix.Facing.Axis axis) { throw new UnsupportedOperationException(); }
		public ChunkPalettedStorageFix.Facing.Direction getDirection() { throw new UnsupportedOperationException(); }
		public ChunkPalettedStorageFix.Facing.Axis getAxis() { throw new UnsupportedOperationException(); }
		public enum Axis {
			X, Y, Z;
		}
		public enum Direction {
			POSITIVE, NEGATIVE;
			Direction() {}
			private int offset;
			Direction(int offset) { throw new UnsupportedOperationException(); }
			public int getOffset() { throw new UnsupportedOperationException(); }
		}
	}
	static final class Level {
		private int sidesToUpgrade;
		private ChunkPalettedStorageFix.Section[] sections;
		private Dynamic<?> level;
		private int x;
		private int z;
		private Int2ObjectMap<Dynamic<?>> blockEntities;
		public Level(Dynamic<?> chunkTag) { throw new UnsupportedOperationException(); }
		private Dynamic<?> getBlockEntity(int packedLocalPos) { throw new UnsupportedOperationException(); }
		private Dynamic<?> removeBlockEntity(int packedLocalPos) { throw new UnsupportedOperationException(); }
		public static int adjacentTo(int packedLocalPos, ChunkPalettedStorageFix.Facing direction) { throw new UnsupportedOperationException(); }
		private void setBlock(int packedLocalPos, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
		private ChunkPalettedStorageFix.Section getSection(int packedLocalPos) { throw new UnsupportedOperationException(); }
		public Dynamic<?> getBlock(int packedLocalPos) { throw new UnsupportedOperationException(); }
		public Dynamic<?> transform() { throw new UnsupportedOperationException(); }
		public Level() {}
	}
	static class Mapping {
		static BitSet STAIR_BLOCKS;
		static BitSet DOOR_BLOCKS;
		static Dynamic<?> PUMPKIN_STATE;
		static Dynamic<?> SNOWY_PODZOL_STATE;
		static Dynamic<?> SNOWY_GRASS_BLOCK_STATE;
		static Dynamic<?> SNOWY_MYCELIUM_STATE;
		static Dynamic<?> UPPER_HALF_SUNFLOWER_STATE;
		static Dynamic<?> UPPER_HALF_LILAC_STATE;
		static Dynamic<?> UPPER_HALF_TALL_GRASS_STATE;
		static Dynamic<?> UPPER_HALF_LARGE_FERN_STATE;
		static Dynamic<?> UPPER_HALF_ROSE_BUSH_STATE;
		static Dynamic<?> UPPER_HALF_PEONY_STATE;
		static Map<String, Dynamic<?>> PLANT_TO_FLOWER_POT_STATES;
		static Map<String, Dynamic<?>> SKULL_IDS_TO_STATES;
		static Map<String, Dynamic<?>> DOOR_IDS_TO_STATES;
		static Map<String, Dynamic<?>> NOTE_BLOCK_IDS_TO_STATES;
		private static Int2ObjectMap<String> COLORS_BY_IDS;
		static Map<String, Dynamic<?>> BED_IDS_TO_STATES;
		static Map<String, Dynamic<?>> BANNER_IDS_TO_STATES;
		static Dynamic<?> AIR_STATE;
		public Mapping() { throw new UnsupportedOperationException(); }
		private static Map<String, Dynamic<?>> buildSkullStates() { throw new UnsupportedOperationException(); }
		private static Map<String, Dynamic<?>> buildDoorStates() { throw new UnsupportedOperationException(); }
		private static Map<String, Dynamic<?>> buildNoteBlockStates() { throw new UnsupportedOperationException(); }
		private static Int2ObjectMap<String> buildColorsByIds() { throw new UnsupportedOperationException(); }
		private static Map<String, Dynamic<?>> buildBedStates() { throw new UnsupportedOperationException(); }
		private static Map<String, Dynamic<?>> buildBannerStates() { throw new UnsupportedOperationException(); }
		private static void skull(Map<String, Dynamic<?>> map, int id, String entity, String type) { throw new UnsupportedOperationException(); }
		private static void door(Map<String, Dynamic<?>> map, String id) { throw new UnsupportedOperationException(); }
		private static void bed(Map<String, Dynamic<?>> map, int id, String color) { throw new UnsupportedOperationException(); }
		private static void banner(Map<String, Dynamic<?>> map, int id, String color) { throw new UnsupportedOperationException(); }
	}
	static class Section {
		private static int MAX_BLOCK_INDEX;
		private Int2ObjectBiMap<Dynamic<?>> paletteMap;
		private List<Dynamic<?>> paletteData;
		private Dynamic<?> section;
		private boolean hasBlocks;
		public Int2ObjectMap<IntList> inPlaceUpdates;
		public IntList innerPositions;
		public int y;
		private Set<Dynamic<?>> seenStates;
		private int[] states;
		public Section(Dynamic<?> section) { throw new UnsupportedOperationException(); }
		public Dynamic<?> getBlock(int index) { throw new UnsupportedOperationException(); }
		public void setBlock(int pos, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
		public int visit(int sidesToUpgrade) { throw new UnsupportedOperationException(); }
		private void addInPlaceUpdate(int blockId, int index) { throw new UnsupportedOperationException(); }
		public Dynamic<?> transform() { throw new UnsupportedOperationException(); }
		public Section() {}
	}
	public ChunkPalettedStorageFix() {}
}
