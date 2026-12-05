package net.minecraft.command;

public record ExecutionFlags(byte flags) {
	public static ExecutionFlags NONE;
	private static byte SILENT;
	private static byte INSIDE_RETURN_RUN;
	private ExecutionFlags set(byte flag) { throw new UnsupportedOperationException(); }
	public boolean isSilent() { throw new UnsupportedOperationException(); }
	public ExecutionFlags setSilent() { throw new UnsupportedOperationException(); }
	public boolean isInsideReturnRun() { throw new UnsupportedOperationException(); }
	public ExecutionFlags setInsideReturnRun() { throw new UnsupportedOperationException(); }
}
