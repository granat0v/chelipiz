package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.function.UnaryOperator;

public class AdvancementCriteriaRenameFix extends DataFix {
	private String description;
	private String advancementId;
	private UnaryOperator<String> renamer;
	public AdvancementCriteriaRenameFix(Schema outputSchema, String description, String advancementId, UnaryOperator<String> renamer) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> renameAdvancementCriteria(Dynamic<?> advancements) { throw new UnsupportedOperationException(); }
	public AdvancementCriteriaRenameFix() {}
}
