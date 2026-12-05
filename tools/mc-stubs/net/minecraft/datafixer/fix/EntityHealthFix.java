package net.minecraft.datafixer.fix;

import com.google.common.collect.Sets;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;
import java.util.Set;

public class EntityHealthFix extends DataFix {
	private static Set<String> ENTITIES;
	public EntityHealthFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixHealth(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public EntityHealthFix() {}
}
