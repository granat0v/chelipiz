package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.jspecify.annotations.Nullable;

public class IceBlock extends TranslucentBlock {
	public static MapCodec<IceBlock> CODEC;
	public MapCodec<? extends IceBlock> getCodec() { throw new UnsupportedOperationException(); }
	public IceBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public static BlockState getMeltedState() { throw new UnsupportedOperationException(); }
	public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, BlockEntity blockEntity, ItemStack tool) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void melt(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public IceBlock() {}
}
