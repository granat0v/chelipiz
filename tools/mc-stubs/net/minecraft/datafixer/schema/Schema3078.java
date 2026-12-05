package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.function.Supplier;

public class Schema3078 extends IdentifierNormalizingSchema {
	public Schema3078(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	protected static void targetEntityItems(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, String entityId) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Schema3078() {}
}
