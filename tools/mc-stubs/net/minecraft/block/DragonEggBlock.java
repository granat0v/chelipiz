package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;

public class DragonEggBlock extends FallingBlock {
	public static MapCodec<DragonEggBlock> CODEC;
	private static VoxelShape SHAPE;
	private static int TELEPORT_ATTEMPTS;
	private static int PARTICLE_COUNT;
	private static int FALL_DELAY;
	private static int PURE_BLACK_COLOR;
	public MapCodec<DragonEggBlock> getCodec() { throw new UnsupportedOperationException(); }
	public DragonEggBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void teleport(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getFallDelay() { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public int getColor(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public DragonEggBlock() {}
}
