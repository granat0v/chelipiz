package net.minecraft.structure.pool;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.structure.processor.GravityStructureProcessor;
import net.minecraft.structure.processor.StructureProcessor;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import org.apache.commons.lang3.mutable.MutableObject;
import java.util.List;
import java.util.function.Function;

public class StructurePool {
	private static int UNSET_HIGHEST_Y;
	private static MutableObject<Codec<RegistryEntry<StructurePool>>> FALLBACK_CODEC_REF;
	public static Codec<StructurePool> CODEC;
	public static Codec<RegistryEntry<StructurePool>> REGISTRY_CODEC;
	private List<Pair<StructurePoolElement, Integer>> elementWeights;
	private ObjectArrayList<StructurePoolElement> elements;
	private RegistryEntry<StructurePool> fallback;
	private int highestY;
	public StructurePool(RegistryEntry<StructurePool> fallback, List<Pair<StructurePoolElement, Integer>> elementWeights) { throw new UnsupportedOperationException(); }
	public StructurePool(RegistryEntry<StructurePool> fallback, List<Pair<Function<StructurePool.Projection, ? extends StructurePoolElement>, Integer>> elementGetters, StructurePool.Projection projection) { throw new UnsupportedOperationException(); }
	public int getHighestY(StructureTemplateManager structureTemplateManager) { throw new UnsupportedOperationException(); }
	public List<Pair<StructurePoolElement, Integer>> getElementWeights() { throw new UnsupportedOperationException(); }
	public RegistryEntry<StructurePool> getFallback() { throw new UnsupportedOperationException(); }
	public StructurePoolElement getRandomElement(Random random) { throw new UnsupportedOperationException(); }
	public List<StructurePoolElement> getElementIndicesInRandomOrder(Random random) { throw new UnsupportedOperationException(); }
	public int getElementCount() { throw new UnsupportedOperationException(); }
	public enum Projection implements StringIdentifiable {
		TERRAIN_MATCHING, RIGID;
		Projection() {}
		public static StringIdentifiable.EnumCodec<StructurePool.Projection> CODEC;
		private String id;
		private ImmutableList<StructureProcessor> processors;
		Projection(String id, ImmutableList<StructureProcessor> processors) { throw new UnsupportedOperationException(); }
		public String getId() { throw new UnsupportedOperationException(); }
		public static StructurePool.Projection getById(String id) { throw new UnsupportedOperationException(); }
		public ImmutableList<StructureProcessor> getProcessors() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public StructurePool() {}
}
