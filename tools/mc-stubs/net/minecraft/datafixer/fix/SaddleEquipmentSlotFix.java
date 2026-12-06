package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.Util;
import java.util.Set;

public class SaddleEquipmentSlotFix extends DataFix {
	private static Set<String> FULL_SADDLE_STACK_ENTITY_IDS;
	private static Set<String> BOOLEAN_SADDLE_ENTITY_IDS;
	private static String OLD_NBT_KEY;
	private static String NEW_NBT_KEY;
	public SaddleEquipmentSlotFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixFullSaddleStackEntity(Dynamic<?> nbt) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixBooleanSaddleEntity(Dynamic<?> nbt) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixDropChances(Dynamic<?> nbt) { throw new UnsupportedOperationException(); }
	public SaddleEquipmentSlotFix() {}
}
