package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class TextComponentHoverAndClickEventFix extends DataFix {
	public TextComponentHoverAndClickEventFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <C1, C2, H extends Pair<String, ?>>TypeRewriteRule buildRewriteRule(Type<C1> type, Type<C2> type2, Type<H> type3) { throw new UnsupportedOperationException(); }
	private <A, B>TypeRewriteRule buildTextComponentRule(Type<A> inputType, Type<B> outputType, Type<B> mappedType) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> renameEventFields(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> copyFields(Dynamic<?> dynamic, Dynamic<?> dynamic2, String... strings) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixHoverEvent(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixClickEvent(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private static Integer parsePageNumber(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static boolean isValidUrl(String string) { throw new UnsupportedOperationException(); }
	private static boolean isValidCommand(String string) { throw new UnsupportedOperationException(); }
	public TextComponentHoverAndClickEventFix() {}
}
