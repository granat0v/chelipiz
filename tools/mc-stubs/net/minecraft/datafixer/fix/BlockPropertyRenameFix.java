package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Optional;

public abstract class BlockPropertyRenameFix extends DataFix {
	private String name;
	public BlockPropertyRenameFix(Schema outputSchema, String name) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fix(Dynamic<?> blockState) { throw new UnsupportedOperationException(); }
	protected abstract boolean shouldFix(String id);
	protected abstract <T>Dynamic<T> fix(String id, Dynamic<T> properties);
	public BlockPropertyRenameFix() {}
}
