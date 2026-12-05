package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.LecternBlock;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.LecternScreenHandler;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.Clearable;
import net.minecraft.util.math.*;
import org.jspecify.annotations.Nullable;

public class LecternBlockEntity extends BlockEntity implements Clearable, NamedScreenHandlerFactory {
	public static int BOOK_SLOT_INDEX;
	public static int INVENTORY_SIZE;
	public static int PAGE_PROPERTY_INDEX;
	public static int PROPERTY_COUNT;
	private Inventory inventory;
	private PropertyDelegate propertyDelegate;
	public ItemStack book;
	public int currentPage;
	private int pageCount;
	public LecternBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public ItemStack getBook() { throw new UnsupportedOperationException(); }
	public boolean hasBook() { throw new UnsupportedOperationException(); }
	public void setBook(ItemStack book) { throw new UnsupportedOperationException(); }
	void onBookRemoved() { throw new UnsupportedOperationException(); }
	public void setBook(ItemStack book, PlayerEntity player) { throw new UnsupportedOperationException(); }
	void setCurrentPage(int page) { throw new UnsupportedOperationException(); }
	public int getCurrentPage() { throw new UnsupportedOperationException(); }
	public int getComparatorOutput() { throw new UnsupportedOperationException(); }
	private ItemStack resolveBook(ItemStack book, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private ServerCommandSource getCommandSource(PlayerEntity player, ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity playerEntity) { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	private static int getPageCount(ItemStack stack) { throw new UnsupportedOperationException(); }
	public LecternBlockEntity() {}
}
