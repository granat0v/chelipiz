package net.minecraft.datafixer.fix;

import com.google.gson.JsonElement;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.Util;
import org.slf4j.Logger;

public class UnflattenTextComponentFix extends DataFix {
	private static Logger LOGGER;
	public UnflattenTextComponentFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>TypeRewriteRule createRewriteRule(Type<Pair<String, String>> type, Type<T> type2) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> parseJsonToDynamic(DynamicOps<T> dynamicOps, String string) { throw new UnsupportedOperationException(); }
	public UnflattenTextComponentFix() {}
}
