package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class LegacyDimensionFix extends DataFix {
	public LegacyDimensionFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixMap(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixPlayer(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fix(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public LegacyDimensionFix() {}
}
