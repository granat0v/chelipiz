package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.Predicate;

public abstract class SimpleItemNbtFix extends ItemNbtFix {
	public SimpleItemNbtFix(Schema schema, String string, Predicate<String> predicate) { throw new UnsupportedOperationException(); }
	protected abstract <T>Dynamic<T> fixNbt(Dynamic<T> dynamic);
	protected final Typed<?> fix(Typed<?> typed) { throw new UnsupportedOperationException(); }
	public SimpleItemNbtFix() {}
}
