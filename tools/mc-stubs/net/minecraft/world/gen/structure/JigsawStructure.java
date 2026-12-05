package net.minecraft.world.gen.structure;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureLiquidSettings;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.pool.StructurePoolBasedGenerator;
import net.minecraft.structure.pool.alias.StructurePoolAliasBinding;
import net.minecraft.structure.pool.alias.StructurePoolAliasLookup;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.heightprovider.HeightProvider;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public final class JigsawStructure extends Structure {
	public static DimensionPadding DEFAULT_DIMENSION_PADDING;
	public static StructureLiquidSettings DEFAULT_LIQUID_SETTINGS;
	public static int MAX_SIZE;
	public static int DEFAULT_MAX_DISTANCE_FROM_CENTER;
	public static int MAX_GENERATION_DEPTH;
	public static MapCodec<JigsawStructure> CODEC;
	private RegistryEntry<StructurePool> startPool;
	private Optional<Identifier> startJigsawName;
	private int size;
	private HeightProvider startHeight;
	private boolean useExpansionHack;
	private Optional<Heightmap.Type> projectStartToHeightmap;
	private JigsawStructure.MaxDistanceFromCenter maxDistanceFromCenter;
	private List<StructurePoolAliasBinding> poolAliasBindings;
	private DimensionPadding dimensionPadding;
	private StructureLiquidSettings liquidSettings;
	private static DataResult<JigsawStructure> validate(JigsawStructure structure) { throw new UnsupportedOperationException(); }
	public JigsawStructure(Structure.Config config, RegistryEntry<StructurePool> startPool, Optional<Identifier> startJigsawName, int size, HeightProvider startHeight, boolean useExpansionHack, Optional<Heightmap.Type> projectStartToHeightmap, JigsawStructure.MaxDistanceFromCenter maxDistanceFromCenter, List<StructurePoolAliasBinding> poolAliasBindings, DimensionPadding dimensionPadding, StructureLiquidSettings liquidSettings) { throw new UnsupportedOperationException(); }
	public JigsawStructure(Structure.Config config, RegistryEntry<StructurePool> startPool, int size, HeightProvider startHeight, boolean useExpansionHack, Heightmap.Type projectStartToHeightmap) { throw new UnsupportedOperationException(); }
	public JigsawStructure(Structure.Config config, RegistryEntry<StructurePool> startPool, int size, HeightProvider startHeight, boolean useExpansionHack) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public RegistryEntry<StructurePool> getStartPool() { throw new UnsupportedOperationException(); }
	public List<StructurePoolAliasBinding> getPoolAliasBindings() { throw new UnsupportedOperationException(); }
	public record MaxDistanceFromCenter(int horizontal, int vertical) {
		private static Codec<Integer> DISTANCE_CODEC;
		private static Codec<JigsawStructure.MaxDistanceFromCenter> EXPANDED_CODEC;
		public static Codec<JigsawStructure.MaxDistanceFromCenter> CODEC;
	}
	public JigsawStructure() {}
}
