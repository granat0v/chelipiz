package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.CaveSurface;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Predicate;

public class UnderwaterMagmaFeature extends Feature<UnderwaterMagmaFeatureConfig> {
	public UnderwaterMagmaFeature(Codec<UnderwaterMagmaFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<UnderwaterMagmaFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static OptionalInt getFloorHeight(StructureWorldAccess world, BlockPos pos, UnderwaterMagmaFeatureConfig config) { throw new UnsupportedOperationException(); }
	private boolean isValidPosition(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean cannotReplace(BlockState state) { throw new UnsupportedOperationException(); }
	private boolean isFaceNotFull(WorldAccess world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public UnderwaterMagmaFeature() {}
}
