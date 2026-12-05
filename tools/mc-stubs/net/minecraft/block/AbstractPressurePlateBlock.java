package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;

public abstract class AbstractPressurePlateBlock extends Block {
	private static VoxelShape PRESSED_SHAPE;
	private static VoxelShape DEFAULT_SHAPE;
	protected static Box BOX;
	private static int BLOCK_UPDATE_FLAGS;
	protected BlockSetType blockSetType;
	public AbstractPressurePlateBlock(AbstractBlock.Settings settings, BlockSetType blockSetType) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends AbstractPressurePlateBlock> getCodec();
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected int getTickRate() { throw new UnsupportedOperationException(); }
	public boolean canMobSpawnInside(BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean firstCollision) { throw new UnsupportedOperationException(); }
	private void updatePlateState(Entity entity, World world, BlockPos pos, BlockState state, int prevOutput) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	protected void updateNeighbors(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	protected static int getEntityCount(World world, Box box, Class<? extends Entity> entityClass) { throw new UnsupportedOperationException(); }
	protected abstract int getRedstoneOutput(World world, BlockPos pos);
	protected abstract int getRedstoneOutput(BlockState state);
	protected abstract BlockState setRedstoneOutput(BlockState state, int output);
	public AbstractPressurePlateBlock() {}
}
