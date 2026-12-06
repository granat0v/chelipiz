package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.Util;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class ItemStackCustomNameToItemNameFix extends DataFix {
	private static Set<String> EXPLORER_MAP_NAMES;
	public ItemStackCustomNameToItemNameFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public final TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Typed<T> fixExplorerMaps(Typed<T> typed) { throw new UnsupportedOperationException(); }
	private static <T>Typed<T> fixOminousBanner(Typed<T> typed) { throw new UnsupportedOperationException(); }
	private static <T>Typed<T> fix(Typed<T> typed, Predicate<String> namePredicate) { throw new UnsupportedOperationException(); }
	public ItemStackCustomNameToItemNameFix() {}
}
