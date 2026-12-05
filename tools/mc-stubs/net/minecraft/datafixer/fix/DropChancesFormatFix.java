package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;

public class DropChancesFormatFix extends DataFix {
	private static List<String> ARMOR_SLOT_NAMES;
	private static List<String> HAND_SLOT_NAMES;
	private static float DEFAULT_DROP_CHANCE;
	public DropChancesFormatFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Dynamic<?> applyDropChances(Dynamic<?> target, List<Float> chances, List<String> slotNames) { throw new UnsupportedOperationException(); }
	private static List<Float> readDropChanceList(OptionalDynamic<?> optionalDynamic) { throw new UnsupportedOperationException(); }
	public DropChancesFormatFix() {}
}
