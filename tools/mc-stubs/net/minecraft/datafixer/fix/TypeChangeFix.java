package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import net.minecraft.datafixer.FixUtil;

public class TypeChangeFix extends ChoiceFix {
	public TypeChangeFix(Schema outputSchema, String name, TypeReference type, String choiceName) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public TypeChangeFix() {}
}
