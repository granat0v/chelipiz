package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import net.minecraft.datafixer.TypeReferences;
import java.util.function.UnaryOperator;

public class RenameBlockEntityFix extends DataFix {
	private String name;
	private UnaryOperator<String> renamer;
	public RenameBlockEntityFix(Schema outputSchema, String name, UnaryOperator<String> renamer) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static DataFix create(Schema outputSchema, String name, UnaryOperator<String> renamer) { throw new UnsupportedOperationException(); }
	public RenameBlockEntityFix() {}
}
