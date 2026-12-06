package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.Util;
import java.util.Optional;
import java.util.function.Function;

public class ItemVariantComponentizationFix extends DataFix {
	public ItemVariantComponentizationFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public final TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static String getTropicalFishBaseColorName(int variant) { throw new UnsupportedOperationException(); }
	private static String getTropicalFishPatternColorName(int variant) { throw new UnsupportedOperationException(); }
	private static String getTropicalFishPatternName(int variant) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixTropicalFishBucket(Dynamic<T> dynamic, Dynamic<T> dynamic2) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixAxolotlBucket(Dynamic<T> dynamic, Dynamic<T> dynamic2) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixSalmonBucket(Dynamic<T> dynamic, Dynamic<T> dynamic2) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixPainting(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	interface BucketVariantFixer extends Function<Typed<?>, Typed<?>> {
		default Typed<?> apply(Typed<?> typed) { throw new UnsupportedOperationException(); }
		default <T>Dynamic<T> fixRemainder(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
		<T>Dynamic<T> fixRemainder(Dynamic<T> dynamic, Dynamic<T> dynamic2);
	}
	public ItemVariantComponentizationFix() {}
}
