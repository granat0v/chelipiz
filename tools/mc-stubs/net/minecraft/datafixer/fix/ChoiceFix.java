package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;

public abstract class ChoiceFix extends DataFix {
	private String name;
	protected String choiceName;
	protected TypeReference type;
	public ChoiceFix(Schema outputSchema, boolean changesType, String name, TypeReference type, String choiceName) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	protected abstract Typed<?> transform(Typed<?> inputTyped);
	public ChoiceFix() {}
}
