package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import it.unimi.dsi.fastutil.ints.*;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class ChunkHeightAndBiomeFix extends DataFix {
	public static String CONTEXT;
	private static String NAME;
	private static int CHUNK_SECTIONS_IN_OLD_CHUNK;
	private static int CHUNK_SECTIONS_IN_NEW_CHUNK;
	private static int MIN_CHUNK_SECTION_Y;
	public static int BIOME_ARRAY_SIZE;
	private static int BIOME_SECTION_COUNT;
	private static int BIOME_BITS_PER_ENTRY;
	private static long BIOME_ENTRY_MASK;
	private static String[] HEIGHTMAP_KEYS;
	private static Set<String> STATUSES_TO_SKIP_UPDATE;
	private static Set<String> STATUSES_REQUIRING_OLD_NOISE;
	private static Set<String> SURFACE_BLOCKS;
	private static int BLOCKS_PER_SECTION;
	private static int BIOME_ENTRIES_PER_CHUNK_SECTION;
	private static int UPPER_BIOME_SECTION_OFFSET;
	private static int DEEP_OCEAN_BIOME_ID;
	public static String PLAINS_ID;
	private static Int2ObjectMap<String> RAW_BIOME_IDS;
	public ChunkHeightAndBiomeFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixStatus(Dynamic<?> level, Set<String> blocks) { throw new UnsupportedOperationException(); }
	private static Dynamic<?>[] fixBiomes(Dynamic<?> level, boolean overworld, int bottomSectionY, MutableBoolean heightAlreadyUpdated) { throw new UnsupportedOperationException(); }
	private static int getClamped(int[] is, int index) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixLevel(Dynamic<?> level, boolean overworld, boolean heightAlreadyUpdated, boolean atNoiseStatus, Supplier<ProtoChunkTickListFix.PalettedSection> supplier) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixUpgradeData(Dynamic<T> upgradeData) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixCarvingMasks(Dynamic<?> level, int sectionsPerChunk, int oldBottomSectionY) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixChunkSectionList(Dynamic<?> level, String key) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixHeightmaps(Dynamic<?> level) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixHeightmap(Dynamic<?> heightmap) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixBiomes(Dynamic<?> level, Int2IntFunction biomeGetter) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixPalette(Dynamic<?> palette) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixPaletteWithData(Dynamic<?> palette, Dynamic<?> data) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixPalette(Dynamic<?> dynamic, Dynamic<?> dynamic2) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> expandPaletteToFitData(Dynamic<?> palette, Dynamic<?> data, List<Dynamic<?>> entries) { throw new UnsupportedOperationException(); }
	public static int ceilLog2(int value) { throw new UnsupportedOperationException(); }
	public ChunkHeightAndBiomeFix() {}
}
