package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class OxidizableSlabBlock extends SlabBlock implements Oxidizable {
	public static MapCodec<OxidizableSlabBlock> CODEC;
	private Oxidizable.OxidationLevel oxidationLevel;
	public MapCodec<OxidizableSlabBlock> getCodec() { throw new UnsupportedOperationException(); }
	public OxidizableSlabBlock(Oxidizable.OxidationLevel oxidationLevel, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	public Oxidizable.OxidationLevel getDegradationLevel() { throw new UnsupportedOperationException(); }
	public OxidizableSlabBlock() {}
}
