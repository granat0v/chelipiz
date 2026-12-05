package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class CopperGolemWeatherStateFix extends ChoiceFix {
	public CopperGolemWeatherStateFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixWeatherState(Dynamic<?> weatherState) { throw new UnsupportedOperationException(); }
	public CopperGolemWeatherStateFix() {}
}
