package net.minecraft.server;

import com.google.gson.JsonObject;
import org.jspecify.annotations.Nullable;

public abstract class ServerConfigEntry<T> {
	private T key;
	public ServerConfigEntry(T key) { throw new UnsupportedOperationException(); }
	public T getKey() { throw new UnsupportedOperationException(); }
	boolean isInvalid() { throw new UnsupportedOperationException(); }
	protected abstract void write(JsonObject json);
	public ServerConfigEntry() {}
}
