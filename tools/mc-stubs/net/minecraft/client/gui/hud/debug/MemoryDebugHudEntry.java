package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class MemoryDebugHudEntry implements DebugHudEntry {
	private static Identifier SECTION_ID;
	private AllocationRateCalculator allocationRateCalculator;
	public void render(DebugHudLines lines, World world, WorldChunk clientChunk, WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private static long toMegabytes(long bytes) { throw new UnsupportedOperationException(); }
	public boolean canShow(boolean reducedDebugInfo) { throw new UnsupportedOperationException(); }
	static class AllocationRateCalculator {
		private static int INTERVAL_MS;
		private static List<GarbageCollectorMXBean> GARBAGE_COLLECTORS;
		private long lastCalculated;
		private long lastAllocatedBytes;
		private long lastCollectionCount;
		private long allocationRate;
		long get(long allocatedBytes) { throw new UnsupportedOperationException(); }
		private static long getCollectionCount() { throw new UnsupportedOperationException(); }
	}
}
