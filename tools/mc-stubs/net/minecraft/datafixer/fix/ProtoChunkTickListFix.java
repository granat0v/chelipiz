package net.minecraft.datafixer.fix;

import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.datafixer.TypeReferences;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ProtoChunkTickListFix extends DataFix {
	private static int CHUNK_EDGE_LENGTH;
	private static ImmutableSet<String> ALWAYS_WATERLOGGED_BLOCK_IDS;
	public ProtoChunkTickListFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixToBeTicked(Dynamic<?> levelDynamic, Int2ObjectMap<Supplier<PalettedSection>> sectionsByY, byte bottomSectionY, int chunkX, int chunkZ, String key, Function<Dynamic<?>, String> blockIdGetter) { throw new UnsupportedOperationException(); }
	private static String getBlockIdToBeTicked(Dynamic<?> blockState) { throw new UnsupportedOperationException(); }
	private static String getFluidBlockIdToBeTicked(Dynamic<?> blockState) { throw new UnsupportedOperationException(); }
	private Dynamic<?> createTileTickObject(Dynamic<?> levelDynamic, Supplier<PalettedSection> sectionSupplier, int sectionX, int sectionY, int sectionZ, int packedLocalPos, Function<Dynamic<?>, String> blockIdGetter) { throw new UnsupportedOperationException(); }
	public static final class PalettedSection {
		private static long MIN_UNIT_SIZE;
		private List<? extends Dynamic<?>> palette;
		private long[] data;
		private int unitSize;
		private long unitMask;
		private int unitsPerLong;
		public PalettedSection(List<? extends Dynamic<?>> palette, long[] data) { throw new UnsupportedOperationException(); }
		public Dynamic<?> get(int localX, int localY, int localZ) { throw new UnsupportedOperationException(); }
		private int packLocalPos(int localX, int localY, int localZ) { throw new UnsupportedOperationException(); }
		public List<? extends Dynamic<?>> getPalette() { throw new UnsupportedOperationException(); }
		public long[] getData() { throw new UnsupportedOperationException(); }
		public PalettedSection() {}
	}
	public ProtoChunkTickListFix() {}
}
