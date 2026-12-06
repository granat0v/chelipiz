package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public abstract class ItemNbtFix extends DataFix {
	private String name;
	private Predicate<String> itemIdPredicate;
	public ItemNbtFix(Schema outputSchema, String name, Predicate<String> itemIdPredicate) { throw new UnsupportedOperationException(); }
	public final TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static UnaryOperator<Typed<?>> fixNbt(Type<?> itemStackType, Predicate<String> itemIdPredicate, UnaryOperator<Typed<?>> nbtFixer) { throw new UnsupportedOperationException(); }
	protected abstract Typed<?> fix(Typed<?> typed);
	public ItemNbtFix() {}
}
