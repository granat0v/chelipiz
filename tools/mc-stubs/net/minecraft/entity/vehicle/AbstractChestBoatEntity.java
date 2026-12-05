package net.minecraft.entity.vehicle;

import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.RideableInventory;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.PiglinBrain;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public abstract class AbstractChestBoatEntity extends AbstractBoatEntity implements RideableInventory, VehicleInventory {
	private static int INVENTORY_SIZE;
	private DefaultedList<ItemStack> inventory;
	private RegistryKey<LootTable> lootTable;
	private long lootTableSeed;
	public AbstractChestBoatEntity(EntityType<? extends AbstractChestBoatEntity> entityType, World world, Supplier<Item> supplier) { throw new UnsupportedOperationException(); }
	protected float getPassengerHorizontalOffset() { throw new UnsupportedOperationException(); }
	protected int getMaxPassengers() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void killAndDropSelf(ServerWorld world, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void openInventory(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void generateLoot(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public RegistryKey<LootTable> getLootTable() { throw new UnsupportedOperationException(); }
	public void setLootTable(RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	public long getLootTableSeed() { throw new UnsupportedOperationException(); }
	public void setLootTableSeed(long seed) { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getInventory() { throw new UnsupportedOperationException(); }
	public void resetInventory() { throw new UnsupportedOperationException(); }
	public void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
	public AbstractChestBoatEntity() {}
}
