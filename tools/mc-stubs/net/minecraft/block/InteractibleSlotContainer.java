package net.minecraft.block;

import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import java.util.Optional;
import java.util.OptionalInt;

public interface InteractibleSlotContainer {
	int getRows();
	int getColumns();
	default OptionalInt getHitSlot(BlockHitResult hitResult, Direction facing) { throw new UnsupportedOperationException(); }
	private static Optional<Vec2f> getHitPosOnFront(BlockHitResult hitResult, Direction facing) { throw new UnsupportedOperationException(); }
	private static int getSlotAlongAxis(float pos, int max) { throw new UnsupportedOperationException(); }
}
