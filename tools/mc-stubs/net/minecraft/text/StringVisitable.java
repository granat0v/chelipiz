package net.minecraft.text;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.Unit;
import java.util.List;
import java.util.Optional;

public interface StringVisitable {
	public static final Optional<Unit> TERMINATE_VISIT = null;
	public static final StringVisitable EMPTY = null;
	<T>Optional<T> visit(Visitor<T> visitor);
	<T>Optional<T> visit(StyledVisitor<T> styledVisitor, Style style);
	static StringVisitable plain(String string) { throw new UnsupportedOperationException(); }
	static StringVisitable styled(String string, Style style) { throw new UnsupportedOperationException(); }
	static StringVisitable concat(StringVisitable... visitables) { throw new UnsupportedOperationException(); }
	static StringVisitable concat(List<? extends StringVisitable> visitables) { throw new UnsupportedOperationException(); }
	default String getString() { throw new UnsupportedOperationException(); }
	interface StyledVisitor<T> {
		Optional<T> accept(Style style, String asString);
	}
	interface Visitor<T> {
		Optional<T> accept(String asString);
	}
}
