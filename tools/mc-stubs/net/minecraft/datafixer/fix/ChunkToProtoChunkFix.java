package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import it.unimi.dsi.fastutil.shorts.ShortList;
import net.minecraft.datafixer.TypeReferences;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ChunkToProtoChunkFix extends DataFix {
	private static int SECTION_COUNT;
	private static int BIOME_ARRAY_SIZE;
	private static int BYTE_MASK;
	private static int SECTION_Y_SHIFT;
	private static int LOCAL_COORD_MASK;
	public ChunkToProtoChunkFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixLevel(Dynamic<T> level) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixBiomes(Dynamic<T> level) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixTileTicks(Dynamic<T> level) { throw new UnsupportedOperationException(); }
	private static short packChunkSectionPos(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public ChunkToProtoChunkFix() {}
}
