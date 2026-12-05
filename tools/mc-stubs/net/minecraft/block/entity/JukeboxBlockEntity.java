package net.minecraft.block.entity;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.block.BlockState;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.block.jukebox.JukeboxManager;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.ItemEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SingleStackInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.Optional;

public class JukeboxBlockEntity extends BlockEntity implements SingleStackInventory.SingleStackBlockEntityInventory {
	public static String RECORD_ITEM_NBT_KEY;
	public static String TICKS_SINCE_SONG_STARTED_NBT_KEY;
	private ItemStack recordStack;
	private JukeboxManager manager;
	public JukeboxBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public JukeboxManager getManager() { throw new UnsupportedOperationException(); }
	public void onManagerChange() { throw new UnsupportedOperationException(); }
	private void onRecordStackChanged(boolean hasRecord) { throw new UnsupportedOperationException(); }
	public void dropRecord() { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, JukeboxBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public int getComparatorOutput() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	public ItemStack decreaseStack(int count) { throw new UnsupportedOperationException(); }
	public void setStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void markRemoved() { throw new UnsupportedOperationException(); }
	public int getMaxCountPerStack() { throw new UnsupportedOperationException(); }
	public BlockEntity asBlockEntity() { throw new UnsupportedOperationException(); }
	public boolean isValid(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canTransferTo(Inventory hopperInventory, int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public void setDisc(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void reloadDisc() { throw new UnsupportedOperationException(); }
	public JukeboxBlockEntity() {}
}
