package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class TippedArrowPotionToItemFix extends ChoiceWriteReadFix {
	public TippedArrowPotionToItemFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> transform(Dynamic<T> data) { throw new UnsupportedOperationException(); }
	public TippedArrowPotionToItemFix() {}
}
