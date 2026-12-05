package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.function.Function;

public class ProjectileItemTypeFix extends DataFix {
	private static String EMPTY_ID;
	public ProjectileItemTypeFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Function<Typed<?>, Typed<?>> createFixApplier(String id, ProjectileItemTypeFix.Fixer<?> fixer) { throw new UnsupportedOperationException(); }
	private static <T>Function<Typed<?>, Typed<?>> createFixApplier(String id, ProjectileItemTypeFix.Fixer<?> fixer, Type<?> inputType, Type<T> outputType) { throw new UnsupportedOperationException(); }
	private static <T>Typed<T> fixArrow(Typed<?> typed, Type<T> type) { throw new UnsupportedOperationException(); }
	private static String getArrowId(Dynamic<?> arrowData) { throw new UnsupportedOperationException(); }
	private static <T>Typed<T> fixSpectralArrow(Typed<?> typed, Type<T> type) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> createStack(Dynamic<?> projectileData, String id) { throw new UnsupportedOperationException(); }
	private static <T>Typed<T> fixTrident(Typed<?> typed, Type<T> type) { throw new UnsupportedOperationException(); }
	interface Fixer<F> {
		Typed<F> fix(Typed<?> typed, Type<F> type);
	}
	public ProjectileItemTypeFix() {}
}
