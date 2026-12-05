package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.inventory.LootableInventory;
import net.minecraft.inventory.SingleStackInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.state.property.Properties;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class DecoratedPotBlockEntity extends BlockEntity implements LootableInventory, SingleStackInventory.SingleStackBlockEntityInventory {
	public static String SHERDS_NBT_KEY;
	public static String ITEM_NBT_KEY;
	public static int INVENTORY_SIZE;
	public long lastWobbleTime;
	public DecoratedPotBlockEntity.WobbleType lastWobbleType;
	private Sherds sherds;
	private ItemStack stack;
	protected RegistryKey<LootTable> lootTableId;
	protected long lootTableSeed;
	public DecoratedPotBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public Direction getHorizontalFacing() { throw new UnsupportedOperationException(); }
	public Sherds getSherds() { throw new UnsupportedOperationException(); }
	public static ItemStack getStackWith(Sherds sherds) { throw new UnsupportedOperationException(); }
	public RegistryKey<LootTable> getLootTable() { throw new UnsupportedOperationException(); }
	public void setLootTable(RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	public long getLootTableSeed() { throw new UnsupportedOperationException(); }
	public void setLootTableSeed(long seed) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	public ItemStack decreaseStack(int count) { throw new UnsupportedOperationException(); }
	public void setStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public BlockEntity asBlockEntity() { throw new UnsupportedOperationException(); }
	public void wobble(DecoratedPotBlockEntity.WobbleType wobbleType) { throw new UnsupportedOperationException(); }
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	public enum WobbleType {
		POSITIVE, NEGATIVE;
		WobbleType() {}
		public int lengthInTicks;
		WobbleType(int lengthInTicks) { throw new UnsupportedOperationException(); }
	}
	public DecoratedPotBlockEntity() {}
}
