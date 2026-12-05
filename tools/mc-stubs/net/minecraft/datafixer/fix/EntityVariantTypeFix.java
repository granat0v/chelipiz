package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.util.function.Function;
import java.util.function.IntFunction;

public class EntityVariantTypeFix extends ChoiceFix {
	private String variantKey;
	private IntFunction<String> variantIntToId;
	public EntityVariantTypeFix(Schema outputSchema, String name, TypeReference type, String entityId, String variantKey, IntFunction<String> variantIntToId) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateEntity(Dynamic<T> entity, String oldVariantKey, String newVariantKey, Function<Dynamic<T>, Dynamic<T>> variantConverter) { throw new UnsupportedOperationException(); }
	public EntityVariantTypeFix() {}
}
