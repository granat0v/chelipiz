package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Map;
import java.util.function.Function;

public class RenameEnchantmentFix extends DataFix {
	public String name;
	public Map<String, String> oldToNewIds;
	public RenameEnchantmentFix(Schema outputSchema, String name, Map<String, String> oldToNewIds) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixIds(Dynamic<?> itemTagDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixIds(Dynamic<?> itemTagDynamic, String enchantmentsKey) { throw new UnsupportedOperationException(); }
	public RenameEnchantmentFix() {}
}
