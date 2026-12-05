package net.minecraft.server.chase;

import com.mojang.logging.LogUtils;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ChaseCommand;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.apache.commons.io.IOUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ChaseClient {
	private static Logger LOGGER;
	private static int RETRY_INTERVAL_MS;
	private static int RETRY_INTERVAL_SECONDS;
	private String ip;
	private int port;
	private MinecraftServer minecraftServer;
	private boolean running;
	private Socket socket;
	private Thread thread;
	public ChaseClient(String ip, int port, MinecraftServer minecraftServer) { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	private void parseMessage(String message) { throw new UnsupportedOperationException(); }
	private void executeTeleportCommand(Scanner scanner) { throw new UnsupportedOperationException(); }
	private Optional<TeleportPos> getTeleportPos(Scanner scanner) { throw new UnsupportedOperationException(); }
	private void executeCommand(String command) { throw new UnsupportedOperationException(); }
	record TeleportPos(RegistryKey<World> dimension, Vec3d pos, Vec2f rot) {
	}
	public ChaseClient() {}
}
