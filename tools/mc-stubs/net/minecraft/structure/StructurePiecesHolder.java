package net.minecraft.structure;

import net.minecraft.util.math.BlockBox;
import org.jspecify.annotations.Nullable;

public interface StructurePiecesHolder {
	void addPiece(StructurePiece piece);
	StructurePiece getIntersecting(BlockBox box);
}
