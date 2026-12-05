package net.minecraft.client.resource;

import com.google.common.collect.ImmutableMap;
import com.google.common.math.LongMath;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2BooleanFunction;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.Profiler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.Reader;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class PeriodicNotificationManager extends SinglePreparationResourceReloader<Map<String, List<PeriodicNotificationManager.Entry>>> implements AutoCloseable {
	private static Codec<Map<String, List<PeriodicNotificationManager.Entry>>> CODEC;
	private static Logger LOGGER;
	private Identifier id;
	private Object2BooleanFunction<String> countryPredicate;
	private Timer timer;
	private PeriodicNotificationManager.NotifyTask task;
	public PeriodicNotificationManager(Identifier id, Object2BooleanFunction<String> countryPredicate) { throw new UnsupportedOperationException(); }
	protected Map<String, List<PeriodicNotificationManager.Entry>> prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	protected void apply(Map<String, List<PeriodicNotificationManager.Entry>> map, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void cancelTimer() { throw new UnsupportedOperationException(); }
	private long getPeriod(List<PeriodicNotificationManager.Entry> entries, long minDelay) { throw new UnsupportedOperationException(); }
	private long getMinDelay(List<PeriodicNotificationManager.Entry> entries) { throw new UnsupportedOperationException(); }
	public record Entry(long delay, long period, String title, String message) {
	}
	static class NotifyTask extends TimerTask {
		private MinecraftClient client;
		private List<PeriodicNotificationManager.Entry> entries;
		private long periodMs;
		private AtomicLong delayMs;
		public NotifyTask(List<PeriodicNotificationManager.Entry> entries, long minDelayMs, long periodMs) { throw new UnsupportedOperationException(); }
		public PeriodicNotificationManager.NotifyTask reload(List<PeriodicNotificationManager.Entry> newEntries, long period) { throw new UnsupportedOperationException(); }
		public void run() { throw new UnsupportedOperationException(); }
		public NotifyTask() {}
	}
	public PeriodicNotificationManager() {}
}
