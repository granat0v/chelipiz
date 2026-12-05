package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;

public class SpongeBlock extends Block {
	public static MapCodec<SpongeBlock> CODEC;
	public static int ABSORB_RADIUS;
	public static int ABSORB_LIMIT;
	private static Direction[] DIRECTIONS;
	public MapCodec<SpongeBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SpongeBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	protected void update(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean absorbWater(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public SpongeBlock() {}
}
