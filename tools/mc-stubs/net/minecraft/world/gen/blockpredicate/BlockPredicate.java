package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.StructureWorldAccess;
import java.util.List;
import java.util.function.BiPredicate;

public interface BlockPredicate extends BiPredicate<StructureWorldAccess, BlockPos> {
	public static final Codec<BlockPredicate> BASE_CODEC = null;
	public static final BlockPredicate IS_AIR = null;
	public static final BlockPredicate IS_AIR_OR_WATER = null;
	BlockPredicateType<?> getType();
	static BlockPredicate allOf(List<BlockPredicate> predicates) { throw new UnsupportedOperationException(); }
	static BlockPredicate allOf(BlockPredicate... predicates) { throw new UnsupportedOperationException(); }
	static BlockPredicate bothOf(BlockPredicate first, BlockPredicate second) { throw new UnsupportedOperationException(); }
	static BlockPredicate anyOf(List<BlockPredicate> predicates) { throw new UnsupportedOperationException(); }
	static BlockPredicate anyOf(BlockPredicate... predicates) { throw new UnsupportedOperationException(); }
	static BlockPredicate eitherOf(BlockPredicate first, BlockPredicate second) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingBlocks(Vec3i offset, List<Block> blocks) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingBlocks(List<Block> blocks) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingBlocks(Vec3i offset, Block... blocks) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingBlocks(Block... blocks) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingBlockTag(Vec3i offset, TagKey<Block> tag) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingBlockTag(TagKey<Block> tag) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingFluids(Vec3i offset, List<Fluid> fluids) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingFluids(Vec3i offset, Fluid... fluids) { throw new UnsupportedOperationException(); }
	static BlockPredicate matchingFluids(Fluid... fluids) { throw new UnsupportedOperationException(); }
	static BlockPredicate not(BlockPredicate predicate) { throw new UnsupportedOperationException(); }
	static BlockPredicate replaceable(Vec3i offset) { throw new UnsupportedOperationException(); }
	static BlockPredicate replaceable() { throw new UnsupportedOperationException(); }
	static BlockPredicate wouldSurvive(BlockState state, Vec3i offset) { throw new UnsupportedOperationException(); }
	static BlockPredicate hasSturdyFace(Vec3i offset, Direction face) { throw new UnsupportedOperationException(); }
	static BlockPredicate hasSturdyFace(Direction face) { throw new UnsupportedOperationException(); }
	static BlockPredicate solid(Vec3i offset) { throw new UnsupportedOperationException(); }
	static BlockPredicate solid() { throw new UnsupportedOperationException(); }
	static BlockPredicate noFluid() { throw new UnsupportedOperationException(); }
	static BlockPredicate noFluid(Vec3i offset) { throw new UnsupportedOperationException(); }
	static BlockPredicate insideWorldBounds(Vec3i offset) { throw new UnsupportedOperationException(); }
	static BlockPredicate alwaysTrue() { throw new UnsupportedOperationException(); }
	static BlockPredicate unobstructed(Vec3i offset) { throw new UnsupportedOperationException(); }
	static BlockPredicate unobstructed() { throw new UnsupportedOperationException(); }
}
