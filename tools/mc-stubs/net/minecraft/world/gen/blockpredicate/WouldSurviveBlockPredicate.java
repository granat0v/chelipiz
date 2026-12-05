package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.StructureWorldAccess;

public class WouldSurviveBlockPredicate implements BlockPredicate {
	public static MapCodec<WouldSurviveBlockPredicate> CODEC;
	private Vec3i offset;
	private BlockState state;
	public WouldSurviveBlockPredicate(Vec3i offset, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean test(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public WouldSurviveBlockPredicate() {}
}
