package net.minecraft.test;

import com.google.common.collect.Lists;
import net.minecraft.text.Text;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

public class TimedTaskRunner {
	public GameTestState test;
	private List<TimedTask> tasks;
	private int tick;
	public TimedTaskRunner(GameTestState gameTest) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner createAndAdd(Runnable task) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner createAndAdd(long duration, Runnable task) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner expectMinDuration(int minDuration) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner createAndAddReported(Runnable task) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner expectMinDurationAndRun(int minDuration, Runnable task) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner expectMinDurationOrRun(int minDuration, Runnable task) { throw new UnsupportedOperationException(); }
	public void completeIfSuccessful() { throw new UnsupportedOperationException(); }
	public void fail(Supplier<TestException> exceptionSupplier) { throw new UnsupportedOperationException(); }
	public Trigger createAndAddTrigger() { throw new UnsupportedOperationException(); }
	public void runSilently(int currentTick) { throw new UnsupportedOperationException(); }
	public void runReported(int currentTick) { throw new UnsupportedOperationException(); }
	private void tryRun(Runnable task) { throw new UnsupportedOperationException(); }
	private void runTasks(int currentTick) { throw new UnsupportedOperationException(); }
	public class Trigger {
		private static int UNTRIGGERED_TICK;
		private int triggeredTick;
		void trigger(int currentTick) { throw new UnsupportedOperationException(); }
		public void checkTrigger() { throw new UnsupportedOperationException(); }
	}
	public TimedTaskRunner() {}
}
