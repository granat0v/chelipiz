package net.minecraft.world.gen.structure;

import com.mojang.serialization.MapCodec;
import net.minecraft.structure.BuriedTreasureGenerator;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import java.util.Optional;

public class BuriedTreasureStructure extends Structure {
	public static MapCodec<BuriedTreasureStructure> CODEC;
	public BuriedTreasureStructure(Structure.Config config) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	private static void addPieces(StructurePiecesCollector collector, Structure.Context context) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public BuriedTreasureStructure() {}
}
