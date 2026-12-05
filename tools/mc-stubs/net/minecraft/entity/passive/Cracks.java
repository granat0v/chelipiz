package net.minecraft.entity.passive;

import net.minecraft.item.ItemStack;

public class Cracks {
	public static Cracks IRON_GOLEM;
	public static Cracks WOLF_ARMOR;
	private float lowCrackThreshold;
	private float mediumCrackThreshold;
	private float highCrackThreshold;
	public Cracks(float lowCrackThreshold, float mediumCrackThreshold, float highCrackThreshold) { throw new UnsupportedOperationException(); }
	public Cracks.CrackLevel getCrackLevel(float health) { throw new UnsupportedOperationException(); }
	public Cracks.CrackLevel getCrackLevel(ItemStack stack) { throw new UnsupportedOperationException(); }
	public Cracks.CrackLevel getCrackLevel(int currentDamage, int maxDamage) { throw new UnsupportedOperationException(); }
	public static enum CrackLevel {
		NONE, LOW, MEDIUM, HIGH;
	}
	public Cracks() {}
}
