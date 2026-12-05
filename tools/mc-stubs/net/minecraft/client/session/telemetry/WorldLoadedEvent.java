package net.minecraft.client.session.telemetry;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;

public class WorldLoadedEvent {
	private boolean sent;
	private TelemetryEventProperty.GameMode gameMode;
	private String brand;
	private String minigameName;
	public WorldLoadedEvent(String minigameName) { throw new UnsupportedOperationException(); }
	public void putServerType(PropertyMap.Builder builder) { throw new UnsupportedOperationException(); }
	private TelemetryEventProperty.ServerType getServerType() { throw new UnsupportedOperationException(); }
	public boolean send(TelemetrySender sender) { throw new UnsupportedOperationException(); }
	public void setGameMode(GameMode gameMode, boolean hardcore) { throw new UnsupportedOperationException(); }
	public void setBrand(String brand) { throw new UnsupportedOperationException(); }
	public WorldLoadedEvent() {}
}
