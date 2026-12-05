package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.datafixer.TypeReferences;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.HashMap;

public class StructureSeparationDataFix extends DataFix {
	private static String VILLAGE_STRUCTURE_ID;
	private static String DESERT_PYRAMID_STRUCTURE_ID;
	private static String IGLOO_STRUCTURE_ID;
	private static String JUNGLE_PYRAMID_STRUCTURE_ID;
	private static String SWAMP_HUT_STRUCTURE_ID;
	private static String PILLAGER_OUTPOST_STRUCTURE_ID;
	private static String END_CITY_STRUCTURE_ID;
	private static String MANSION_STRUCTURE_ID;
	private static String MONUMENT_STRUCTURE_ID;
	private static ImmutableMap<String, StructureSeparationDataFix.Information> STRUCTURE_SPACING;
	public StructureSeparationDataFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> createGeneratorSettings(long seed, DynamicLike<T> worldGenSettingsDynamic, Dynamic<T> settingsDynamic, Dynamic<T> biomeSourceDynamic) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> createBiomeSource(Dynamic<T> worldGenSettingsDynamic, long seed, boolean legacyBiomeInitLayer, boolean largeBiomes) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateWorldGenSettings(Dynamic<T> worldGenSettingsDynamic) { throw new UnsupportedOperationException(); }
	protected static <T>Dynamic<T> createDefaultOverworldGeneratorSettings(Dynamic<T> worldGenSettingsDynamic, long seed) { throw new UnsupportedOperationException(); }
	protected static <T>T createDimensionSettings(Dynamic<T> worldGenSettingsDynamic, long seed, Dynamic<T> generatorSettingsDynamic, boolean caves) { throw new UnsupportedOperationException(); }
	private static <T>Map<Dynamic<T>, Dynamic<T>> createFlatWorldStructureSettings(DynamicOps<T> worldGenSettingsDynamicOps, OptionalDynamic<T> generatorOptionsDynamic) { throw new UnsupportedOperationException(); }
	private static int parseInt(String string, int defaultValue) { throw new UnsupportedOperationException(); }
	private static int parseInt(String string, int defaultValue, int minValue) { throw new UnsupportedOperationException(); }
	private static void insertStructureSettings(Map<String, StructureSeparationDataFix.Information> map, String structureId, String spacingStr, int minSpacing) { throw new UnsupportedOperationException(); }
	static final class Information {
		public static Codec<StructureSeparationDataFix.Information> CODEC;
		public int spacing;
		public int separation;
		public int salt;
		public Information(int spacing, int separation, int salt) { throw new UnsupportedOperationException(); }
		public <T>Dynamic<T> toDynamic(DynamicOps<T> dynamicOps) { throw new UnsupportedOperationException(); }
		public Information() {}
	}
	public StructureSeparationDataFix() {}
}
