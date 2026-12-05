package net.minecraft.block.entity;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BrushableBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Objects;

public class BrushableBlockEntity extends BlockEntity {
	private static Logger LOGGER;
	private static String LOOT_TABLE_NBT_KEY;
	private static String LOOT_TABLE_SEED_NBT_KEY;
	private static String HIT_DIRECTION_NBT_KEY;
	private static String ITEM_NBT_KEY;
	private static int BRUSH_COOLDOWN_TICKS;
	private static int DUST_COOLDOWN_TICKS;
	private static int BRUSHES_TO_COMPLETE;
	private int brushesCount;
	private long nextDustTime;
	private long nextBrushTime;
	private ItemStack item;
	private Direction hitDirection;
	private RegistryKey<LootTable> lootTable;
	private long lootTableSeed;
	public BrushableBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean brush(long worldTime, ServerWorld world, LivingEntity brusher, Direction hitDirection, ItemStack brush) { throw new UnsupportedOperationException(); }
	private void generateItem(ServerWorld world, LivingEntity brusher, ItemStack brush) { throw new UnsupportedOperationException(); }
	private void finishBrushing(ServerWorld world, LivingEntity brusher, ItemStack brush) { throw new UnsupportedOperationException(); }
	private void spawnItem(ServerWorld world, LivingEntity brusher, ItemStack brush) { throw new UnsupportedOperationException(); }
	private static int DUST_DECAY_RATE;
	private static int DUST_RESCHEDULE_TICKS;
	public void scheduledTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean readLootTableFromData(ReadView view) { throw new UnsupportedOperationException(); }
	private boolean writeLootTableToData(WriteView view) { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void setLootTable(RegistryKey<LootTable> lootTable, long seed) { throw new UnsupportedOperationException(); }
	private int getDustedLevel() { throw new UnsupportedOperationException(); }
	public Direction getHitDirection() { throw new UnsupportedOperationException(); }
	public ItemStack getItem() { throw new UnsupportedOperationException(); }
	public BrushableBlockEntity() {}
}
