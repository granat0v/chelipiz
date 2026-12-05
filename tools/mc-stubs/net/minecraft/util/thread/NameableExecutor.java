package net.minecraft.util.thread;

import com.mojang.jtracy.TracyClient;
import com.mojang.jtracy.Zone;
import net.minecraft.SharedConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public record NameableExecutor(ExecutorService service) implements Executor {
	public Executor named(String name) { throw new UnsupportedOperationException(); }
	public void execute(Runnable runnable) { throw new UnsupportedOperationException(); }
	public void shutdown(long time, TimeUnit unit) { throw new UnsupportedOperationException(); }
	private static Runnable wrapForTracy(Runnable runnable) { throw new UnsupportedOperationException(); }
}
