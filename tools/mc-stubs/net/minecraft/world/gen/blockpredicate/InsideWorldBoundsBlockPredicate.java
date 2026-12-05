package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.StructureWorldAccess;

public class InsideWorldBoundsBlockPredicate implements BlockPredicate {
	public static MapCodec<InsideWorldBoundsBlockPredicate> CODEC;
	private Vec3i offset;
	public InsideWorldBoundsBlockPredicate(Vec3i offset) { throw new UnsupportedOperationException(); }
	public boolean test(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public InsideWorldBoundsBlockPredicate() {}
}
