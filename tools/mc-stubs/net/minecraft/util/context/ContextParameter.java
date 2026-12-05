package net.minecraft.util.context;

import net.minecraft.util.Identifier;

public class ContextParameter<T> {
	private Identifier id;
	public ContextParameter(Identifier id) { throw new UnsupportedOperationException(); }
	public static <T>ContextParameter<T> of(String id) { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ContextParameter() {}
}
