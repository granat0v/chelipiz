package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

public abstract class AbstractUuidFix extends DataFix {
	protected TypeReference typeReference;
	public AbstractUuidFix(Schema outputSchema, TypeReference typeReference) { throw new UnsupportedOperationException(); }
	protected Typed<?> updateTyped(Typed<?> typed, String name, Function<Dynamic<?>, Dynamic<?>> updater) { throw new UnsupportedOperationException(); }
	protected static Optional<Dynamic<?>> updateStringUuid(Dynamic<?> dynamic, String oldKey, String newKey) { throw new UnsupportedOperationException(); }
	protected static Optional<Dynamic<?>> updateCompoundUuid(Dynamic<?> dynamic, String oldKey, String newKey) { throw new UnsupportedOperationException(); }
	protected static Optional<Dynamic<?>> updateRegularMostLeast(Dynamic<?> dynamic, String oldKey, String newKey) { throw new UnsupportedOperationException(); }
	protected static Optional<Dynamic<?>> createArrayFromStringUuid(Dynamic<?> dynamic, String key) { throw new UnsupportedOperationException(); }
	protected static Optional<Dynamic<?>> createArrayFromCompoundUuid(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	protected static Optional<Dynamic<?>> createArrayFromMostLeastTags(Dynamic<?> dynamic, String mostBitsKey, String leastBitsKey) { throw new UnsupportedOperationException(); }
	protected static Optional<Dynamic<?>> createArray(Dynamic<?> dynamic, long mostBits, long leastBits) { throw new UnsupportedOperationException(); }
	public AbstractUuidFix() {}
}
