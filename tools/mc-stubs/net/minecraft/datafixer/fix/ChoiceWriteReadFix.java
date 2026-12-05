package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.util.Util;

public abstract class ChoiceWriteReadFix extends DataFix {
	private String name;
	private String choiceName;
	private TypeReference type;
	public ChoiceWriteReadFix(Schema schema, boolean changesType, String name, TypeReference typeReference, String choiceName) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <S, T, A>TypeRewriteRule buildRule(Type<S> inputType, Type<T> outputType, Type<?> transitionalType, OpticFinder<A> choiceFinder) { throw new UnsupportedOperationException(); }
	protected abstract <T>Dynamic<T> transform(Dynamic<T> data);
	public ChoiceWriteReadFix() {}
}
