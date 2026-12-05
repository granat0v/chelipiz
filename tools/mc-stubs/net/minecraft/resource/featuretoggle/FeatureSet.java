package net.minecraft.resource.featuretoggle;

import it.unimi.dsi.fastutil.HashCommon;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;

public final class FeatureSet {
	private static FeatureSet EMPTY;
	public static int MAX_FEATURE_FLAGS;
	private FeatureUniverse universe;
	private long featuresMask;
	public FeatureSet(FeatureUniverse universe, long featuresMask) { throw new UnsupportedOperationException(); }
	static FeatureSet of(FeatureUniverse universe, Collection<FeatureFlag> features) { throw new UnsupportedOperationException(); }
	public static FeatureSet empty() { throw new UnsupportedOperationException(); }
	public static FeatureSet of(FeatureFlag feature) { throw new UnsupportedOperationException(); }
	public static FeatureSet of(FeatureFlag feature1, FeatureFlag... features) { throw new UnsupportedOperationException(); }
	private static long combineMask(FeatureUniverse universe, long featuresMask, Iterable<FeatureFlag> newFeatures) { throw new UnsupportedOperationException(); }
	public boolean contains(FeatureFlag feature) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean isSubsetOf(FeatureSet features) { throw new UnsupportedOperationException(); }
	public boolean intersects(FeatureSet features) { throw new UnsupportedOperationException(); }
	public FeatureSet combine(FeatureSet features) { throw new UnsupportedOperationException(); }
	public FeatureSet subtract(FeatureSet features) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public FeatureSet() {}
}
