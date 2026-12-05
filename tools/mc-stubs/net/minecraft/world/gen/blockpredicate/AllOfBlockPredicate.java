package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.StructureWorldAccess;
import java.util.List;

class AllOfBlockPredicate extends CombinedBlockPredicate {
	public static MapCodec<AllOfBlockPredicate> CODEC;
	public AllOfBlockPredicate(List<BlockPredicate> predicates) { throw new UnsupportedOperationException(); }
	public boolean test(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public AllOfBlockPredicate() {}
}
