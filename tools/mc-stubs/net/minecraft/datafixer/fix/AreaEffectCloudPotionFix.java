package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class AreaEffectCloudPotionFix extends ChoiceFix {
	public AreaEffectCloudPotionFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> update(Dynamic<T> cloud) { throw new UnsupportedOperationException(); }
	public AreaEffectCloudPotionFix() {}
}
