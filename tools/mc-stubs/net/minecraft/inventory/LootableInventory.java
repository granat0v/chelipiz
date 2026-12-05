package net.minecraft.inventory;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public interface LootableInventory extends Inventory {
	public static final String LOOT_TABLE_KEY = null;
	public static final String LOOT_TABLE_SEED_KEY = null;
	RegistryKey<LootTable> getLootTable();
	void setLootTable(RegistryKey<LootTable> lootTable);
	default void setLootTable(RegistryKey<LootTable> lootTableId, long lootTableSeed) { throw new UnsupportedOperationException(); }
	long getLootTableSeed();
	void setLootTableSeed(long lootTableSeed);
	BlockPos getPos();
	World getWorld();
	static void setLootTable(BlockView world, Random random, BlockPos pos, RegistryKey<LootTable> lootTableId) { throw new UnsupportedOperationException(); }
	default boolean readLootTable(ReadView view) { throw new UnsupportedOperationException(); }
	default boolean writeLootTable(WriteView view) { throw new UnsupportedOperationException(); }
	default void generateLoot(PlayerEntity player) { throw new UnsupportedOperationException(); }
}
