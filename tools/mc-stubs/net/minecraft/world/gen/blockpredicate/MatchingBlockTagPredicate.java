package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.Vec3i;

public class MatchingBlockTagPredicate extends OffsetPredicate {
	public static MapCodec<MatchingBlockTagPredicate> CODEC;
	public TagKey<Block> tag;
	public MatchingBlockTagPredicate(Vec3i offset, TagKey<Block> tag) { throw new UnsupportedOperationException(); }
	protected boolean test(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public MatchingBlockTagPredicate() {}
}
