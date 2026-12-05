package net.minecraft.world.gen.stateprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import java.util.List;

public record PredicatedStateProvider(BlockStateProvider fallback, List<PredicatedStateProvider.Rule> rules) {
	public static Codec<PredicatedStateProvider> CODEC;
	public static PredicatedStateProvider of(BlockStateProvider stateProvider) { throw new UnsupportedOperationException(); }
	public static PredicatedStateProvider of(Block block) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(StructureWorldAccess world, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public record Rule(BlockPredicate ifTrue, BlockStateProvider then) {
		public static Codec<PredicatedStateProvider.Rule> CODEC;
	}
}
