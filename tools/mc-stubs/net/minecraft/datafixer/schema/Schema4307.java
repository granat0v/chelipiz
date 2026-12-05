package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.SequencedMap;
import java.util.function.Supplier;

public class Schema4307 extends IdentifierNormalizingSchema {
	public Schema4307(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	public static SequencedMap<String, Supplier<TypeTemplate>> createDataComponentsMap(Schema schema) { throw new UnsupportedOperationException(); }
	private static TypeTemplate createBlockPredicateTemplate(Schema schema) { throw new UnsupportedOperationException(); }
	public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> map, Map<String, Supplier<TypeTemplate>> map2) { throw new UnsupportedOperationException(); }
	public Schema4307() {}
}
