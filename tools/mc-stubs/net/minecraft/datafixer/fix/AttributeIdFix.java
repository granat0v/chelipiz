package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.datafixer.TypeReferences;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;

public class AttributeIdFix extends DataFix {
	private static long INT_MASK;
	private static Map<UUID, String> UUID_TO_ID;
	private static Map<String, String> NAME_TO_ID;
	public AttributeIdFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Stream<Dynamic<?>> castAndFixModifiers(Stream<?> stream) { throw new UnsupportedOperationException(); }
	private static Stream<Dynamic<?>> fixModifiers(Stream<Dynamic<?>> modifierStream) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> renameOtherFields(Dynamic<?> modifier) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixItemStack(Dynamic<?> stackData) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixAttribute(Dynamic<?> attribute) { throw new UnsupportedOperationException(); }
	private static Typed<?> fixEntity(Typed<?> entity) { throw new UnsupportedOperationException(); }
	public static UUID getUuidFromIntArray(int[] uuidArray) { throw new UnsupportedOperationException(); }
	public AttributeIdFix() {}
}
