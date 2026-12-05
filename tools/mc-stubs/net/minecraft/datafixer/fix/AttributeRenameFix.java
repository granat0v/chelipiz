package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import java.util.function.UnaryOperator;

public class AttributeRenameFix extends DataFix {
	private String name;
	private UnaryOperator<String> renamer;
	public AttributeRenameFix(Schema outputSchema, String name, UnaryOperator<String> renamer) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Typed<?> applyToComponents(Typed<?> typed) { throw new UnsupportedOperationException(); }
	private Typed<?> applyToEntity(Typed<?> typed) { throw new UnsupportedOperationException(); }
	private Dynamic<?> applyToIdField(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> applyToTypeField(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public AttributeRenameFix() {}
}
