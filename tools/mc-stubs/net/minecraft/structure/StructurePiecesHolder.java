package net.minecraft.structure;

import net.minecraft.util.math.BlockBox;
public interface StructurePiecesHolder {
	void addPiece(StructurePiece piece);
	StructurePiece getIntersecting(BlockBox box);
}
