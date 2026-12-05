package net.minecraft.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChiseledBookshelfBlock;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.ListInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.event.GameEvent;
import org.slf4j.Logger;
import java.util.Objects;

public class ChiseledBookshelfBlockEntity extends BlockEntity implements ListInventory {
	public static int MAX_BOOKS;
	private static Logger LOGGER;
	private static int DEFAULT_LAST_INTERACTED_SLOT;
	private DefaultedList<ItemStack> heldStacks;
	private int lastInteractedSlot;
	public ChiseledBookshelfBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private void updateState(int interactedSlot) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public int getMaxCountPerStack() { throw new UnsupportedOperationException(); }
	public boolean canAccept(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canTransferTo(Inventory hopperInventory, int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public int getLastInteractedSlot() { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public ChiseledBookshelfBlockEntity() {}
}
