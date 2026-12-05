package net.minecraft.datafixer.fix;

import com.google.common.base.Splitter;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItemStackComponentizationFix extends DataFix {
	private static int HIDE_ENCHANTMENTS_FLAG;
	private static int HIDE_MODIFIERS_FLAG;
	private static int HIDE_UNBREAKABLE_FLAG;
	private static int HIDE_CAN_DESTROY_FLAG;
	private static int HIDE_CAN_PLACE_FLAG;
	private static int HIDE_ADDITIONAL_FLAG;
	private static int HIDE_DYED_FLAG;
	private static int HIDE_UPGRADE_FLAG;
	private static int MAX_USERNAME_LENGTH;
	private static int MAX_USERNAME_CHAR_CODE;
	private static char BLOCK_STATE_OPEN_BRACKET;
	private static char BLOCK_STATE_CLOSE_BRACKET;
	private static char NBT_OPEN_BRACE;
	private static char NBT_CLOSE_BRACE;
	private static char PROPERTY_EQUALS;
	private static Set<String> POTION_ITEM_IDS;
	private static Set<String> ENTITY_BUCKET_ITEM_IDS;
	private static List<String> RELEVANT_ENTITY_NBT_KEYS;
	private static Set<String> BOOLEAN_BLOCK_STATE_PROPERTIES;
	private static Splitter COMMA_SPLITTER;
	public ItemStackComponentizationFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private static void fixStack(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixBlockStateTag(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixDisplay(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic, int hideFlags) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixBlockEntityData(ItemStackComponentizationFix.StackData data, Dynamic<T> dynamic, String blockEntityId) { throw new UnsupportedOperationException(); }
	private static void fixEnchantments(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic, String nbtKey, String componentId, boolean hideInTooltip) { throw new UnsupportedOperationException(); }
	private static Optional<Pair<String, Integer>> getEnchantmentAndLevelPair(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static void fixAdventureModePredicates(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic, int hideFlags) { throw new UnsupportedOperationException(); }
	private static void fixBlockPredicateList(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic, String nbtKey, String componentId, boolean hideInTooltip) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> createBlockPredicateListDynamic(Dynamic<?> dynamic, String listAsString) { throw new UnsupportedOperationException(); }
	private static void fixAttributeModifiers(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic, int hideFlags) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixAttributeModifier(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Pair<Dynamic<?>, Dynamic<?>> fixMapDecorations(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static String getMapDecorationName(int index) { throw new UnsupportedOperationException(); }
	private static void fixPotionContents(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static void fixWritableBookContent(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static void fixWrittenBookContent(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixBookPages(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> createFilterableTextDynamic(Dynamic<?> dynamic, String unfiltered, Optional<String> filtered) { throw new UnsupportedOperationException(); }
	private static void fixBucketEntityData(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static void fixLodestoneTarget(ItemStackComponentizationFix.StackData data, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static void fixExplosion(ItemStackComponentizationFix.StackData data) { throw new UnsupportedOperationException(); }
	private static void fixFireworks(ItemStackComponentizationFix.StackData data) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixExplosion(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public static Dynamic<?> createProfileDynamic(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static boolean isValidUsername(String username) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> createPropertiesDynamic(OptionalDynamic<?> propertiesDynamic) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	static class StackData {
		private String itemId;
		private int count;
		private Dynamic<?> components;
		private Dynamic<?> leftoverNbt;
		public Dynamic<?> nbt;
		public StackData(String itemId, int count, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
		public static Optional<ItemStackComponentizationFix.StackData> fromDynamic(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
		public OptionalDynamic<?> getAndRemove(String key) { throw new UnsupportedOperationException(); }
		public void setComponent(String key, Dynamic<?> value) { throw new UnsupportedOperationException(); }
		public void setComponent(String key, OptionalDynamic<?> optionalValue) { throw new UnsupportedOperationException(); }
		public Dynamic<?> moveToComponent(String nbtKey, Dynamic<?> components, String componentId) { throw new UnsupportedOperationException(); }
		public void moveToComponent(String nbtKey, String componentId, Dynamic<?> defaultValue) { throw new UnsupportedOperationException(); }
		public void moveToComponent(String nbtKey, String componentId) { throw new UnsupportedOperationException(); }
		public void applyFixer(String nbtKey, boolean removeIfEmpty, UnaryOperator<Dynamic<?>> fixer) { throw new UnsupportedOperationException(); }
		public Dynamic<?> buildResult() { throw new UnsupportedOperationException(); }
		private static <T>Dynamic<T> mergeLeftoverNbt(Dynamic<T> data, Dynamic<?> leftoverNbt) { throw new UnsupportedOperationException(); }
		public boolean itemEquals(String itemId) { throw new UnsupportedOperationException(); }
		public boolean itemMatches(Set<String> itemIds) { throw new UnsupportedOperationException(); }
		public boolean itemContains(String componentId) { throw new UnsupportedOperationException(); }
		public StackData() {}
	}
	public ItemStackComponentizationFix() {}
}
