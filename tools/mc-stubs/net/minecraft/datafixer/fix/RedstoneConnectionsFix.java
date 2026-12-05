package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class RedstoneConnectionsFix extends DataFix {
	public RedstoneConnectionsFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> updateBlockState(Dynamic<T> blockStateDynamic) { throw new UnsupportedOperationException(); }
	private static boolean hasObsoleteValue(String value) { throw new UnsupportedOperationException(); }
	public RedstoneConnectionsFix() {}
}
