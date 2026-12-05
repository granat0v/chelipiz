package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class VillagerFollowRangeFix extends ChoiceFix {
	private static double OLD_RANGE;
	private static double NEW_RANGE;
	public VillagerFollowRangeFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fix(Dynamic<?> villagerDynamic) { throw new UnsupportedOperationException(); }
	public VillagerFollowRangeFix() {}
}
