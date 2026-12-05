package net.minecraft.server;

public class ServerTask implements Runnable {
	private int creationTicks;
	private Runnable runnable;
	public ServerTask(int creationTicks, Runnable runnable) { throw new UnsupportedOperationException(); }
	public int getCreationTicks() { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public ServerTask() {}
}
