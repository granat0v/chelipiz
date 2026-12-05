package net.minecraft.entity;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;

public interface InventoryOwner {
	public static final String INVENTORY_KEY = null;
	SimpleInventory getInventory();
	static void pickUpItem(ServerWorld world, MobEntity entity, InventoryOwner inventoryOwner, ItemEntity item) { throw new UnsupportedOperationException(); }
	default void readInventory(ReadView view) { throw new UnsupportedOperationException(); }
	default void writeInventory(WriteView view) { throw new UnsupportedOperationException(); }
}
