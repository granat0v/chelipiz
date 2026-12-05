package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;

public class EntityFallDistanceFloatToDoubleFix extends DataFix {
	private TypeReference typeReference;
	public EntityFallDistanceFloatToDoubleFix(Schema outputSchema, TypeReference typeReference) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Typed<?> fixFallDistance(Typed<?> typed) { throw new UnsupportedOperationException(); }
	public EntityFallDistanceFloatToDoubleFix() {}
}
