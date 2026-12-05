package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;

public class ComparatorBlockEntity extends BlockEntity {
	private int outputSignal;
	public ComparatorBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public int getOutputSignal() { throw new UnsupportedOperationException(); }
	public void setOutputSignal(int outputSignal) { throw new UnsupportedOperationException(); }
	public ComparatorBlockEntity() {}
}
