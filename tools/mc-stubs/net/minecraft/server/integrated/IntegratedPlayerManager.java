package net.minecraft.server.integrated;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.ServerDynamicRegistryType;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.world.PlayerSaveHandler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.SocketAddress;

public class IntegratedPlayerManager extends PlayerManager {
	private static Logger LOGGER;
	private NbtCompound userData;
	public IntegratedPlayerManager(IntegratedServer server, CombinedDynamicRegistries<ServerDynamicRegistryType> registryManager, PlayerSaveHandler saveHandler) { throw new UnsupportedOperationException(); }
	protected void savePlayerData(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public Text checkCanJoin(SocketAddress address, PlayerConfigEntry configEntry) { throw new UnsupportedOperationException(); }
	public IntegratedServer getServer() { throw new UnsupportedOperationException(); }
	public NbtCompound getUserData() { throw new UnsupportedOperationException(); }
	public IntegratedPlayerManager() {}
}
