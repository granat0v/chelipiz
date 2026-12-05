package net.minecraft.util.math;

import com.google.common.math.Quantiles.ScaleAndIndexes;
import it.unimi.dsi.fastutil.ints.Int2DoubleRBTreeMap;
import it.unimi.dsi.fastutil.ints.Int2DoubleSortedMap;
import it.unimi.dsi.fastutil.ints.Int2DoubleSortedMaps;
import net.minecraft.util.Util;
import java.util.Comparator;
import java.util.Map;

public class Quantiles {
	public static ScaleAndIndexes QUANTILE_POINTS;
	public Quantiles() { throw new UnsupportedOperationException(); }
	public static Map<Integer, Double> create(long[] values) { throw new UnsupportedOperationException(); }
	public static Map<Integer, Double> create(int[] values) { throw new UnsupportedOperationException(); }
	public static Map<Integer, Double> create(double[] values) { throw new UnsupportedOperationException(); }
	private static Map<Integer, Double> reverseMap(Map<Integer, Double> map) { throw new UnsupportedOperationException(); }
}
