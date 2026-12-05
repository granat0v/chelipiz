package net.minecraft.block.dispenser;

import net.minecraft.util.math.BlockPointer;

public abstract class FallibleItemDispenserBehavior extends ItemDispenserBehavior {
	private static int DISPENSE_FAIL_SOUND_EVENT;
	private static int DISPENSE_SUCCESS_SOUND_EVENT;
	private boolean success;
	public boolean isSuccess() { throw new UnsupportedOperationException(); }
	public void setSuccess(boolean success) { throw new UnsupportedOperationException(); }
	protected void playSound(BlockPointer pointer) { throw new UnsupportedOperationException(); }
}
