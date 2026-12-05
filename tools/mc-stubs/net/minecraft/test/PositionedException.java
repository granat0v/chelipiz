package net.minecraft.test;

import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class PositionedException extends GameTestException {
	private BlockPos pos;
	private BlockPos relativePos;
	public PositionedException(Text message, BlockPos pos, BlockPos relativePos, int tick) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public Text getDebugMessage() { throw new UnsupportedOperationException(); }
	public BlockPos getRelativePos() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public PositionedException() {}
}
