package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ArrowStoredWeaponFix extends DataFix {
	public ArrowStoredWeaponFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Function<Typed<?>, Typed<?>> fixFor(String entityId) { throw new UnsupportedOperationException(); }
	private static <T>Function<Typed<?>, Typed<?>> createEntityFixer(String name, Type<?> type, Type<T> type2) { throw new UnsupportedOperationException(); }
	public ArrowStoredWeaponFix() {}
}
