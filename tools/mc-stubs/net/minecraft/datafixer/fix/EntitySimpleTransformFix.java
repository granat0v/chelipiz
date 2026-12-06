package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;

public abstract class EntitySimpleTransformFix extends EntityTransformFix {
	public EntitySimpleTransformFix(String string, Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) { throw new UnsupportedOperationException(); }
	protected abstract Pair<String, Dynamic<?>> transform(String choice, Dynamic<?> entityDynamic);
	public EntitySimpleTransformFix() {}
}
