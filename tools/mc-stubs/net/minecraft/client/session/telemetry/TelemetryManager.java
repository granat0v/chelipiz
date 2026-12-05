package net.minecraft.client.session.telemetry;

import com.google.common.base.Suppliers;
import com.mojang.authlib.minecraft.TelemetrySession;
import com.mojang.authlib.minecraft.UserApiService;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class TelemetryManager implements AutoCloseable {
	private static AtomicInteger NEXT_WORKER_ID;
	private static Executor EXECUTOR;
	private MinecraftClient client;
	private UserApiService userApiService;
	private PropertyMap propertyMap;
	private Path logDirectory;
	private CompletableFuture<Optional<TelemetryLogManager>> logManager;
	private Supplier<TelemetrySender> lazySenderSupplier;
	public TelemetryManager(MinecraftClient client, UserApiService userApiService, Session session) { throw new UnsupportedOperationException(); }
	public WorldSession createWorldSession(boolean newWorld, Duration worldLoadTime, String minigameName) { throw new UnsupportedOperationException(); }
	public TelemetrySender getSender() { throw new UnsupportedOperationException(); }
	private TelemetrySender computeSender() { throw new UnsupportedOperationException(); }
	public Path getLogManager() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public TelemetryManager() {}
}
