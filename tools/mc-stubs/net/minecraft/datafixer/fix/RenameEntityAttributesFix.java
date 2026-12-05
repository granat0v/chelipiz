package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.function.UnaryOperator;

public class RenameEntityAttributesFix extends DataFix {
	private String description;
	private UnaryOperator<String> renames;
	public RenameEntityAttributesFix(Schema outputSchema, String description, UnaryOperator<String> renames) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> updateAttributeName(Dynamic<?> attributeNameDynamic) { throw new UnsupportedOperationException(); }
	private Typed<?> updateAttributeModifiers(Typed<?> tagTyped) { throw new UnsupportedOperationException(); }
	private Typed<?> updateEntityAttributes(Typed<?> entityTyped) { throw new UnsupportedOperationException(); }
	public RenameEntityAttributesFix() {}
}
