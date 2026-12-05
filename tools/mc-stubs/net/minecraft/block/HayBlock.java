package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class HayBlock extends PillarBlock {
	public static MapCodec<HayBlock> CODEC;
	public MapCodec<HayBlock> getCodec() { throw new UnsupportedOperationException(); }
	public HayBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	public HayBlock() {}
}
