package net.minecraft.util.crash;

public class CrashException extends RuntimeException {
	private CrashReport report;
	public CrashException(CrashReport report) { throw new UnsupportedOperationException(); }
	public CrashReport getReport() { throw new UnsupportedOperationException(); }
	public Throwable getCause() { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public CrashException() {}
}
