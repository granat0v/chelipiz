package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;

public class EntityIdFix extends DataFix {
	private static Map<String, String> RENAMED_ENTITIES;
	public EntityIdFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public EntityIdFix() {}
}
