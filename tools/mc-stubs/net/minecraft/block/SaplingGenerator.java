package net.minecraft.block;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.TreeConfiguredFeatures;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;

public final class SaplingGenerator {
	private static Map<String, SaplingGenerator> GENERATORS;
	public static Codec<SaplingGenerator> CODEC;
	public static SaplingGenerator OAK;
	public static SaplingGenerator SPRUCE;
	public static SaplingGenerator MANGROVE;
	public static SaplingGenerator AZALEA;
	public static SaplingGenerator BIRCH;
	public static SaplingGenerator JUNGLE;
	public static SaplingGenerator ACACIA;
	public static SaplingGenerator CHERRY;
	public static SaplingGenerator DARK_OAK;
	public static SaplingGenerator PALE_OAK;
	private String id;
	private float rareChance;
	private Optional<RegistryKey<ConfiguredFeature<?, ?>>> megaVariant;
	private Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareMegaVariant;
	private Optional<RegistryKey<ConfiguredFeature<?, ?>>> regularVariant;
	private Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareRegularVariant;
	private Optional<RegistryKey<ConfiguredFeature<?, ?>>> beesVariant;
	private Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareBeesVariant;
	public SaplingGenerator(String id, Optional<RegistryKey<ConfiguredFeature<?, ?>>> megaVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> regularVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> beesVariant) { throw new UnsupportedOperationException(); }
	public SaplingGenerator(String id, float rareChance, Optional<RegistryKey<ConfiguredFeature<?, ?>>> megaVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareMegaVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> regularVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareRegularVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> beesVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareBeesVariant) { throw new UnsupportedOperationException(); }
	private RegistryKey<ConfiguredFeature<?, ?>> getSmallTreeFeature(Random random, boolean flowersNearby) { throw new UnsupportedOperationException(); }
	private RegistryKey<ConfiguredFeature<?, ?>> getMegaTreeFeature(Random random) { throw new UnsupportedOperationException(); }
	public boolean generate(ServerWorld world, ChunkGenerator chunkGenerator, BlockPos pos, BlockState state, Random random) { throw new UnsupportedOperationException(); }
	private static boolean canGenerateLargeTree(BlockState state, BlockView world, BlockPos pos, int x, int z) { throw new UnsupportedOperationException(); }
	private boolean areFlowersNearby(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public SaplingGenerator() {}
}
