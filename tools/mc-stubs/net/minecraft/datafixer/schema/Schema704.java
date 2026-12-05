package net.minecraft.datafixer.schema;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.fix.BlockEntityIdFix;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

public class Schema704 extends Schema {
	protected static Map<String, String> BLOCK_RENAMES;
	protected static HookFunction ITEM_STACK_HOOK;
	public Schema704(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	public Type<?> getChoiceType(TypeReference type, String choiceName) { throw new UnsupportedOperationException(); }
	public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) { throw new UnsupportedOperationException(); }
	public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) { throw new UnsupportedOperationException(); }
	public Schema704() {}
}
