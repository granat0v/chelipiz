package net.minecraft.test;

import net.minecraft.util.math.BlockPos;
import java.util.stream.Stream;

public interface TestInstanceBlockFinder {
	Stream<BlockPos> findTestPos();
}
