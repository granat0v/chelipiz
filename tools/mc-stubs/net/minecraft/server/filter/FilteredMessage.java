package net.minecraft.server.filter;

import net.minecraft.network.message.FilterMask;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public record FilteredMessage(String raw, FilterMask mask) {
	public static FilteredMessage EMPTY;
	public static FilteredMessage permitted(String raw) { throw new UnsupportedOperationException(); }
	public static FilteredMessage censored(String raw) { throw new UnsupportedOperationException(); }
	public String filter() { throw new UnsupportedOperationException(); }
	public String getString() { throw new UnsupportedOperationException(); }
	public boolean isFiltered() { throw new UnsupportedOperationException(); }
}
