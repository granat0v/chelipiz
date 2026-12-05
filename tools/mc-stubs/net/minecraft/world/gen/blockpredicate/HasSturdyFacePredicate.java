package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.StructureWorldAccess;

public class HasSturdyFacePredicate implements BlockPredicate {
	public static MapCodec<HasSturdyFacePredicate> CODEC;
	private Vec3i offset;
	private Direction face;
	public HasSturdyFacePredicate(Vec3i offset, Direction face) { throw new UnsupportedOperationException(); }
	public boolean test(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public HasSturdyFacePredicate() {}
}
