package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class CarvingStepRemoveFix extends DataFix {
	public CarvingStepRemoveFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Typed<?> removeCarvingMasks(Typed<?> typed) { throw new UnsupportedOperationException(); }
	public CarvingStepRemoveFix() {}
}
