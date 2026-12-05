package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class RemoveFilteredSignTextFix extends ChoiceWriteReadFix {
	public RemoveFilteredSignTextFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> transform(Dynamic<T> data) { throw new UnsupportedOperationException(); }
	public RemoveFilteredSignTextFix() {}
}
