package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;

public class BlockEntityIdFix extends DataFix {
	public static Map<String, String> RENAMED_BLOCK_ENTITIES;
	public BlockEntityIdFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public BlockEntityIdFix() {}
}
