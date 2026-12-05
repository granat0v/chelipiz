package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import java.util.Locale;

public class ChoiceTypesFix extends DataFix {
	private String name;
	private TypeReference types;
	public ChoiceTypesFix(Schema outputSchema, String name, TypeReference types) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <K>TypeRewriteRule fixChoiceTypes(TaggedChoiceType<K> inputChoiceType, TaggedChoiceType<?> outputChoiceType) { throw new UnsupportedOperationException(); }
	public ChoiceTypesFix() {}
}
