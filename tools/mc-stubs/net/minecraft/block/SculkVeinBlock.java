package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.SculkSpreadManager;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import java.util.Collection;

public class SculkVeinBlock extends MultifaceGrowthBlock implements SculkSpreadable {
	public static MapCodec<SculkVeinBlock> CODEC;
	private MultifaceGrower allGrowTypeGrower;
	private MultifaceGrower samePositionOnlyGrower;
	public MapCodec<SculkVeinBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SculkVeinBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public MultifaceGrower getGrower() { throw new UnsupportedOperationException(); }
	public MultifaceGrower getSamePositionOnlyGrower() { throw new UnsupportedOperationException(); }
	public static boolean place(WorldAccess world, BlockPos pos, BlockState state, Collection<Direction> directions) { throw new UnsupportedOperationException(); }
	public void spreadAtSamePosition(WorldAccess world, BlockState state, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public int spread(SculkSpreadManager.Cursor cursor, WorldAccess world, BlockPos catalystPos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) { throw new UnsupportedOperationException(); }
	private boolean convertToBlock(SculkSpreadManager spreadManager, WorldAccess world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static boolean veinCoversSculkReplaceable(WorldAccess world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	class SculkVeinGrowChecker extends MultifaceGrower.LichenGrowChecker {
		private MultifaceGrower.GrowType[] growTypes;
		public SculkVeinGrowChecker(MultifaceGrower.GrowType... growTypes) { throw new UnsupportedOperationException(); }
		public boolean canGrow(BlockView world, BlockPos pos, BlockPos growPos, Direction direction, BlockState state) { throw new UnsupportedOperationException(); }
		public MultifaceGrower.GrowType[] getGrowTypes() { throw new UnsupportedOperationException(); }
		public boolean canGrow(BlockState state) { throw new UnsupportedOperationException(); }
		public SculkVeinGrowChecker() {}
	}
	public SculkVeinBlock() {}
}
