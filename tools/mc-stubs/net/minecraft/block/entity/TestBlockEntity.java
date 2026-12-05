package net.minecraft.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.TestBlock;
import net.minecraft.block.enums.TestBlockMode;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class TestBlockEntity extends BlockEntity {
	private static Logger LOGGER;
	private TestBlockMode mode;
	private String message;
	private boolean powered;
	private boolean triggered;
	public TestBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	private void update() { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public boolean isPowered() { throw new UnsupportedOperationException(); }
	public void setPowered(boolean powered) { throw new UnsupportedOperationException(); }
	public TestBlockMode getMode() { throw new UnsupportedOperationException(); }
	public void setMode(TestBlockMode mode) { throw new UnsupportedOperationException(); }
	private Block getBlock() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public void trigger() { throw new UnsupportedOperationException(); }
	public void logMessage() { throw new UnsupportedOperationException(); }
	public boolean hasTriggered() { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public void setMessage(String message) { throw new UnsupportedOperationException(); }
	public TestBlockEntity() {}
}
