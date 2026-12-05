package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.Function;

abstract class CombinedBlockPredicate implements BlockPredicate {
	protected List<BlockPredicate> predicates;
	public CombinedBlockPredicate(List<BlockPredicate> predicates) { throw new UnsupportedOperationException(); }
	public static <T extends CombinedBlockPredicate>MapCodec<T> buildCodec(Function<List<BlockPredicate>, T> combiner) { throw new UnsupportedOperationException(); }
	public CombinedBlockPredicate() {}
}
