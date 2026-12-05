package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.CopperGolemStatueBlockEntity;
import net.minecraft.entity.passive.CopperGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class OxidizableCopperGolemStatueBlock extends CopperGolemStatueBlock implements Oxidizable {
	public static MapCodec<OxidizableCopperGolemStatueBlock> CODEC;
	public MapCodec<OxidizableCopperGolemStatueBlock> getCodec() { throw new UnsupportedOperationException(); }
	public OxidizableCopperGolemStatueBlock(Oxidizable.OxidationLevel oxidationLevel, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public Oxidizable.OxidationLevel getDegradationLevel() { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	public OxidizableCopperGolemStatueBlock() {}
}
