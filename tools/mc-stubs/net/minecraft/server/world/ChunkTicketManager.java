package net.minecraft.server.world;

import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class ChunkTicketManager extends PersistentState {
	private static int DEFAULT_TICKETS_MAP_SIZE;
	private static Logger LOGGER;
	private static Codec<Pair<ChunkPos, ChunkTicket>> TICKET_POS_CODEC;
	public static Codec<ChunkTicketManager> CODEC;
	public static PersistentStateType<ChunkTicketManager> STATE_TYPE;
	private Long2ObjectOpenHashMap<List<ChunkTicket>> tickets;
	private Long2ObjectOpenHashMap<List<ChunkTicket>> savedTickets;
	private LongSet forcedChunks;
	private ChunkTicketManager.LevelUpdater loadingLevelUpdater;
	private ChunkTicketManager.LevelUpdater simulationLevelUpdater;
	public ChunkTicketManager(Long2ObjectOpenHashMap<List<ChunkTicket>> tickets, Long2ObjectOpenHashMap<List<ChunkTicket>> savedTickets) { throw new UnsupportedOperationException(); }
	public ChunkTicketManager() { throw new UnsupportedOperationException(); }
	private static ChunkTicketManager create(List<Pair<ChunkPos, ChunkTicket>> tickets) { throw new UnsupportedOperationException(); }
	private List<Pair<ChunkPos, ChunkTicket>> getTickets() { throw new UnsupportedOperationException(); }
	private void forEachTicket(BiConsumer<ChunkPos, ChunkTicket> ticketConsumer) { throw new UnsupportedOperationException(); }
	private static void forEachTicket(BiConsumer<ChunkPos, ChunkTicket> ticketConsumer, Long2ObjectOpenHashMap<List<ChunkTicket>> tickets) { throw new UnsupportedOperationException(); }
	public void promoteToRealTickets() { throw new UnsupportedOperationException(); }
	public void setLoadingLevelUpdater(ChunkTicketManager.LevelUpdater loadingLevelUpdater) { throw new UnsupportedOperationException(); }
	public void setSimulationLevelUpdater(ChunkTicketManager.LevelUpdater simulationLevelUpdater) { throw new UnsupportedOperationException(); }
	public boolean hasTickets() { throw new UnsupportedOperationException(); }
	public boolean shouldResetIdleTimeout() { throw new UnsupportedOperationException(); }
	public List<ChunkTicket> getTickets(long pos) { throw new UnsupportedOperationException(); }
	private List<ChunkTicket> getTicketsMutable(long pos) { throw new UnsupportedOperationException(); }
	public void addTicket(ChunkTicketType type, ChunkPos pos, int radius) { throw new UnsupportedOperationException(); }
	public void addTicket(ChunkTicket ticket, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public boolean addTicket(long pos, ChunkTicket ticket) { throw new UnsupportedOperationException(); }
	private static boolean ticketsEqual(ChunkTicket a, ChunkTicket b) { throw new UnsupportedOperationException(); }
	public int getLevel(long pos, boolean forSimulation) { throw new UnsupportedOperationException(); }
	private static int getLevel(List<ChunkTicket> tickets, boolean forSimulation) { throw new UnsupportedOperationException(); }
	private static ChunkTicket getActiveTicket(List<ChunkTicket> tickets, boolean forSimulation) { throw new UnsupportedOperationException(); }
	public void removeTicket(ChunkTicketType type, ChunkPos pos, int radius) { throw new UnsupportedOperationException(); }
	public void removeTicket(ChunkTicket ticket, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public boolean removeTicket(long pos, ChunkTicket ticket) { throw new UnsupportedOperationException(); }
	private void recomputeForcedChunks() { throw new UnsupportedOperationException(); }
	public String getDebugString(long pos, boolean forSimulation) { throw new UnsupportedOperationException(); }
	public void tick(ServerChunkLoadingManager chunkLoadingManager) { throw new UnsupportedOperationException(); }
	private boolean canTicketExpire(ServerChunkLoadingManager chunkLoadingManager, ChunkTicket ticket, long pos) { throw new UnsupportedOperationException(); }
	public void shutdown() { throw new UnsupportedOperationException(); }
	public void removeTicketsIf(ChunkTicketManager.TicketPredicate predicate, Long2ObjectOpenHashMap<List<ChunkTicket>> transferTo) { throw new UnsupportedOperationException(); }
	public void updateLevel(int level, ChunkTicketType type) { throw new UnsupportedOperationException(); }
	public boolean setChunkForced(ChunkPos pos, boolean forced) { throw new UnsupportedOperationException(); }
	public LongSet getForcedChunks() { throw new UnsupportedOperationException(); }
	private LongSet getAllChunksMatching(Predicate<ChunkTicket> predicate) { throw new UnsupportedOperationException(); }
	public interface LevelUpdater {
		void update(long pos, int level, boolean added);
	}
	public interface TicketPredicate {
		boolean test(ChunkTicket ticket, long pos);
	}
}
