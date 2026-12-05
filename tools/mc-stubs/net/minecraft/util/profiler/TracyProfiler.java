package net.minecraft.util.profiler;

import com.mojang.jtracy.Plot;
import com.mojang.jtracy.TracyClient;
import com.mojang.jtracy.Zone;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import org.slf4j.Logger;
import java.lang.StackWalker.Option;
import java.lang.StackWalker.StackFrame;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class TracyProfiler implements Profiler {
	private static Logger LOGGER;
	private static StackWalker STACK_WALKER;
	private List<Zone> zones;
	private Map<String, TracyProfiler.Marker> markers;
	private String threadName;
	public void startTick() { throw new UnsupportedOperationException(); }
	public void endTick() { throw new UnsupportedOperationException(); }
	public void push(String location) { throw new UnsupportedOperationException(); }
	public void push(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
	public void pop() { throw new UnsupportedOperationException(); }
	public void swap(String location) { throw new UnsupportedOperationException(); }
	public void swap(Supplier<String> locationGetter) { throw new UnsupportedOperationException(); }
	public void markSampleType(SampleType type) { throw new UnsupportedOperationException(); }
	public void visit(String marker, int num) { throw new UnsupportedOperationException(); }
	public void visit(Supplier<String> markerGetter, int num) { throw new UnsupportedOperationException(); }
	private Zone getCurrentZone() { throw new UnsupportedOperationException(); }
	public void addZoneText(String label) { throw new UnsupportedOperationException(); }
	public void addZoneValue(long value) { throw new UnsupportedOperationException(); }
	public void setZoneColor(int color) { throw new UnsupportedOperationException(); }
	static final class Marker {
		private Plot plot;
		private int count;
		public Marker(String name) { throw new UnsupportedOperationException(); }
		void setCount(int count) { throw new UnsupportedOperationException(); }
		void increment(int delta) { throw new UnsupportedOperationException(); }
		public Marker() {}
	}
}
