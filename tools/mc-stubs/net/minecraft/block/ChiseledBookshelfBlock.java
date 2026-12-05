package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChiseledBookshelfBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.OptionalInt;

public class ChiseledBookshelfBlock extends BlockWithEntity implements InteractibleSlotContainer {
	public static MapCodec<ChiseledBookshelfBlock> CODEC;
	public static EnumProperty<Direction> FACING;
	public static BooleanProperty SLOT_0_OCCUPIED;
	public static BooleanProperty SLOT_1_OCCUPIED;
	public static BooleanProperty SLOT_2_OCCUPIED;
	public static BooleanProperty SLOT_3_OCCUPIED;
	public static BooleanProperty SLOT_4_OCCUPIED;
	public static BooleanProperty SLOT_5_OCCUPIED;
	private static int MAX_BOOK_COUNT;
	private static int BOOK_HEIGHT;
	public static List<BooleanProperty> SLOT_OCCUPIED_PROPERTIES;
	public MapCodec<ChiseledBookshelfBlock> getCodec() { throw new UnsupportedOperationException(); }
	public int getRows() { throw new UnsupportedOperationException(); }
	public int getColumns() { throw new UnsupportedOperationException(); }
	public ChiseledBookshelfBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	private static void tryAddBook(World world, BlockPos pos, PlayerEntity player, ChiseledBookshelfBlockEntity blockEntity, ItemStack stack, int slot) { throw new UnsupportedOperationException(); }
	private static void tryRemoveBook(World world, BlockPos pos, PlayerEntity player, ChiseledBookshelfBlockEntity blockEntity, int slot) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public ChiseledBookshelfBlock() {}
}
