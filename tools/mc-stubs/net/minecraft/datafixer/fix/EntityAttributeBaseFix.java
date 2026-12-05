package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.function.DoubleUnaryOperator;

public class EntityAttributeBaseFix extends ChoiceFix {
	private String attributeId;
	private DoubleUnaryOperator fixOperator;
	public EntityAttributeBaseFix(Schema outputSchema, String name, String entityId, String attributeId, DoubleUnaryOperator fixOperator) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixAttributes(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public EntityAttributeBaseFix() {}
}
