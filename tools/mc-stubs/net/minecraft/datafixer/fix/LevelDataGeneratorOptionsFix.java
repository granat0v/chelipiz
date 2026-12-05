package net.minecraft.datafixer.fix;

import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;

public class LevelDataGeneratorOptionsFix extends DataFix {
	static Map<String, String> NUMERICAL_IDS_TO_BIOME_IDS;
	public static String GENERATOR_OPTIONS_KEY;
	public LevelDataGeneratorOptionsFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixGeneratorOptions(String generatorOptions, DynamicOps<T> levelDynamicOps) { throw new UnsupportedOperationException(); }
	private static Pair<Integer, String> parseFlatLayer(String layer) { throw new UnsupportedOperationException(); }
	private static List<Pair<Integer, String>> parseFlatLayers(String layers) { throw new UnsupportedOperationException(); }
	public LevelDataGeneratorOptionsFix() {}
}
