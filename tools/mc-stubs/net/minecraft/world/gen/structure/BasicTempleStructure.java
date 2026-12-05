package net.minecraft.world.gen.structure;

import net.minecraft.structure.StructurePiece;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.world.Heightmap;
import java.util.Optional;

public abstract class BasicTempleStructure extends Structure {
	private BasicTempleStructure.Constructor constructor;
	private int width;
	private int height;
	public BasicTempleStructure(BasicTempleStructure.Constructor constructor, int width, int height, Structure.Config config) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	private void addPieces(StructurePiecesCollector collector, Structure.Context context) { throw new UnsupportedOperationException(); }
	protected interface Constructor {
		StructurePiece construct(ChunkRandom random, int startX, int startZ);
	}
	public BasicTempleStructure() {}
}
