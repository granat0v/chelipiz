package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import java.util.function.ToIntFunction;

public class GlowLichenBlock extends MultifaceGrowthBlock implements Fertilizable {
	public static MapCodec<GlowLichenBlock> CODEC;
	private MultifaceGrower grower;
	public MapCodec<GlowLichenBlock> getCodec() { throw new UnsupportedOperationException(); }
	public GlowLichenBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public static ToIntFunction<BlockState> getLuminanceSupplier(int luminance) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	public MultifaceGrower getGrower() { throw new UnsupportedOperationException(); }
	public GlowLichenBlock() {}
}
