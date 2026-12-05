package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.UnaryOperator;

public class TooltipDisplayComponentFix extends DataFix {
	private static List<String> HIDE_ADDITIONAL_TOOLTIP_COMPONENTS;
	public TooltipDisplayComponentFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Typed<?> fix(Typed<?> typed, OpticFinder<?> canPlaceOnOpticFinder, OpticFinder<?> canBreakOpticFinder, Type<?> canPlaceOnType, Type<?> canBreakType) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixComponent(Dynamic<?> dynamic, String id, Set<String> toHide) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixAndInlineComponent(Dynamic<?> dynamic, String id, String toInline, Set<String> toHide) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixComponent(Dynamic<?> dynamic, String id, Set<String> toHide, UnaryOperator<Dynamic<?>> fixer) { throw new UnsupportedOperationException(); }
	private static Typed<?> fixAdventureModePredicate(Typed<?> typed, OpticFinder<?> opticFinder, Type<?> type, String id, Set<String> toHide) { throw new UnsupportedOperationException(); }
	public TooltipDisplayComponentFix() {}
}
