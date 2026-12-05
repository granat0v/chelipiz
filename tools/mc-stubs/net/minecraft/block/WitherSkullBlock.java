package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.entity.SkullBlockEntity;
import net.minecraft.block.pattern.BlockPattern;
import net.minecraft.block.pattern.BlockPatternBuilder;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.predicate.block.BlockStatePredicate;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class WitherSkullBlock extends SkullBlock {
	public static MapCodec<WitherSkullBlock> CODEC;
	private static BlockPattern witherBossPattern;
	private static BlockPattern witherDispenserPattern;
	public MapCodec<WitherSkullBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WitherSkullBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public static void onPlaced(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void onPlaced(World world, BlockPos pos, SkullBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static boolean canDispense(World world, BlockPos pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static BlockPattern getWitherBossPattern() { throw new UnsupportedOperationException(); }
	private static BlockPattern getWitherDispenserPattern() { throw new UnsupportedOperationException(); }
	public WitherSkullBlock() {}
}
