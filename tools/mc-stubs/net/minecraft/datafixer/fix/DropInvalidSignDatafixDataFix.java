package net.minecraft.datafixer.fix;

import com.google.common.collect.Streams;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class DropInvalidSignDatafixDataFix extends DataFix {
	private String blockEntityName;
	public DropInvalidSignDatafixDataFix(Schema outputSchema, String blockEntityName) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> dropInvalidDatafixData(Dynamic<T> signData) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> dropInvalidDatafixDataOnSide(Dynamic<T> textData) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public DropInvalidSignDatafixDataFix() {}
}
