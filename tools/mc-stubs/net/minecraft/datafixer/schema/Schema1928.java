package net.minecraft.datafixer.schema;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.Map;
import java.util.function.Supplier;

public class Schema1928 extends IdentifierNormalizingSchema {
	public Schema1928(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	protected static void targetEntityItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Schema1928() {}
}
