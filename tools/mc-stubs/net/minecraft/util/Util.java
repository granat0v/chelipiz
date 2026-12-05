package net.minecraft.util;

import com.google.common.base.Ticker;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.util.concurrent.MoreExecutors;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.jtracy.TracyClient;
import com.mojang.jtracy.Zone;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.Reference2IntMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceImmutableList;
import it.unimi.dsi.fastutil.objects.ReferenceList;
import net.minecraft.Bootstrap;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.Schemas;
import net.minecraft.registry.Registry;
import net.minecraft.state.property.Property;
import net.minecraft.util.annotation.SuppressLinter;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.crash.ReportType;
import net.minecraft.util.function.CharPredicate;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.thread.NameableExecutor;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.spi.FileSystemProvider;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class Util {
	static Logger LOGGER;
	private static int MAX_PARALLELISM;
	private static int BACKUP_ATTEMPTS;
	private static long BREAKPOINT_DETECTION_THRESHOLD_MS;
	private static long QUEUE_POLL_TIMEOUT_MS;
	private static int LINEAR_SEARCH_THRESHOLD;
	private static String MAX_BG_THREADS_PROPERTY;
	private static NameableExecutor MAIN_WORKER_EXECUTOR;
	private static NameableExecutor IO_WORKER_EXECUTOR;
	private static NameableExecutor DOWNLOAD_WORKER_EXECUTOR;
	private static DateTimeFormatter DATE_TIME_FORMATTER;
	private static Set<String> SUPPORTED_URI_PROTOCOLS;
	public static int CPU_COUNT;
	public static long NANOS_PER_MILLI;
	public static TimeSupplier.Nanoseconds nanoTimeSupplier;
	public static Ticker TICKER;
	public static java.util.UUID NIL_UUID;
	public static FileSystemProvider JAR_FILE_SYSTEM_PROVIDER;
	private static Consumer<String> missingBreakpointHandler;
	public static <K, V>Collector<Entry<? extends K, ? extends V>, ?, Map<K, V>> toMap() { throw new UnsupportedOperationException(); }
	public static <T>Collector<T, ?, List<T>> toArrayList() { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>String getValueAsString(Property<T> property, Object value) { throw new UnsupportedOperationException(); }
	public static String createTranslationKey(String type, Identifier id) { throw new UnsupportedOperationException(); }
	public static long getMeasuringTimeMs() { throw new UnsupportedOperationException(); }
	public static long getMeasuringTimeNano() { throw new UnsupportedOperationException(); }
	public static long getEpochTimeMs() { throw new UnsupportedOperationException(); }
	public static String getFormattedCurrentTime() { throw new UnsupportedOperationException(); }
	private static NameableExecutor createWorker(String name) { throw new UnsupportedOperationException(); }
	public static int getAvailableBackgroundThreads() { throw new UnsupportedOperationException(); }
	private static int getMaxBackgroundThreads() { throw new UnsupportedOperationException(); }
	public static NameableExecutor getMainWorkerExecutor() { throw new UnsupportedOperationException(); }
	public static NameableExecutor getIoWorkerExecutor() { throw new UnsupportedOperationException(); }
	public static NameableExecutor getDownloadWorkerExecutor() { throw new UnsupportedOperationException(); }
	public static void shutdownExecutors() { throw new UnsupportedOperationException(); }
	private static NameableExecutor createIoWorker(String namePrefix, boolean daemon) { throw new UnsupportedOperationException(); }
	public static void throwUnchecked(Throwable t) { throw new UnsupportedOperationException(); }
	private static void uncaughtExceptionHandler(Thread thread, Throwable t) { throw new UnsupportedOperationException(); }
	public static Type<?> getChoiceType(TypeReference typeReference, String id) { throw new UnsupportedOperationException(); }
	private static Type<?> getChoiceTypeInternal(TypeReference typeReference, String id) { throw new UnsupportedOperationException(); }
	public static void runInNamedZone(Runnable runnable, String name) { throw new UnsupportedOperationException(); }
	public static <T>String registryValueToString(Registry<T> registry, T value) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> and() { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> and(Predicate<? super T> a) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d, Predicate<? super T> e) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> and(Predicate<? super T>... predicates) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> allOf(List<? extends Predicate<? super T>> predicates) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> or() { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> or(Predicate<? super T> a) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d, Predicate<? super T> e) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> or(Predicate<? super T>... predicates) { throw new UnsupportedOperationException(); }
	public static <T>Predicate<T> anyOf(List<? extends Predicate<? super T>> predicates) { throw new UnsupportedOperationException(); }
	public static <T>boolean isSymmetrical(int width, int height, List<T> list) { throw new UnsupportedOperationException(); }
	public static int nextCapacity(int current, int min) { throw new UnsupportedOperationException(); }
	public static DateTimeFormatter getDefaultLocaleFormatter(FormatStyle style) { throw new UnsupportedOperationException(); }
	public static OperatingSystem getOperatingSystem() { throw new UnsupportedOperationException(); }
	public static boolean isOnAarch64() { throw new UnsupportedOperationException(); }
	public static URI validateUri(String uri) throws URISyntaxException { throw new UnsupportedOperationException(); }
	public static <T>T next(Iterable<T> iterable, T object) { throw new UnsupportedOperationException(); }
	public static <T>T previous(Iterable<T> iterable, T object) { throw new UnsupportedOperationException(); }
	public static <T>T make(Supplier<T> factory) { throw new UnsupportedOperationException(); }
	public static <T>T make(T object, Consumer<? super T> initializer) { throw new UnsupportedOperationException(); }
	public static <K extends Enum<K>, V>Map<K, V> mapEnum(Class<K> enumClass, Function<K, V> mapper) { throw new UnsupportedOperationException(); }
	public static <K, V1, V2>Map<K, V2> transformMapValues(Map<K, V1> map, Function<? super V1, V2> transformer) { throw new UnsupportedOperationException(); }
	public static <K, V1, V2>Map<K, V2> transformMapValuesLazy(Map<K, V1> map, com.google.common.base.Function<V1, V2> transformer) { throw new UnsupportedOperationException(); }
	public static <V>CompletableFuture<List<V>> combineSafe(List<? extends CompletableFuture<V>> futures) { throw new UnsupportedOperationException(); }
	public static <V>CompletableFuture<List<V>> combine(List<? extends CompletableFuture<? extends V>> futures) { throw new UnsupportedOperationException(); }
	public static <V>CompletableFuture<List<V>> combineCancellable(List<? extends CompletableFuture<? extends V>> futures) { throw new UnsupportedOperationException(); }
	private static <V>CompletableFuture<List<V>> combine(List<? extends CompletableFuture<? extends V>> futures, Consumer<Throwable> exceptionHandler) { throw new UnsupportedOperationException(); }
	public static <T>Optional<T> ifPresentOrElse(Optional<T> optional, Consumer<T> presentAction, Runnable elseAction) { throw new UnsupportedOperationException(); }
	public static <T>Supplier<T> debugSupplier(Supplier<T> supplier, Supplier<String> messageSupplier) { throw new UnsupportedOperationException(); }
	public static Runnable debugRunnable(Runnable runnable, Supplier<String> messageSupplier) { throw new UnsupportedOperationException(); }
	public static void logErrorOrPause(String message) { throw new UnsupportedOperationException(); }
	public static void logErrorOrPause(String message, Throwable throwable) { throw new UnsupportedOperationException(); }
	public static <T extends Throwable>T getFatalOrPause(T t) { throw new UnsupportedOperationException(); }
	public static void setMissingBreakpointHandler(Consumer<String> handler) { throw new UnsupportedOperationException(); }
	private static void pause(String message) { throw new UnsupportedOperationException(); }
	public static String getInnermostMessage(Throwable t) { throw new UnsupportedOperationException(); }
	public static <T>T getRandom(T[] array, Random random) { throw new UnsupportedOperationException(); }
	public static int getRandom(int[] array, Random random) { throw new UnsupportedOperationException(); }
	public static <T>T getRandom(List<T> list, Random random) { throw new UnsupportedOperationException(); }
	public static <T>Optional<T> getRandomOrEmpty(List<T> list, Random random) { throw new UnsupportedOperationException(); }
	private static BooleanSupplier renameTask(Path src, Path dest) { throw new UnsupportedOperationException(); }
	private static BooleanSupplier deleteTask(Path path) { throw new UnsupportedOperationException(); }
	private static BooleanSupplier deletionVerifyTask(Path path) { throw new UnsupportedOperationException(); }
	private static BooleanSupplier existenceCheckTask(Path path) { throw new UnsupportedOperationException(); }
	private static boolean attemptTasks(BooleanSupplier... tasks) { throw new UnsupportedOperationException(); }
	private static boolean attemptTasks(int retries, String taskName, BooleanSupplier... tasks) { throw new UnsupportedOperationException(); }
	public static void backupAndReplace(Path current, Path newPath, Path backup) { throw new UnsupportedOperationException(); }
	public static boolean backupAndReplace(Path current, Path newPath, Path backup, boolean noRestoreOnFail) { throw new UnsupportedOperationException(); }
	public static int moveCursor(String string, int cursor, int delta) { throw new UnsupportedOperationException(); }
	public static Consumer<String> addPrefix(String prefix, Consumer<String> consumer) { throw new UnsupportedOperationException(); }
	public static DataResult<int[]> decodeFixedLengthIntArray(IntStream stream, int length) { throw new UnsupportedOperationException(); }
	public static DataResult<long[]> decodeFixedLengthArray(LongStream stream, int length) { throw new UnsupportedOperationException(); }
	public static <T>DataResult<List<T>> decodeFixedLengthList(List<T> list, int length) { throw new UnsupportedOperationException(); }
	public static void startTimerHack() { throw new UnsupportedOperationException(); }
	public static void relativeCopy(Path src, Path dest, Path toCopy) throws IOException { throw new UnsupportedOperationException(); }
	public static String replaceInvalidChars(String string, CharPredicate predicate) { throw new UnsupportedOperationException(); }
	public static <K, V>CachedMapper<K, V> cachedMapper(Function<K, V> mapper) { throw new UnsupportedOperationException(); }
	public static <T, R>Function<T, R> memoize(Function<T, R> function) { throw new UnsupportedOperationException(); }
	public static <T, U, R>BiFunction<T, U, R> memoize(BiFunction<T, U, R> biFunction) { throw new UnsupportedOperationException(); }
	public static <T>List<T> copyShuffled(Stream<T> stream, Random random) { throw new UnsupportedOperationException(); }
	public static IntArrayList shuffle(IntStream stream, Random random) { throw new UnsupportedOperationException(); }
	public static <T>List<T> copyShuffled(T[] array, Random random) { throw new UnsupportedOperationException(); }
	public static <T>List<T> copyShuffled(ObjectArrayList<T> source, Random random) { throw new UnsupportedOperationException(); }
	public static <T>void shuffle(List<T> list, Random random) { throw new UnsupportedOperationException(); }
	public static <T>CompletableFuture<T> waitAndApply(Function<Executor, CompletableFuture<T>> resultFactory) { throw new UnsupportedOperationException(); }
	public static <T>T waitAndApply(Function<Executor, T> resultFactory, Predicate<T> donePredicate) { throw new UnsupportedOperationException(); }
	public static <T>ToIntFunction<T> lastIndexGetter(List<T> values) { throw new UnsupportedOperationException(); }
	public static <T>ToIntFunction<T> lastIdentityIndexGetter(List<T> values) { throw new UnsupportedOperationException(); }
	public static <A, B>Typed<B> apply(Typed<A> typed, Type<B> type, UnaryOperator<Dynamic<?>> modifier) { throw new UnsupportedOperationException(); }
	public static <T>Typed<T> readTyped(Type<T> type, Dynamic<?> value) { throw new UnsupportedOperationException(); }
	public static <T>Typed<T> readTyped(Type<T> type, Dynamic<?> value, boolean allowPartial) { throw new UnsupportedOperationException(); }
	public static <T>List<T> withAppended(List<T> list, T valueToAppend) { throw new UnsupportedOperationException(); }
	public static <T>List<T> withPrepended(T valueToPrepend, List<T> list) { throw new UnsupportedOperationException(); }
	public static <K, V>Map<K, V> mapWith(Map<K, V> map, K keyToAppend, V valueToAppend) { throw new UnsupportedOperationException(); }
	public enum OperatingSystem {
		LINUX, SOLARIS, WINDOWS, OSX, UNKNOWN;
		OperatingSystem() {}
		private String name;
		OperatingSystem(String name) { throw new UnsupportedOperationException(); }
		public void open(URI uri) { throw new UnsupportedOperationException(); }
		public void open(File file) { throw new UnsupportedOperationException(); }
		public void open(Path path) { throw new UnsupportedOperationException(); }
		protected String[] getURIOpenCommand(URI uri) { throw new UnsupportedOperationException(); }
		public void open(String uri) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
	}
}
