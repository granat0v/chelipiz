package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Map;

public class RenameVariantsFix extends ChoiceFix {
	private Map<String, String> oldToNewNames;
	public RenameVariantsFix(Schema outputSchema, String name, TypeReference type, String choiceName, Map<String, String> oldToNewNames) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public RenameVariantsFix() {}
}
