package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BannerBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;

public abstract class AbstractBannerBlock extends BlockWithEntity {
	private DyeColor color;
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public AbstractBannerBlock(DyeColor color, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends AbstractBannerBlock> getCodec();
	public boolean canMobSpawnInside(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	public AbstractBannerBlock() {}
}
