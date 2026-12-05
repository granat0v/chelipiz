package net.minecraft.util.math.floatprovider;

import net.minecraft.util.math.random.Random;
import java.util.Arrays;

public class MultipliedFloatSupplier implements FloatSupplier {
	private FloatSupplier[] multipliers;
	public MultipliedFloatSupplier(FloatSupplier... multipliers) { throw new UnsupportedOperationException(); }
	public float get(Random random) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public MultipliedFloatSupplier() {}
}
