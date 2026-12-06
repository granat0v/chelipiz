package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.datafixer.TypeReferences;
import java.util.stream.Collectors;

public class OptionsKeyLwjgl3Fix extends DataFix {
	public static String KEY_UNKNOWN;
	private static Int2ObjectMap<String> NUMERICAL_KEY_IDS_TO_KEY_NAMES;
	public OptionsKeyLwjgl3Fix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Int2ObjectMap<String> buildNumericalKeyIdsToKeyNamesMap() { throw new UnsupportedOperationException(); }
	public OptionsKeyLwjgl3Fix() {}
}
