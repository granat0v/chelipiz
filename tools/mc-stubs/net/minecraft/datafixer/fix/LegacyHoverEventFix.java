package net.minecraft.datafixer.fix;

import com.google.gson.JsonElement;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JavaOps;
import com.mojang.serialization.JsonOps;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.Util;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LegacyHoverEventFix extends DataFix {
	public LegacyHoverEventFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <C, H extends Pair<String, ?>>TypeRewriteRule makeRewriteRule(Type<C> type, Type<H> type2) { throw new UnsupportedOperationException(); }
	private <H>H createHoverEventPair(Type<H> type, String string, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static <H>H createShowTextEvent(Type<H> type, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static <H>H createShowEntityOrItemEvent(Type<H> type, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public LegacyHoverEventFix() {}
}
