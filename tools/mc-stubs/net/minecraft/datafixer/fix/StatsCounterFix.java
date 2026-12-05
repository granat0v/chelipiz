package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.Schema1451v6;
import net.minecraft.util.Util;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.HashMap;

public class StatsCounterFix extends DataFix {
	private static Set<String> SKIPPED_STATS;
	private static Set<String> REMOVED_STATS;
	private static Map<String, String> RENAMED_GENERAL_STATS;
	private static String OLD_MINE_BLOCK_ID;
	private static String NEW_MINE_BLOCK_ID;
	private static Map<String, String> RENAMED_ITEM_STATS;
	private static Map<String, String> RENAMED_ENTITY_STATS;
	private static Map<String, String> RENAMED_ENTITIES;
	private static String CUSTOM;
	public StatsCounterFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	private static StatsCounterFix.Stat rename(String oldKey) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private TypeRewriteRule makeFirstRoundRule() { throw new UnsupportedOperationException(); }
	private TypeRewriteRule makeSecondRoundRule() { throw new UnsupportedOperationException(); }
	private static String getItem(String id) { throw new UnsupportedOperationException(); }
	private static String getBlock(String id) { throw new UnsupportedOperationException(); }
	record Stat(String type, String typeKey) {
	}
	public StatsCounterFix() {}
}
