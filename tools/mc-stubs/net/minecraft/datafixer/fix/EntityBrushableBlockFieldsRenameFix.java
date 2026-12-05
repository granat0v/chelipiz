package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class EntityBrushableBlockFieldsRenameFix extends ChoiceFix {
	public EntityBrushableBlockFieldsRenameFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> renameFields(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public EntityBrushableBlockFieldsRenameFix() {}
}
