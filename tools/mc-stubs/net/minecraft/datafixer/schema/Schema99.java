package net.minecraft.datafixer.schema;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import com.mojang.datafixers.types.templates.TypeTemplate;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.TypeReferences;
import org.slf4j.Logger;
import java.util.Map;
import java.util.function.Supplier;
import java.util.HashMap;

public class Schema99 extends Schema {
	private static Logger LOGGER;
	static Map<String, String> BLOCKS_TO_BLOCK_ENTITIES;
	public static Map<String, String> ENTITY_TO_BLOCK_ENTITY_RENAMES;
	protected static HookFunction BLOCK_ENTITY_TAG_HOOK;
	public Schema99(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	protected static void targetInTile(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) { throw new UnsupportedOperationException(); }
	protected static void targetDisplayTile(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) { throw new UnsupportedOperationException(); }
	protected static void targetItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public static TypeTemplate createSignTypeTemplate(Schema schema) { throw new UnsupportedOperationException(); }
	public static TypeTemplate createHangingSignTypeTemplate(Schema schema) { throw new UnsupportedOperationException(); }
	public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) { throw new UnsupportedOperationException(); }
	public static TypeTemplate createItemTagTypeTemplate(Schema schema) { throw new UnsupportedOperationException(); }
	protected static <T>T updateBlockEntityTags(Dynamic<T> stack, Map<String, String> renames, Map<String, String> map) { throw new UnsupportedOperationException(); }
	public Schema99() {}
}
