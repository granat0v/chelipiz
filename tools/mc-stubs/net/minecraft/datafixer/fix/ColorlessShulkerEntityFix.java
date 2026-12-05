package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import net.minecraft.datafixer.TypeReferences;

public class ColorlessShulkerEntityFix extends ChoiceFix {
	private static int OLD_PURPLE_COLOR;
	private static int DEFAULT_COLOR;
	public ColorlessShulkerEntityFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public ColorlessShulkerEntityFix() {}
}
