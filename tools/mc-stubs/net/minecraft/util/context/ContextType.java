package net.minecraft.util.context;

import com.google.common.base.Joiner;
import com.google.common.collect.Sets;
import java.util.Set;

public class ContextType {
	private Set<ContextParameter<?>> required;
	private Set<ContextParameter<?>> allowed;
	public ContextType(Set<ContextParameter<?>> required, Set<ContextParameter<?>> allowed) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getRequired() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowed() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Set<ContextParameter<?>> required;
		private Set<ContextParameter<?>> allowed;
		public ContextType.Builder require(ContextParameter<?> parameter) { throw new UnsupportedOperationException(); }
		public ContextType.Builder allow(ContextParameter<?> parameter) { throw new UnsupportedOperationException(); }
		public ContextType build() { throw new UnsupportedOperationException(); }
	}
	public ContextType() {}
}
