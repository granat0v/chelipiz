package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.thread.ThreadExecutor;
import java.util.concurrent.locks.LockSupport;

public class SoundExecutor extends ThreadExecutor<Runnable> {
	private Thread thread;
	private boolean stopped;
	public SoundExecutor() { throw new UnsupportedOperationException(); }
	private Thread createThread() { throw new UnsupportedOperationException(); }
	public Runnable createTask(Runnable runnable) { throw new UnsupportedOperationException(); }
	public void send(Runnable runnable) { throw new UnsupportedOperationException(); }
	protected boolean canExecute(Runnable task) { throw new UnsupportedOperationException(); }
	protected Thread getThread() { throw new UnsupportedOperationException(); }
	private void waitForStop() { throw new UnsupportedOperationException(); }
	protected void waitForTasks() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void restart() { throw new UnsupportedOperationException(); }
}
