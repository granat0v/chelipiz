package net.minecraft.server.world;

class TicketDistanceLevelPropagator extends ChunkPosDistanceLevelPropagator {
	private static int UNLOADED;
	private ChunkLevelManager levelManager;
	private ChunkTicketManager ticketManager;
	public TicketDistanceLevelPropagator(ChunkLevelManager levelManager, ChunkTicketManager ticketManager) { throw new UnsupportedOperationException(); }
	protected int getInitialLevel(long id) { throw new UnsupportedOperationException(); }
	protected int getLevel(long id) { throw new UnsupportedOperationException(); }
	protected void setLevel(long id, int level) { throw new UnsupportedOperationException(); }
	public int update(int distance) { throw new UnsupportedOperationException(); }
	public TicketDistanceLevelPropagator() {}
}
