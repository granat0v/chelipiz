package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Map;

public class StatsRenameFix extends DataFix {
	private String name;
	private Map<String, String> replacements;
	public StatsRenameFix(Schema outputSchema, String name, Map<String, String> replacements) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private TypeRewriteRule renameObjectives() { throw new UnsupportedOperationException(); }
	private TypeRewriteRule renameStats() { throw new UnsupportedOperationException(); }
	public StatsRenameFix() {}
}
