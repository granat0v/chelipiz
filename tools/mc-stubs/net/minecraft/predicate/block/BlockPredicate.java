package net.minecraft.predicate.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class BlockPredicate implements Predicate<BlockState> {
	private Block block;
	public BlockPredicate(Block block) { throw new UnsupportedOperationException(); }
	public static BlockPredicate make(Block block) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState blockState) { throw new UnsupportedOperationException(); }
	public BlockPredicate() {}
}
