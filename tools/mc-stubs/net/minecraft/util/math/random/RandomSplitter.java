package net.minecraft.util.math.random;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public interface RandomSplitter {
	default Random split(BlockPos pos) { throw new UnsupportedOperationException(); }
	default Random split(Identifier seed) { throw new UnsupportedOperationException(); }
	Random split(String seed);
	Random split(long seed);
	Random split(int x, int y, int z);
	void addDebugInfo(StringBuilder info);
}
