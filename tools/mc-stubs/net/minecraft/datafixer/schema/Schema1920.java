package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.function.Supplier;

public class Schema1920 extends IdentifierNormalizingSchema {
	public Schema1920(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	protected static void registerContainerBlockEntity(Schema schema, Map<String, Supplier<TypeTemplate>> map, String name) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Schema1920() {}
}
