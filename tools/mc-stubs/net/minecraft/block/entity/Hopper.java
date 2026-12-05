package net.minecraft.block.entity;

import net.minecraft.block.Block;
import net.minecraft.inventory.Inventory;
import net.minecraft.util.math.Box;

public interface Hopper extends Inventory {
	public static final Box INPUT_AREA_SHAPE = null;
	default Box getInputAreaShape() { throw new UnsupportedOperationException(); }
	double getHopperX();
	double getHopperY();
	double getHopperZ();
	boolean canBlockFromAbove();
}
