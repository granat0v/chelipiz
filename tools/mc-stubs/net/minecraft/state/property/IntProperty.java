package net.minecraft.state.property;

import it.unimi.dsi.fastutil.ints.IntImmutableList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public final class IntProperty extends Property<Integer> {
	private IntImmutableList values;
	private int min;
	private int max;
	public IntProperty(String name, int min, int max) { throw new UnsupportedOperationException(); }
	public static IntProperty of(String name, int min, int max) { throw new UnsupportedOperationException(); }
	public List<Integer> getValues() { throw new UnsupportedOperationException(); }
	public Optional<Integer> parse(String name) { throw new UnsupportedOperationException(); }
	public String name(Integer value) { throw new UnsupportedOperationException(); }
	public int ordinal(Integer value) { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int computeHashCode() { throw new UnsupportedOperationException(); }
	public IntProperty() {}
}
