package net.minecraft.client.session.telemetry;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.util.UUID;

public class WorldSession {
	private UUID sessionId;
	private TelemetrySender sender;
	private WorldLoadedEvent worldLoadedEvent;
	private WorldUnloadedEvent worldUnloadedEvent;
	private PerformanceMetricsEvent performanceMetricsEvent;
	private WorldLoadTimesEvent worldLoadTimesEvent;
	public WorldSession(TelemetrySender sender, boolean newWorld, Duration worldLoadTime, String minigameName) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void setGameMode(GameMode gameMode, boolean hardcore) { throw new UnsupportedOperationException(); }
	public void setBrand(String brand) { throw new UnsupportedOperationException(); }
	public void setTick(long tick) { throw new UnsupportedOperationException(); }
	public void onLoad() { throw new UnsupportedOperationException(); }
	public void onUnload() { throw new UnsupportedOperationException(); }
	public void onAdvancementMade(World world, AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	public WorldSession() {}
}
