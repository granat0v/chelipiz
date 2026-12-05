package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.function.Supplier;

public class Schema1458 extends IdentifierNormalizingSchema {
	public Schema1458(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public static TypeTemplate itemsAndCustomName(Schema schema) { throw new UnsupportedOperationException(); }
	public static TypeTemplate customName(Schema schema) { throw new UnsupportedOperationException(); }
	public Schema1458() {}
}
