package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class EntityBlockStateFix extends DataFix {
	private static Map<String, Integer> BLOCK_NAME_TO_ID;
	public EntityBlockStateFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public static int getNumericalBlockId(String blockId) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Typed<?> fixFallingBlock(Typed<?> fallingBlock) { throw new UnsupportedOperationException(); }
	private Typed<?> mergeIdAndData(Typed<?> entity, String oldIdKey, String oldDataKey, String newStateKey) { throw new UnsupportedOperationException(); }
	private Typed<?> useFunction(Typed<?> entity, String entityId, Function<Typed<?>, Typed<?>> fixer) { throw new UnsupportedOperationException(); }
	public EntityBlockStateFix() {}
}
