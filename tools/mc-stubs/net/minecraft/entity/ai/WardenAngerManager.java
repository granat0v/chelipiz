package net.minecraft.entity.ai;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Streams;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Angriness;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Uuids;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class WardenAngerManager {
	protected static int UPDATE_TIMER_MAX;
	protected static int MAX_ANGER;
	private static int ANGER_DECREASE_PER_TICK;
	private static Codec<Pair<UUID, Integer>> SUSPECT_CODEC;
	private Predicate<Entity> suspectPredicate;
	protected ArrayList<Entity> suspects;
	private SuspectComparator suspectComparator;
	protected Object2IntMap<Entity> suspectsToAngerLevel;
	protected Object2IntMap<UUID> suspectUuidsToAngerLevel;
	private int updateTimer;
	public int primeAnger;
	public static Codec<WardenAngerManager> createCodec(Predicate<Entity> suspectPredicate) { throw new UnsupportedOperationException(); }
	public WardenAngerManager(Predicate<Entity> suspectPredicate, List<Pair<UUID, Integer>> suspectUuidsToAngerLevel) { throw new UnsupportedOperationException(); }
	private List<Pair<UUID, Integer>> getSuspects() { throw new UnsupportedOperationException(); }
	public void tick(ServerWorld world, Predicate<Entity> suspectPredicate) { throw new UnsupportedOperationException(); }
	private void updatePrimeAnger() { throw new UnsupportedOperationException(); }
	private void updateSuspectsMap(ServerWorld world) { throw new UnsupportedOperationException(); }
	public int increaseAngerAt(Entity entity, int amount) { throw new UnsupportedOperationException(); }
	public void removeSuspect(Entity entity) { throw new UnsupportedOperationException(); }
	private Entity getPrimeSuspectInternal() { throw new UnsupportedOperationException(); }
	public int getAngerFor(Entity entity) { throw new UnsupportedOperationException(); }
	public Optional<LivingEntity> getPrimeSuspect() { throw new UnsupportedOperationException(); }
	protected record SuspectComparator(WardenAngerManager angerManagement) implements Comparator<Entity> {
		public int compare(Entity entity, Entity other) { throw new UnsupportedOperationException(); }
	}
	public WardenAngerManager() {}
}
