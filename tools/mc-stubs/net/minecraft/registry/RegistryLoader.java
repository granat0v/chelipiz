package net.minecraft.registry;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.*;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.block.spawner.TrialSpawnerConfig;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.provider.EnchantmentProvider;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.entity.mob.ZombieNautilusVariant;
import net.minecraft.entity.passive.*;
import net.minecraft.item.Instrument;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.message.MessageType;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.registry.tag.TagPacketSerializer;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.structure.StructureSet;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.processor.StructureProcessorType;
import net.minecraft.test.TestEnvironmentDefinition;
import net.minecraft.test.TestInstance;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.world.attribute.timeline.Timeline;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.FlatLevelGeneratorPreset;
import net.minecraft.world.gen.WorldPreset;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.structure.Structure;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RegistryLoader {
	private static Logger LOGGER;
	private static Comparator<RegistryKey<?>> KEY_COMPARATOR;
	private static RegistryEntryInfo EXPERIMENTAL_ENTRY_INFO;
	private static Function<Optional<VersionedIdentifier>, RegistryEntryInfo> RESOURCE_ENTRY_INFO_GETTER;
	public static List<Entry<?>> DYNAMIC_REGISTRIES;
	public static List<Entry<?>> DIMENSION_REGISTRIES;
	public static List<Entry<?>> SYNCED_REGISTRIES;
	public static DynamicRegistryManager.Immutable loadFromResource(ResourceManager resourceManager, List<RegistryWrapper.Impl<?>> registries, List<Entry<?>> entries) { throw new UnsupportedOperationException(); }
	public static DynamicRegistryManager.Immutable loadFromNetwork(Map<RegistryKey<? extends Registry<?>>, ElementsAndTags> data, ResourceFactory factory, List<RegistryWrapper.Impl<?>> registries, List<Entry<?>> entries) { throw new UnsupportedOperationException(); }
	private static DynamicRegistryManager.Immutable load(RegistryLoadable loadable, List<RegistryWrapper.Impl<?>> registries, List<Entry<?>> entries) { throw new UnsupportedOperationException(); }
	private static RegistryOps.RegistryInfoGetter createInfoGetter(List<RegistryWrapper.Impl<?>> registries, List<Loader<?>> additionalRegistries) { throw new UnsupportedOperationException(); }
	private static <T>RegistryOps.RegistryInfo<T> createInfo(MutableRegistry<T> registry) { throw new UnsupportedOperationException(); }
	private static <T>RegistryOps.RegistryInfo<T> createInfo(RegistryWrapper.Impl<T> registry) { throw new UnsupportedOperationException(); }
	private static CrashException writeAndCreateLoadingException(Map<RegistryKey<?>, Exception> exceptions) { throw new UnsupportedOperationException(); }
	private static void writeLoadingError(Map<RegistryKey<?>, Exception> exceptions) { throw new UnsupportedOperationException(); }
	private static CrashException createLoadingException(Map<RegistryKey<?>, Exception> exceptions) { throw new UnsupportedOperationException(); }
	private static <E>void parseAndAdd(MutableRegistry<E> registry, Decoder<E> decoder, RegistryOps<JsonElement> ops, RegistryKey<E> key, Resource resource, RegistryEntryInfo entryInfo) throws IOException { throw new UnsupportedOperationException(); }
	static <E>void loadFromResource(ResourceManager resourceManager, RegistryOps.RegistryInfoGetter infoGetter, MutableRegistry<E> registry, Decoder<E> elementDecoder, Map<RegistryKey<?>, Exception> errors) { throw new UnsupportedOperationException(); }
	static <E>void loadFromNetwork(Map<RegistryKey<? extends Registry<?>>, ElementsAndTags> data, ResourceFactory factory, RegistryOps.RegistryInfoGetter infoGetter, MutableRegistry<E> registry, Decoder<E> decoder, Map<RegistryKey<?>, Exception> loadingErrors) { throw new UnsupportedOperationException(); }
	public record ElementsAndTags(List<SerializableRegistries.SerializedRegistryEntry> elements, TagPacketSerializer.Serialized tags) {
	}
	public record Entry<T>(RegistryKey<? extends Registry<T>> key, Codec<T> elementCodec, boolean requiredNonEmpty) {
		Loader<T> getLoader(Lifecycle lifecycle, Map<RegistryKey<?>, Exception> errors) { throw new UnsupportedOperationException(); }
		public void addToCloner(BiConsumer<RegistryKey<? extends Registry<T>>, Codec<T>> callback) { throw new UnsupportedOperationException(); }
	}
	record Loader<T>(Entry<T> data, MutableRegistry<T> registry, Map<RegistryKey<?>, Exception> loadingErrors) {
		public void loadFromResource(ResourceManager resourceManager, RegistryOps.RegistryInfoGetter infoGetter) { throw new UnsupportedOperationException(); }
		public void loadFromNetwork(Map<RegistryKey<? extends Registry<?>>, ElementsAndTags> networkData, ResourceFactory factory, RegistryOps.RegistryInfoGetter infoGetter) { throw new UnsupportedOperationException(); }
	}
	interface RegistryLoadable {
		void apply(Loader<?> loader, RegistryOps.RegistryInfoGetter infoGetter);
	}
}
