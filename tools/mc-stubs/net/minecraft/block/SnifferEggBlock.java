package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public class SnifferEggBlock extends Block {
	public static MapCodec<SnifferEggBlock> CODEC;
	public static int FINAL_HATCH_STAGE;
	public static IntProperty HATCH;
	private static int HATCHING_TIME;
	private static int BOOSTED_HATCHING_TIME;
	private static int MAX_RANDOM_CRACK_TIME_OFFSET;
	private static VoxelShape SHAPE;
	public MapCodec<SnifferEggBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SnifferEggBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public int getHatchStage(BlockState state) { throw new UnsupportedOperationException(); }
	private boolean isReadyToHatch(BlockState state) { throw new UnsupportedOperationException(); }
	public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	public boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public static boolean isAboveHatchBooster(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public SnifferEggBlock() {}
}
