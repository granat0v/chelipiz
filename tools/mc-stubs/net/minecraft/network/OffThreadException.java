package net.minecraft.network;

public final class OffThreadException extends RuntimeException {
	public static OffThreadException INSTANCE;
	public OffThreadException() { throw new UnsupportedOperationException(); }
	public synchronized Throwable fillInStackTrace() { throw new UnsupportedOperationException(); }
}
