package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;

public class HangingSignBlockEntity extends SignBlockEntity {
	private static int MAX_TEXT_WIDTH;
	private static int TEXT_LINE_HEIGHT;
	public HangingSignBlockEntity(BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	public int getTextLineHeight() { throw new UnsupportedOperationException(); }
	public int getMaxTextWidth() { throw new UnsupportedOperationException(); }
	public SoundEvent getInteractionFailSound() { throw new UnsupportedOperationException(); }
	public HangingSignBlockEntity() {}
}
