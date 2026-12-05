package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class WolfHealthFix extends ChoiceFix {
	private static String WOLF_ENTITY_ID;
	private static String MAX_HEALTH_ATTRIBUTE_ID;
	public WolfHealthFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public WolfHealthFix() {}
}
