package net.minecraft.item;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlockStateComponent;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.TypedEntityData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class BlockItem extends Item {
	private Block block;
	public BlockItem(Block block, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public ActionResult place(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	protected SoundEvent getPlaceSound(BlockState state) { throw new UnsupportedOperationException(); }
	public ItemPlacementContext getPlacementContext(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	private static void copyComponentsToBlockEntity(World world, BlockPos pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected boolean postPlacement(BlockPos pos, World world, PlayerEntity player, ItemStack stack, BlockState state) { throw new UnsupportedOperationException(); }
	protected BlockState getPlacementState(ItemPlacementContext context) { throw new UnsupportedOperationException(); }
	private BlockState placeFromNbt(BlockPos pos, World world, ItemStack stack, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canPlace(ItemPlacementContext context, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean checkStatePlacement() { throw new UnsupportedOperationException(); }
	protected boolean place(ItemPlacementContext context, BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean writeNbtToBlockEntity(World world, PlayerEntity player, BlockPos pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean shouldShowOperatorBlockWarnings(ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Block getBlock() { throw new UnsupportedOperationException(); }
	public void appendBlocks(Map<Block, Item> map, Item item) { throw new UnsupportedOperationException(); }
	public boolean canBeNested() { throw new UnsupportedOperationException(); }
	public void onItemEntityDestroyed(ItemEntity entity) { throw new UnsupportedOperationException(); }
	public static void setBlockEntityData(ItemStack stack, BlockEntityType<?> type, NbtWriteView view) { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	public BlockItem() {}
}
