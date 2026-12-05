package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.TestBlockEntity;
import net.minecraft.block.enums.TestBlockMode;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlockStateComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;

public class TestBlock extends BlockWithEntity implements OperatorBlock {
	public static MapCodec<TestBlock> CODEC;
	public static EnumProperty<TestBlockMode> MODE;
	public TestBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private static TestBlockEntity getBlockEntityOnServer(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	public static ItemStack applyBlockStateToStack(ItemStack stack, TestBlockMode mode) { throw new UnsupportedOperationException(); }
	protected MapCodec<TestBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TestBlock() {}
}
