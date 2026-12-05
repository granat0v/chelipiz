package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.loot.LootTables;
import net.minecraft.predicate.block.BlockStatePredicate;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.List;

public class DesertWellFeature extends Feature<DefaultFeatureConfig> {
	private static BlockStatePredicate CAN_GENERATE;
	private BlockState sand;
	private BlockState slab;
	private BlockState wall;
	private BlockState fluidInside;
	public DesertWellFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static void generateSuspiciousSand(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public DesertWellFeature() {}
}
