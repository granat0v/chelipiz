package net.minecraft.world.timer;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.google.common.primitives.UnsignedLong;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtOps;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Stream;

public class Timer<T> {
	private static Logger LOGGER;
	private static String KEY_CALLBACK;
	private static String KEY_NAME;
	private static String KEY_TRIGGER_TIME;
	private TimerCallbackSerializer<T> callbackSerializer;
	private Queue<Timer.Event<T>> events;
	private UnsignedLong eventCounter;
	private Table<String, Long, Timer.Event<T>> eventsByName;
	private static <T>Comparator<Timer.Event<T>> createEventComparator() { throw new UnsupportedOperationException(); }
	public Timer(TimerCallbackSerializer<T> callbackSerializer, Stream<? extends Dynamic<?>> nbtStream) { throw new UnsupportedOperationException(); }
	public Timer(TimerCallbackSerializer<T> callbackSerializer) { throw new UnsupportedOperationException(); }
	public void processEvents(T server, long time) { throw new UnsupportedOperationException(); }
	public void setEventIfAbsent(String name, long triggerTime, TimerCallback<T> callback) { throw new UnsupportedOperationException(); }
	public int remove(String name) { throw new UnsupportedOperationException(); }
	public Set<String> getEventNames() { throw new UnsupportedOperationException(); }
	private void addEvent(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private NbtCompound serialize(Timer.Event<T> event) { throw new UnsupportedOperationException(); }
	public NbtList toNbt() { throw new UnsupportedOperationException(); }
	public static class Event<T> {
		public long triggerTime;
		public UnsignedLong id;
		public String name;
		public TimerCallback<T> callback;
		public Event(long triggerTime, UnsignedLong id, String name, TimerCallback<T> callback) { throw new UnsupportedOperationException(); }
		public Event() {}
	}
	public Timer() {}
}
