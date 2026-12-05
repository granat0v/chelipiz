package net.minecraft.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShelfBlock;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.ListInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class ShelfBlockEntity extends BlockEntity implements HeldItemContext, ListInventory {
	public static int SLOT_COUNT;
	private static Logger LOGGER;
	private static String ALIGN_ITEMS_TO_BOTTOM_KEY;
	private DefaultedList<ItemStack> heldStacks;
	private boolean alignItemsToBottom;
	public ShelfBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack swapStackNoMarkDirty(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void markDirty(RegistryEntry.Reference<GameEvent> gameEvent) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public World getEntityWorld() { throw new UnsupportedOperationException(); }
	public Vec3d getEntityPos() { throw new UnsupportedOperationException(); }
	public float getBodyYaw() { throw new UnsupportedOperationException(); }
	public boolean shouldAlignItemsToBottom() { throw new UnsupportedOperationException(); }
	public ShelfBlockEntity() {}
}
