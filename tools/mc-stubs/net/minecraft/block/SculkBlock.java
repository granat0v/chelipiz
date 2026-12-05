package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.SculkSpreadManager;
import net.minecraft.fluid.Fluids;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldAccess;

public class SculkBlock extends ExperienceDroppingBlock implements SculkSpreadable {
	public static MapCodec<SculkBlock> CODEC;
	public MapCodec<SculkBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SculkBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public int spread(SculkSpreadManager.Cursor cursor, WorldAccess world, BlockPos catalystPos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) { throw new UnsupportedOperationException(); }
	private static int getDecay(SculkSpreadManager spreadManager, BlockPos cursorPos, BlockPos catalystPos, int charge) { throw new UnsupportedOperationException(); }
	private BlockState getExtraBlockState(WorldAccess world, BlockPos pos, Random random, boolean allowShrieker) { throw new UnsupportedOperationException(); }
	private static boolean shouldNotDecay(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldConvertToSpreadable() { throw new UnsupportedOperationException(); }
	public SculkBlock() {}
}
