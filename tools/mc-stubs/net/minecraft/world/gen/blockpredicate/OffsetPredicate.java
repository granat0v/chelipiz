package net.minecraft.world.gen.blockpredicate;

import com.mojang.datafixers.Products.P1;
import com.mojang.serialization.codecs.RecordCodecBuilder.Instance;
import com.mojang.serialization.codecs.RecordCodecBuilder.Mu;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.StructureWorldAccess;

public abstract class OffsetPredicate implements BlockPredicate {
	protected Vec3i offset;
	public OffsetPredicate(Vec3i offset) { throw new UnsupportedOperationException(); }
	protected static <P extends OffsetPredicate>P1<Mu<P>, Vec3i> registerOffsetField(Instance<P> instance) { throw new UnsupportedOperationException(); }
	public final boolean test(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected abstract boolean test(BlockState state);
	public OffsetPredicate() {}
}
