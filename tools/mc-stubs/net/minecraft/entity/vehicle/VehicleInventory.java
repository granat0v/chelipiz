package net.minecraft.entity.vehicle;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.PiglinBrain;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;

public interface VehicleInventory extends Inventory, NamedScreenHandlerFactory {
	Vec3d getEntityPos();
	Box getBoundingBox();
	RegistryKey<LootTable> getLootTable();
	void setLootTable(RegistryKey<LootTable> lootTable);
	long getLootTableSeed();
	void setLootTableSeed(long seed);
	DefaultedList<ItemStack> getInventory();
	void resetInventory();
	World getEntityWorld();
	boolean isRemoved();
	default boolean isEmpty() { throw new UnsupportedOperationException(); }
	default void writeInventoryToData(WriteView view) { throw new UnsupportedOperationException(); }
	default void readInventoryFromData(ReadView view) { throw new UnsupportedOperationException(); }
	default void onBroken(DamageSource source, ServerWorld world, Entity vehicle) { throw new UnsupportedOperationException(); }
	default ActionResult open(PlayerEntity player) { throw new UnsupportedOperationException(); }
	default void generateInventoryLoot(PlayerEntity player) { throw new UnsupportedOperationException(); }
	default void clearInventory() { throw new UnsupportedOperationException(); }
	default boolean isInventoryEmpty() { throw new UnsupportedOperationException(); }
	default ItemStack removeInventoryStack(int slot) { throw new UnsupportedOperationException(); }
	default ItemStack getInventoryStack(int slot) { throw new UnsupportedOperationException(); }
	default ItemStack removeInventoryStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	default void setInventoryStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	default StackReference getInventoryStackReference(int slot) { throw new UnsupportedOperationException(); }
	default boolean canPlayerAccess(PlayerEntity player) { throw new UnsupportedOperationException(); }
}
