package net.minecraft.server.world;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import net.minecraft.util.math.ChunkPos;

public class SimulationDistanceLevelPropagator extends ChunkPosDistanceLevelPropagator {
	public static int BASE_LEVEL;
	protected Long2ByteMap levels;
	private ChunkTicketManager ticketManager;
	public SimulationDistanceLevelPropagator(ChunkTicketManager ticketManager) { throw new UnsupportedOperationException(); }
	protected int getInitialLevel(long id) { throw new UnsupportedOperationException(); }
	public int getLevel(ChunkPos pos) { throw new UnsupportedOperationException(); }
	protected int getLevel(long id) { throw new UnsupportedOperationException(); }
	protected void setLevel(long id, int level) { throw new UnsupportedOperationException(); }
	public void updateLevels() { throw new UnsupportedOperationException(); }
	public SimulationDistanceLevelPropagator() {}
}
