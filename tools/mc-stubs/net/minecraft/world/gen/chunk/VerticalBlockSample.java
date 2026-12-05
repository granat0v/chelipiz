package net.minecraft.world.gen.chunk;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;

public final class VerticalBlockSample implements BlockColumn {
	private int startY;
	private BlockState[] states;
	public VerticalBlockSample(int startY, BlockState[] states) { throw new UnsupportedOperationException(); }
	public BlockState getState(int y) { throw new UnsupportedOperationException(); }
	public void setState(int y, BlockState state) { throw new UnsupportedOperationException(); }
	public VerticalBlockSample() {}
}
