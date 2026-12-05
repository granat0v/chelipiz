package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;
import java.util.UUID;

public class EntityStringUuidFix extends DataFix {
	public EntityStringUuidFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> migrateUuid(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public EntityStringUuidFix() {}
}
