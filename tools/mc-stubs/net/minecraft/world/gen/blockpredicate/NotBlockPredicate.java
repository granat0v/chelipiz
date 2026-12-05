package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.StructureWorldAccess;

class NotBlockPredicate implements BlockPredicate {
	public static MapCodec<NotBlockPredicate> CODEC;
	private BlockPredicate predicate;
	public NotBlockPredicate(BlockPredicate predicate) { throw new UnsupportedOperationException(); }
	public boolean test(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public NotBlockPredicate() {}
}
