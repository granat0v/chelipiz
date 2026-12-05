package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.StructureWorldAccess;

record UnobstructedBlockPredicate(Vec3i offset) implements BlockPredicate {
	public static MapCodec<UnobstructedBlockPredicate> CODEC;
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public boolean test(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
}
