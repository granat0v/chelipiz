package net.minecraft.world.gen.structure;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.structure.OceanMonumentGenerator;
import net.minecraft.structure.StructurePiece;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.structure.StructurePiecesList;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.RandomSeed;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import java.util.Objects;
import java.util.Optional;

public class OceanMonumentStructure extends Structure {
	public static MapCodec<OceanMonumentStructure> CODEC;
	public OceanMonumentStructure(Structure.Config config) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	private static StructurePiece createBasePiece(ChunkPos pos, ChunkRandom random) { throw new UnsupportedOperationException(); }
	private static void addPieces(StructurePiecesCollector collector, Structure.Context context) { throw new UnsupportedOperationException(); }
	public static StructurePiecesList modifyPiecesOnRead(ChunkPos pos, long worldSeed, StructurePiecesList pieces) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public OceanMonumentStructure() {}
}
