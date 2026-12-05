package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.IntProvider;

public class ExperienceDroppingBlock extends Block {
	public static MapCodec<ExperienceDroppingBlock> CODEC;
	private IntProvider experienceDropped;
	public MapCodec<? extends ExperienceDroppingBlock> getCodec() { throw new UnsupportedOperationException(); }
	public ExperienceDroppingBlock(IntProvider experienceDropped, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) { throw new UnsupportedOperationException(); }
	public ExperienceDroppingBlock() {}
}
