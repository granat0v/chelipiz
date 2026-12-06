package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.CompoundList.CompoundListType;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.List;

public class MissingDimensionFix extends DataFix {
	public MissingDimensionFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	protected static <A>Type<Pair<A, Dynamic<?>>> extract1(String field, Type<A> type) { throw new UnsupportedOperationException(); }
	protected static <A>Type<Pair<Either<A, Unit>, Dynamic<?>>> extract1Opt(String field, Type<A> type) { throw new UnsupportedOperationException(); }
	protected static <A1, A2>Type<Pair<Either<A1, Unit>, Pair<Either<A2, Unit>, Dynamic<?>>>> extract2Opt(String field1, Type<A1> type1, String field2, Type<A2> type2) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	protected static Type<? extends Pair<? extends Either<? extends Pair<? extends Either<?, Unit>, ? extends Pair<? extends Either<? extends List<? extends Pair<? extends Either<?, Unit>, Dynamic<?>>>, Unit>, Dynamic<?>>>, Unit>, Dynamic<?>>> flatGeneratorType(Schema schema) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> createDefaultDimensionSettings(Dynamic<T> worldGenSettingsDynamic) { throw new UnsupportedOperationException(); }
	public MissingDimensionFix() {}
}
