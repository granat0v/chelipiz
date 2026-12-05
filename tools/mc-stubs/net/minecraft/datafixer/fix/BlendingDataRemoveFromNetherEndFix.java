package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;

public class BlendingDataRemoveFromNetherEndFix extends DataFix {
	private static String OVERWORLD_DIMENSION;
	public BlendingDataRemoveFromNetherEndFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Dynamic<?> removeInapplicableBlendingData(Dynamic<?> chunk, OptionalDynamic<?> context) { throw new UnsupportedOperationException(); }
	public BlendingDataRemoveFromNetherEndFix() {}
}
