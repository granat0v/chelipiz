package net.minecraft.server;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.mojang.authlib.ProfileLookupCallback;
import com.mojang.authlib.yggdrasil.ProfileNotFoundException;
import com.mojang.logging.LogUtils;
import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.dedicated.management.listener.BlankManagementListener;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Uuids;
import net.minecraft.util.WorldSavePath;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.util.*;

public class ServerConfigHandler {
	static Logger LOGGER;
	public static File BANNED_IPS_FILE;
	public static File BANNED_PLAYERS_FILE;
	public static File OPERATORS_FILE;
	public static File WHITE_LIST_FILE;
	static List<String> processSimpleListFile(File file, Map<String, String[]> valueMap) throws IOException { throw new UnsupportedOperationException(); }
	private static void lookupProfile(MinecraftServer server, Collection<String> playerNames, ProfileLookupCallback callback) { throw new UnsupportedOperationException(); }
	public static boolean convertBannedPlayers(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public static boolean convertBannedIps(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public static boolean convertOperators(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public static boolean convertWhitelist(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public static UUID getPlayerUuidByName(MinecraftServer server, String name) { throw new UnsupportedOperationException(); }
	public static boolean convertPlayerFiles(MinecraftDedicatedServer minecraftServer) { throw new UnsupportedOperationException(); }
	static void createDirectory(File directory) { throw new UnsupportedOperationException(); }
	public static boolean checkSuccess(MinecraftServer server) { throw new UnsupportedOperationException(); }
	private static boolean checkListConversionSuccess() { throw new UnsupportedOperationException(); }
	private static boolean checkPlayerConversionSuccess(MinecraftServer server) { throw new UnsupportedOperationException(); }
	private static File getLevelPlayersFolder(MinecraftServer server) { throw new UnsupportedOperationException(); }
	private static void markFileConverted(File file) { throw new UnsupportedOperationException(); }
	static Date parseDate(String dateString, Date fallback) { throw new UnsupportedOperationException(); }
	static class ServerConfigException extends RuntimeException {
		public ServerConfigException(String message, Throwable cause) { throw new UnsupportedOperationException(); }
		public ServerConfigException(String message) { throw new UnsupportedOperationException(); }
		public ServerConfigException() {}
	}
}
