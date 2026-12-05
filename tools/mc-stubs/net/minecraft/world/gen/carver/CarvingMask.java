package net.minecraft.world.gen.carver;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import java.util.BitSet;
import java.util.stream.Stream;

public class CarvingMask {
	private int bottomY;
	private BitSet mask;
	private CarvingMask.MaskPredicate maskPredicate;
	public CarvingMask(int height, int bottomY) { throw new UnsupportedOperationException(); }
	public CarvingMask(long[] mask, int bottomY) { throw new UnsupportedOperationException(); }
	public void setMaskPredicate(CarvingMask.MaskPredicate maskPredicate) { throw new UnsupportedOperationException(); }
	public void set(int offsetX, int y, int offsetZ) { throw new UnsupportedOperationException(); }
	public boolean get(int offsetX, int y, int offsetZ) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> streamBlockPos(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public long[] getMask() { throw new UnsupportedOperationException(); }
	private int getIndex(int offsetX, int y, int offsetZ) { throw new UnsupportedOperationException(); }
	public interface MaskPredicate {
		boolean test(int offsetX, int y, int offsetZ);
	}
	public CarvingMask() {}
}
