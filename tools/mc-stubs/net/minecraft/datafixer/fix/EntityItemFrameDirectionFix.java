package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class EntityItemFrameDirectionFix extends ChoiceFix {
	public EntityItemFrameDirectionFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixDirection(Dynamic<?> itemFrame) { throw new UnsupportedOperationException(); }
	private static byte remapDirection(byte oldDirection) { throw new UnsupportedOperationException(); }
	public EntityItemFrameDirectionFix() {}
}
