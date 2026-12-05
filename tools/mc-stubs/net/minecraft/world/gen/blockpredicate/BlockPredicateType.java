package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface BlockPredicateType<P> {
	public static final BlockPredicateType<MatchingBlocksBlockPredicate> MATCHING_BLOCKS = null;
	public static final BlockPredicateType<MatchingBlockTagPredicate> MATCHING_BLOCK_TAG = null;
	public static final BlockPredicateType<MatchingFluidsBlockPredicate> MATCHING_FLUIDS = null;
	public static final BlockPredicateType<HasSturdyFacePredicate> HAS_STURDY_FACE = null;
	public static final BlockPredicateType<SolidBlockPredicate> SOLID = null;
	public static final BlockPredicateType<ReplaceableBlockPredicate> REPLACEABLE = null;
	public static final BlockPredicateType<WouldSurviveBlockPredicate> WOULD_SURVIVE = null;
	public static final BlockPredicateType<InsideWorldBoundsBlockPredicate> INSIDE_WORLD_BOUNDS = null;
	public static final BlockPredicateType<AnyOfBlockPredicate> ANY_OF = null;
	public static final BlockPredicateType<AllOfBlockPredicate> ALL_OF = null;
	public static final BlockPredicateType<NotBlockPredicate> NOT = null;
	public static final BlockPredicateType<AlwaysTrueBlockPredicate> TRUE = null;
	public static final BlockPredicateType<UnobstructedBlockPredicate> UNOBSTRUCTED = null;
	MapCodec<P> codec();
	private static <P extends BlockPredicate>BlockPredicateType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
