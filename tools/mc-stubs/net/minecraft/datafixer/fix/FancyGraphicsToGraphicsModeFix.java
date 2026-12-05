package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class FancyGraphicsToGraphicsModeFix extends DataFix {
	public FancyGraphicsToGraphicsModeFix(Schema schema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> convertGraphicsMode(Dynamic<T> value) { throw new UnsupportedOperationException(); }
	public FancyGraphicsToGraphicsModeFix() {}
}
