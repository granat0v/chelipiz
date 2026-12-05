package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;

public class EntityShulkerRotationFix extends ChoiceFix {
	public EntityShulkerRotationFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixRotation(Dynamic<?> shulker) { throw new UnsupportedOperationException(); }
	public EntityShulkerRotationFix() {}
}
