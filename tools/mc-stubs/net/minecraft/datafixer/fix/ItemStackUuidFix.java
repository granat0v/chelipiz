package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;

public class ItemStackUuidFix extends AbstractUuidFix {
	public ItemStackUuidFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixAttributeModifiers(Dynamic<?> tagDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixSkullOwner(Dynamic<?> tagDynamic) { throw new UnsupportedOperationException(); }
	public ItemStackUuidFix() {}
}
