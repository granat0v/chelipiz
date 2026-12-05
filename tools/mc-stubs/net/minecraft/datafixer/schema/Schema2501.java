package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.function.Supplier;

public class Schema2501 extends IdentifierNormalizingSchema {
	public Schema2501(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	private static void registerFurnace(Schema schema, Map<String, Supplier<TypeTemplate>> blockEntityTypes, String name) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Schema2501() {}
}
