package net.minecraft.server.command;

import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.logging.LogUtils;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.chase.ChaseClient;
import net.minecraft.server.chase.ChaseServer;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;

public class ChaseCommand {
	private static Logger LOGGER;
	private static String LOCALHOST;
	private static String BIND_ALL;
	private static int DEFAULT_PORT;
	private static int INTERVAL;
	public static BiMap<String, RegistryKey<World>> DIMENSIONS;
	private static ChaseServer server;
	private static ChaseClient client;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int stop(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static boolean isRunning(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int startServer(ServerCommandSource source, String ip, int port) { throw new UnsupportedOperationException(); }
	private static int startClient(ServerCommandSource source, String ip, int port) { throw new UnsupportedOperationException(); }
}
