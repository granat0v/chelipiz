package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.function.Function;

public class AdvancementRenameFix extends DataFix {
	private String name;
	private Function<String, String> renamer;
	public AdvancementRenameFix(Schema outputSchema, boolean changesType, String name, Function<String, String> renamer) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public AdvancementRenameFix() {}
}
