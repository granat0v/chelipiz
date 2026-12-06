package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;

public class ItemIdFix extends DataFix {
	private static Int2ObjectMap<String> NUMERICAL_ID_TO_STRING_ID_MAP;
	public ItemIdFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public static String fromId(int id) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Int2ObjectMap<String> buildNumericalIdToStringIdMap() { throw new UnsupportedOperationException(); }
	public ItemIdFix() {}
}
