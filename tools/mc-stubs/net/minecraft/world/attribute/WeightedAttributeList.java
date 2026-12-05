package net.minecraft.world.attribute;

import it.unimi.dsi.fastutil.objects.Reference2DoubleArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2DoubleMap;
import it.unimi.dsi.fastutil.objects.Reference2DoubleMaps;
import net.minecraft.util.math.Interpolator;
import java.util.Objects;

public class WeightedAttributeList {
	private Reference2DoubleArrayMap<EnvironmentAttributeMap> entries;
	public void clear() { throw new UnsupportedOperationException(); }
	public WeightedAttributeList add(double weight, EnvironmentAttributeMap attributes) { throw new UnsupportedOperationException(); }
	public <Value>Value interpolate(EnvironmentAttribute<Value> attribute, Value defaultValue) { throw new UnsupportedOperationException(); }
}
