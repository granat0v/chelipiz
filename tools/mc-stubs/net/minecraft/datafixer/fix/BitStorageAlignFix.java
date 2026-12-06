package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.math.MathHelper;
import java.util.List;
import java.util.stream.LongStream;

public class BitStorageAlignFix extends DataFix {
	private static int MAX_BLOCK_STATE_ID;
	private static int MAX_HEIGHT_VALUE;
	private static int HEIGHT_VALUE_BITS;
	private static int MIN_PALETTE_BITS;
	private static int BITS_PER_LONG;
	public BitStorageAlignFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Typed<?> fixHeightmaps(Typed<?> level) { throw new UnsupportedOperationException(); }
	private static Typed<?> fixLevel(OpticFinder<?> sectionsFinder, OpticFinder<?> sectionFinder, OpticFinder<List<Pair<String, Dynamic<?>>>> paletteFinder, Typed<?> level) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixBitStorageArray(Dynamic<?> context, Dynamic<?> storage, int maxValue, int elementBits) { throw new UnsupportedOperationException(); }
	public static long[] resizePackedIntArray(int maxValue, int elementBits, long[] elements) { throw new UnsupportedOperationException(); }
	public BitStorageAlignFix() {}
}
