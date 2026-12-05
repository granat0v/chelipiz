package net.minecraft.village;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.util.Uuids;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.random.Random;
import java.util.*;
import java.util.function.DoublePredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class VillagerGossips {
	public static Codec<VillagerGossips> CODEC;
	public static int MAX_GOSSIP_ENTRIES;
	private Map<UUID, VillagerGossips.Reputation> entityReputation;
	public VillagerGossips() { throw new UnsupportedOperationException(); }
	public VillagerGossips(List<VillagerGossips.GossipEntry> gossips) { throw new UnsupportedOperationException(); }
	public Map<UUID, Object2IntMap<VillagerGossipType>> getEntityReputationAssociatedGossips() { throw new UnsupportedOperationException(); }
	public void decay() { throw new UnsupportedOperationException(); }
	private Stream<VillagerGossips.GossipEntry> entries() { throw new UnsupportedOperationException(); }
	private Collection<VillagerGossips.GossipEntry> pickGossips(Random random, int count) { throw new UnsupportedOperationException(); }
	private VillagerGossips.Reputation getOrCreateReputation(UUID target) { throw new UnsupportedOperationException(); }
	public void shareGossipFrom(VillagerGossips from, Random random, int count) { throw new UnsupportedOperationException(); }
	public int getReputationFor(UUID target, Predicate<VillagerGossipType> gossipTypeFilter) { throw new UnsupportedOperationException(); }
	public long getReputationCount(VillagerGossipType type, DoublePredicate predicate) { throw new UnsupportedOperationException(); }
	public void startGossip(UUID target, VillagerGossipType type, int value) { throw new UnsupportedOperationException(); }
	public void removeGossip(UUID target, VillagerGossipType type, int value) { throw new UnsupportedOperationException(); }
	public void remove(UUID target, VillagerGossipType type) { throw new UnsupportedOperationException(); }
	public void remove(VillagerGossipType type) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void add(VillagerGossips gossips) { throw new UnsupportedOperationException(); }
	private static int max(int left, int right) { throw new UnsupportedOperationException(); }
	private int mergeReputation(VillagerGossipType type, int left, int right) { throw new UnsupportedOperationException(); }
	public VillagerGossips copy() { throw new UnsupportedOperationException(); }
	record GossipEntry(UUID target, VillagerGossipType type, int value) {
		public static Codec<VillagerGossips.GossipEntry> CODEC;
		public int getValue() { throw new UnsupportedOperationException(); }
	}
	static class Reputation {
		public Object2IntMap<VillagerGossipType> associatedGossip;
		public int getValueFor(Predicate<VillagerGossipType> gossipTypeFilter) { throw new UnsupportedOperationException(); }
		public Stream<VillagerGossips.GossipEntry> entriesFor(UUID target) { throw new UnsupportedOperationException(); }
		public void decay() { throw new UnsupportedOperationException(); }
		public boolean isObsolete() { throw new UnsupportedOperationException(); }
		public void clamp(VillagerGossipType gossipType) { throw new UnsupportedOperationException(); }
		public void remove(VillagerGossipType gossipType) { throw new UnsupportedOperationException(); }
	}
}
