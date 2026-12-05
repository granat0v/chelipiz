package net.minecraft.state.property;

import java.util.List;
import java.util.Optional;

public final class BooleanProperty extends Property<Boolean> {
	private static List<Boolean> VALUES;
	private static int TRUE_ORDINAL;
	private static int FALSE_ORDINAL;
	public BooleanProperty(String name) { throw new UnsupportedOperationException(); }
	public static BooleanProperty of(String name) { throw new UnsupportedOperationException(); }
	public List<Boolean> getValues() { throw new UnsupportedOperationException(); }
	public Optional<Boolean> parse(String name) { throw new UnsupportedOperationException(); }
	public String name(Boolean value) { throw new UnsupportedOperationException(); }
	public int ordinal(Boolean value) { throw new UnsupportedOperationException(); }
	public BooleanProperty() {}
}
