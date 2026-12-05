package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import net.minecraft.datafixer.TypeReferences;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.LongStream;
import java.util.HashMap;

public class StructuresToConfiguredStructuresFix extends DataFix {
	private static Logger LOGGER;
	private static Map<String, StructuresToConfiguredStructuresFix.Mapping> STRUCTURE_TO_CONFIGURED_STRUCTURES_MAPPING;
	public StructuresToConfiguredStructuresFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixChunk(Dynamic<?> chunkDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixStructureStarts(Dynamic<?> startsDynamic, Dynamic<?> chunkDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixStructureReferences(Dynamic<?> referencesDynamic, Dynamic<?> chunkDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> mapStructureToConfiguredStructure(Dynamic<?> structureIdDynamic, Dynamic<?> chunkDynamic) { throw new UnsupportedOperationException(); }
	private Optional<String> getBiomeRepresentativeStructure(Dynamic<?> chunkDynamic, StructuresToConfiguredStructuresFix.Mapping mappingForStructure) { throw new UnsupportedOperationException(); }
	record Mapping(Map<String, String> biomeMapping, String fallback) {
		public static StructuresToConfiguredStructuresFix.Mapping create(String mapping) { throw new UnsupportedOperationException(); }
		public static StructuresToConfiguredStructuresFix.Mapping create(Map<List<String>, String> biomeMapping, String fallback) { throw new UnsupportedOperationException(); }
		private static Map<String, String> flattenBiomeMapping(Map<List<String>, String> biomeMapping) { throw new UnsupportedOperationException(); }
	}
	public StructuresToConfiguredStructuresFix() {}
}
