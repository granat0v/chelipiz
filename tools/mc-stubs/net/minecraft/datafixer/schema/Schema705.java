package net.minecraft.datafixer.schema;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.function.Supplier;
import java.util.HashMap;

public class Schema705 extends IdentifierNormalizingSchema {
	static Map<String, String> ITEM_TO_ENTITY;
	protected static HookFunction ITEM_STACK_HOOK;
	public Schema705(int i, Schema schema) { throw new UnsupportedOperationException(); }
	protected static void targetEntityItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) { throw new UnsupportedOperationException(); }
	protected static void targetInTile(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) { throw new UnsupportedOperationException(); }
	public Schema705() {}
}
