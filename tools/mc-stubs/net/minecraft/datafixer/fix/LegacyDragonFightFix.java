package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;

public class LegacyDragonFightFix extends DataFix {
	public LegacyDragonFightFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateExitPortalLocation(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public LegacyDragonFightFix() {}
}
