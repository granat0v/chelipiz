package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import com.mojang.datafixers.types.templates.TypeTemplate;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.function.Supplier;
import java.util.HashMap;

public class Schema1460 extends IdentifierNormalizingSchema {
	public Schema1460(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	protected static void targetEntityItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) { throw new UnsupportedOperationException(); }
	protected static void registerInventory(Schema schema, Map<String, Supplier<TypeTemplate>> map, String name) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) { throw new UnsupportedOperationException(); }
	public Schema1460() {}
}
