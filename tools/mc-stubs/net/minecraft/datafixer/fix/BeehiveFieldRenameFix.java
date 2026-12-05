package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;

public class BeehiveFieldRenameFix extends DataFix {
	public BeehiveFieldRenameFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> removeBeesField(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> renameFields(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public BeehiveFieldRenameFix() {}
}
