package net.minecraft.client.option;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.Util;
import net.minecraft.util.thread.SimpleConsecutiveExecutor;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class ServerList {
	private static Logger LOGGER;
	private static SimpleConsecutiveExecutor IO_EXECUTOR;
	private static int MAX_HIDDEN_ENTRIES;
	private MinecraftClient client;
	private List<ServerInfo> servers;
	private List<ServerInfo> hiddenServers;
	public ServerList(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void loadFile() { throw new UnsupportedOperationException(); }
	public void saveFile() { throw new UnsupportedOperationException(); }
	public ServerInfo get(int index) { throw new UnsupportedOperationException(); }
	public ServerInfo get(String address) { throw new UnsupportedOperationException(); }
	public ServerInfo tryUnhide(String address) { throw new UnsupportedOperationException(); }
	public void remove(ServerInfo serverInfo) { throw new UnsupportedOperationException(); }
	public void add(ServerInfo serverInfo, boolean hidden) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public void swapEntries(int index1, int index2) { throw new UnsupportedOperationException(); }
	public void set(int index, ServerInfo serverInfo) { throw new UnsupportedOperationException(); }
	private static boolean replace(ServerInfo serverInfo, List<ServerInfo> serverInfos) { throw new UnsupportedOperationException(); }
	public static void updateServerListEntry(ServerInfo serverInfo) { throw new UnsupportedOperationException(); }
	public ServerList() {}
}
