package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ComparatorBlockEntity;
import net.minecraft.block.enums.ComparatorMode;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import net.minecraft.world.tick.TickPriority;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class ComparatorBlock extends AbstractRedstoneGateBlock implements BlockEntityProvider {
	public static MapCodec<ComparatorBlock> CODEC;
	public static EnumProperty<ComparatorMode> MODE;
	private static int TICK_DELAY;
	private static int MAX_SIGNAL;
	public MapCodec<ComparatorBlock> getCodec() { throw new UnsupportedOperationException(); }
	public ComparatorBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected int getUpdateDelayInternal(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected int getOutputLevel(BlockView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private int calculateOutputSignal(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean hasPower(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected int getPower(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private ItemFrameEntity getAttachedItemFrame(World world, Direction facing, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected void updatePowered(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private void update(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public ComparatorBlock() {}
}
