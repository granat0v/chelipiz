package net.minecraft.server.dedicated;

import com.mojang.logging.LogUtils;
import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.ServerDynamicRegistryType;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.PlayerManager;
import net.minecraft.world.PlayerSaveHandler;
import org.slf4j.Logger;
import java.io.IOException;

public class DedicatedPlayerManager extends PlayerManager {
	private static Logger LOGGER;
	public DedicatedPlayerManager(MinecraftDedicatedServer minecraftDedicatedServer, CombinedDynamicRegistries<ServerDynamicRegistryType> tracker, PlayerSaveHandler saveHandler) { throw new UnsupportedOperationException(); }
	public void reloadWhitelist() { throw new UnsupportedOperationException(); }
	private void saveIpBanList() { throw new UnsupportedOperationException(); }
	private void saveUserBanList() { throw new UnsupportedOperationException(); }
	private void loadIpBanList() { throw new UnsupportedOperationException(); }
	private void loadUserBanList() { throw new UnsupportedOperationException(); }
	private void loadOpList() { throw new UnsupportedOperationException(); }
	private void saveOpList() { throw new UnsupportedOperationException(); }
	private void loadWhitelist() { throw new UnsupportedOperationException(); }
	private void saveWhitelist() { throw new UnsupportedOperationException(); }
	public boolean isWhitelisted(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public MinecraftDedicatedServer getServer() { throw new UnsupportedOperationException(); }
	public boolean canBypassPlayerLimit(PlayerConfigEntry configEntry) { throw new UnsupportedOperationException(); }
	public DedicatedPlayerManager() {}
}
