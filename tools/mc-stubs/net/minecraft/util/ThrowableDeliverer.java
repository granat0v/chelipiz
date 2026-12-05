package net.minecraft.util;

import org.jspecify.annotations.Nullable;

public class ThrowableDeliverer<T extends Throwable> {
	private T throwable;
	public void add(T throwable) { throw new UnsupportedOperationException(); }
	public void deliver() throws T { throw new UnsupportedOperationException(); }
}
