package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class PlayerHeadBlockProfileFix extends ChoiceFix {
	public PlayerHeadBlockProfileFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixProfile(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public PlayerHeadBlockProfileFix() {}
}
