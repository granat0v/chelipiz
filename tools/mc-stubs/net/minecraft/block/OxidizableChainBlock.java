package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class OxidizableChainBlock extends ChainBlock implements Oxidizable {
	public static MapCodec<OxidizableChainBlock> CODEC;
	private Oxidizable.OxidationLevel oxidationLevel;
	public MapCodec<OxidizableChainBlock> getCodec() { throw new UnsupportedOperationException(); }
	public OxidizableChainBlock(Oxidizable.OxidationLevel oxidationLevel, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	public Oxidizable.OxidationLevel getDegradationLevel() { throw new UnsupportedOperationException(); }
	public OxidizableChainBlock() {}
}
