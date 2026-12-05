package net.minecraft.structure;

import com.google.common.collect.Lists;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class StructurePiecesCollector implements StructurePiecesHolder {
	private List<StructurePiece> pieces;
	public void addPiece(StructurePiece piece) { throw new UnsupportedOperationException(); }
	public StructurePiece getIntersecting(BlockBox box) { throw new UnsupportedOperationException(); }
	public void shift(int y) { throw new UnsupportedOperationException(); }
	public int shiftInto(int topY, int bottomY, Random random, int topPenalty) { throw new UnsupportedOperationException(); }
	public void shiftInto(Random random, int baseY, int topY) { throw new UnsupportedOperationException(); }
	public StructurePiecesList toList() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public BlockBox getBoundingBox() { throw new UnsupportedOperationException(); }
}
