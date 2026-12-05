package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;

public class RaidRenamesDataFix extends DataFix {
	public RaidRenamesDataFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixRaidsData(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixRaid(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public RaidRenamesDataFix() {}
}
