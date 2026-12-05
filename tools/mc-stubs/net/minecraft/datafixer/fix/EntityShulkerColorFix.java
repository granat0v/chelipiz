package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class EntityShulkerColorFix extends ChoiceFix {
	private static byte DEFAULT_PURPLE_COLOR;
	public EntityShulkerColorFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixShulkerColor(Dynamic<?> shulker) { throw new UnsupportedOperationException(); }
	public EntityShulkerColorFix() {}
}
