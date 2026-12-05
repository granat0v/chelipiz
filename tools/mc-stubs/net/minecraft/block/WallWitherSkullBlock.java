package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class WallWitherSkullBlock extends WallSkullBlock {
	public static MapCodec<WallWitherSkullBlock> CODEC;
	public MapCodec<WallWitherSkullBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WallWitherSkullBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public WallWitherSkullBlock() {}
}
