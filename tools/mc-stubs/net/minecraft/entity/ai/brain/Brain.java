package net.minecraft.entity.ai.brain;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.MultiTickTask;
import net.minecraft.entity.ai.brain.task.Task;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Brain<E> {
	static Logger LOGGER;
	private static int ACTIVITY_REFRESH_COOLDOWN;
	private Supplier<Codec<Brain<E>>> codecSupplier;
	private Map<MemoryModuleType<?>, Optional<? extends Memory<?>>> memories;
	private Map<SensorType<? extends Sensor<? super E>>, Sensor<? super E>> sensors;
	private Map<Integer, Map<Activity, Set<Task<? super E>>>> tasks;
	private EnvironmentAttribute<Activity> schedule;
	private Map<Activity, Set<Pair<MemoryModuleType<?>, MemoryModuleState>>> requiredActivityMemories;
	private Map<Activity, Set<MemoryModuleType<?>>> forgettingActivityMemories;
	private Set<Activity> coreActivities;
	private Set<Activity> possibleActivities;
	private Activity defaultActivity;
	private long activityStartTime;
	public static <E extends LivingEntity>Brain.Profile<E> createProfile(Collection<? extends MemoryModuleType<?>> memoryModules, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors) { throw new UnsupportedOperationException(); }
	public static <E extends LivingEntity>Codec<Brain<E>> createBrainCodec(Collection<? extends MemoryModuleType<?>> memoryModules, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors) { throw new UnsupportedOperationException(); }
	public Brain(Collection<? extends MemoryModuleType<?>> memories, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors, ImmutableList<Brain.MemoryEntry<?>> memoryEntries, Supplier<Codec<Brain<E>>> codecSupplier) { throw new UnsupportedOperationException(); }
	public <T>DataResult<T> encode(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	Stream<Brain.MemoryEntry<?>> streamMemories() { throw new UnsupportedOperationException(); }
	public boolean hasMemoryModule(MemoryModuleType<?> type) { throw new UnsupportedOperationException(); }
	public void forgetAll() { throw new UnsupportedOperationException(); }
	public <U>void forget(MemoryModuleType<U> type) { throw new UnsupportedOperationException(); }
	public <U>void remember(MemoryModuleType<U> type, U value) { throw new UnsupportedOperationException(); }
	public <U>void remember(MemoryModuleType<U> type, U value, long expiry) { throw new UnsupportedOperationException(); }
	public <U>void remember(MemoryModuleType<U> type, Optional<? extends U> value) { throw new UnsupportedOperationException(); }
	<U>void setMemory(MemoryModuleType<U> type, Optional<? extends Memory<?>> memory) { throw new UnsupportedOperationException(); }
	public <U>Optional<U> getOptionalRegisteredMemory(MemoryModuleType<U> type) { throw new UnsupportedOperationException(); }
	public <U>Optional<U> getOptionalMemory(MemoryModuleType<U> type) { throw new UnsupportedOperationException(); }
	public <U>long getMemoryExpiry(MemoryModuleType<U> type) { throw new UnsupportedOperationException(); }
	public Map<MemoryModuleType<?>, Optional<? extends Memory<?>>> getMemories() { throw new UnsupportedOperationException(); }
	public <U>boolean hasMemoryModuleWithValue(MemoryModuleType<U> type, U value) { throw new UnsupportedOperationException(); }
	public boolean isMemoryInState(MemoryModuleType<?> type, MemoryModuleState state) { throw new UnsupportedOperationException(); }
	public void setSchedule(EnvironmentAttribute<Activity> schedule) { throw new UnsupportedOperationException(); }
	public void setCoreActivities(Set<Activity> coreActivities) { throw new UnsupportedOperationException(); }
	public Set<Activity> getPossibleActivities() { throw new UnsupportedOperationException(); }
	public List<Task<? super E>> getRunningTasks() { throw new UnsupportedOperationException(); }
	public void resetPossibleActivities() { throw new UnsupportedOperationException(); }
	public Optional<Activity> getFirstPossibleNonCoreActivity() { throw new UnsupportedOperationException(); }
	public void doExclusively(Activity activity) { throw new UnsupportedOperationException(); }
	private void resetPossibleActivities(Activity except) { throw new UnsupportedOperationException(); }
	private void forgetIrrelevantMemories(Activity except) { throw new UnsupportedOperationException(); }
	public void refreshActivities(WorldEnvironmentAttributeAccess attributeAccess, long time, Vec3d pos) { throw new UnsupportedOperationException(); }
	public void resetPossibleActivities(List<Activity> activities) { throw new UnsupportedOperationException(); }
	public void setDefaultActivity(Activity activity) { throw new UnsupportedOperationException(); }
	public void setTaskList(Activity activity, int begin, ImmutableList<? extends Task<? super E>> list) { throw new UnsupportedOperationException(); }
	public void setTaskList(Activity activity, int begin, ImmutableList<? extends Task<? super E>> taskList, MemoryModuleType<?> memoryType) { throw new UnsupportedOperationException(); }
	public void setTaskList(Activity activity, ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexedTasks) { throw new UnsupportedOperationException(); }
	public void setTaskList(Activity activity, int begin, ImmutableList<? extends Task<? super E>> taskList, Set<Pair<MemoryModuleType<?>, MemoryModuleState>> requiredMemories) { throw new UnsupportedOperationException(); }
	public void setTaskList(Activity activity, ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexedTasks, Set<Pair<MemoryModuleType<?>, MemoryModuleState>> requiredMemories) { throw new UnsupportedOperationException(); }
	public void setTaskList(Activity activity, ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexedTasks, Set<Pair<MemoryModuleType<?>, MemoryModuleState>> requiredMemories, Set<MemoryModuleType<?>> forgettingMemories) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public boolean hasActivity(Activity activity) { throw new UnsupportedOperationException(); }
	public Brain<E> copy() { throw new UnsupportedOperationException(); }
	public void tick(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	private void tickSensors(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	private void tickMemories() { throw new UnsupportedOperationException(); }
	public void stopAllTasks(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	private void startTasks(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	private void updateTasks(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	private boolean canDoActivity(Activity activity) { throw new UnsupportedOperationException(); }
	private boolean isEmptyCollection(Object value) { throw new UnsupportedOperationException(); }
	ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexTaskList(int begin, ImmutableList<? extends Task<? super E>> taskList) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	static final class MemoryEntry<U> {
		private MemoryModuleType<U> type;
		private Optional<? extends Memory<U>> data;
		static <U>Brain.MemoryEntry<U> of(MemoryModuleType<U> type, Optional<? extends Memory<?>> data) { throw new UnsupportedOperationException(); }
		public MemoryEntry(MemoryModuleType<U> type, Optional<? extends Memory<U>> data) { throw new UnsupportedOperationException(); }
		void apply(Brain<?> brain) { throw new UnsupportedOperationException(); }
		public <T>void serialize(DynamicOps<T> ops, RecordBuilder<T> builder) { throw new UnsupportedOperationException(); }
		public MemoryEntry() {}
	}
	public static final class Profile<E> {
		private Collection<? extends MemoryModuleType<?>> memoryModules;
		private Collection<? extends SensorType<? extends Sensor<? super E>>> sensors;
		private Codec<Brain<E>> codec;
		public Profile(Collection<? extends MemoryModuleType<?>> memoryModules, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors) { throw new UnsupportedOperationException(); }
		public Brain<E> deserialize(Dynamic<?> data) { throw new UnsupportedOperationException(); }
		public Profile() {}
	}
	public Brain() {}
}
