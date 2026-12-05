package net.minecraft.client.network;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.UserApiService;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.multiplayer.SocialInteractionsScreen;
import net.minecraft.util.Util;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class SocialInteractionsManager {
	private MinecraftClient client;
	private UserApiService userApiService;
	private Set<UUID> hiddenPlayers;
	private Map<String, UUID> playerNameByUuid;
	private boolean blockListLoaded;
	private CompletableFuture<?> blockListLoader;
	public SocialInteractionsManager(MinecraftClient client, UserApiService userApiService) { throw new UnsupportedOperationException(); }
	public void hidePlayer(UUID uuid) { throw new UnsupportedOperationException(); }
	public void showPlayer(UUID uuid) { throw new UnsupportedOperationException(); }
	public boolean isPlayerMuted(UUID uuid) { throw new UnsupportedOperationException(); }
	public boolean isPlayerHidden(UUID uuid) { throw new UnsupportedOperationException(); }
	public void loadBlockList() { throw new UnsupportedOperationException(); }
	public void unloadBlockList() { throw new UnsupportedOperationException(); }
	public boolean isPlayerBlocked(UUID uuid) { throw new UnsupportedOperationException(); }
	public Set<UUID> getHiddenPlayers() { throw new UnsupportedOperationException(); }
	public UUID getUuid(String playerName) { throw new UnsupportedOperationException(); }
	public void setPlayerOnline(PlayerListEntry player) { throw new UnsupportedOperationException(); }
	public void setPlayerOffline(UUID uuid) { throw new UnsupportedOperationException(); }
	public SocialInteractionsManager() {}
}
