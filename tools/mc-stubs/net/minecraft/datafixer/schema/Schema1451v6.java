package net.minecraft.datafixer.schema;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.Hook.HookFunction;
import com.mojang.datafixers.types.templates.TypeTemplate;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Identifier;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.HashMap;

public class Schema1451v6 extends IdentifierNormalizingSchema {
	public static String SPECIAL_TYPE;
	private static int COLON_CHAR_CODE;
	protected static HookFunction CRITERIA_NAME_TO_TYPE_HOOK;
	protected static HookFunction CRITERIA_TYPE_TO_NAME_HOOK;
	public Schema1451v6(int versionKey, Schema parent) { throw new UnsupportedOperationException(); }
	public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) { throw new UnsupportedOperationException(); }
	protected static Map<String, Supplier<TypeTemplate>> createCriteriaTypeMap(Schema schema) { throw new UnsupportedOperationException(); }
	public static String toDotSeparated(String id) { throw new UnsupportedOperationException(); }
	public Schema1451v6() {}
}
