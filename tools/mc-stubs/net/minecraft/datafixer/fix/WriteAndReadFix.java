package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;

public class WriteAndReadFix extends DataFix {
	private String name;
	private TypeReference type;
	public WriteAndReadFix(Schema outputSchema, String name, TypeReference type) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public WriteAndReadFix() {}
}
