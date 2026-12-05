package net.minecraft.world.gen.structure;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.EntityType;
import net.minecraft.structure.NetherFortressGenerator;
import net.minecraft.structure.StructurePiece;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.biome.SpawnSettings;
import java.util.List;
import java.util.Optional;

public class NetherFortressStructure extends Structure {
	public static Pool<SpawnSettings.SpawnEntry> MONSTER_SPAWNS;
	public static MapCodec<NetherFortressStructure> CODEC;
	public NetherFortressStructure(Structure.Config config) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	private static void addPieces(StructurePiecesCollector collector, Structure.Context context) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public NetherFortressStructure() {}
}
