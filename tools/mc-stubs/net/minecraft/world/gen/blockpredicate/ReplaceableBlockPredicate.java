package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.Vec3i;

class ReplaceableBlockPredicate extends OffsetPredicate {
	public static MapCodec<ReplaceableBlockPredicate> CODEC;
	public ReplaceableBlockPredicate(Vec3i offset) { throw new UnsupportedOperationException(); }
	protected boolean test(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public ReplaceableBlockPredicate() {}
}
