package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.Vec3i;

class MatchingBlocksBlockPredicate extends OffsetPredicate {
	public static MapCodec<MatchingBlocksBlockPredicate> CODEC;
	private RegistryEntryList<Block> blocks;
	public MatchingBlocksBlockPredicate(Vec3i offset, RegistryEntryList<Block> blocks) { throw new UnsupportedOperationException(); }
	protected boolean test(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public MatchingBlocksBlockPredicate() {}
}
