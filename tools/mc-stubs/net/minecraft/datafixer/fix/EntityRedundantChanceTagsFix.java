package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Codec;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;

public class EntityRedundantChanceTagsFix extends DataFix {
	private static int HAND_SLOTS_COUNT;
	private static int ARMOR_SLOTS_COUNT;
	private static Codec<List<Float>> FLOAT_LIST_CODEC;
	public EntityRedundantChanceTagsFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static boolean hasZeroDropChance(OptionalDynamic<?> listTag, int expectedLength) { throw new UnsupportedOperationException(); }
	public EntityRedundantChanceTagsFix() {}
}
