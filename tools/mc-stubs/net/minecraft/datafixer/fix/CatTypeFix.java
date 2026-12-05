package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class CatTypeFix extends ChoiceFix {
	public CatTypeFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	private static int SIAMESE_OLD_TYPE;
	private static int SIAMESE_NEW_TYPE;
	private Dynamic<?> fixCatTypeData(Dynamic<?> catDynamic) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public CatTypeFix() {}
}
