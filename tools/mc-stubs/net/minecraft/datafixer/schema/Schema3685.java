package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.function.Supplier;

public class Schema3685 extends IdentifierNormalizingSchema {
	public Schema3685(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	protected static TypeTemplate registerFields(Schema schema) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Schema3685() {}
}
