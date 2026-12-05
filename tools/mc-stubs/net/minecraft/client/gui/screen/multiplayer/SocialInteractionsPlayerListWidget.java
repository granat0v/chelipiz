package net.minecraft.client.gui.screen.multiplayer;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ElementListWidget;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.session.report.log.ChatLog;
import net.minecraft.client.session.report.log.ReceivedMessage;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class SocialInteractionsPlayerListWidget extends ElementListWidget<SocialInteractionsPlayerListEntry> {
	private static int UUID_VERSION_NPC;
	private SocialInteractionsScreen parent;
	private List<SocialInteractionsPlayerListEntry> players;
	private String currentSearch;
	public SocialInteractionsPlayerListWidget(SocialInteractionsScreen parent, MinecraftClient client, int width, int height, int y, int itemHeight) { throw new UnsupportedOperationException(); }
	protected void drawMenuListBackground(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void drawHeaderAndFooterSeparators(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void enableScissor(DrawContext context) { throw new UnsupportedOperationException(); }
	public void update(Collection<UUID> uuids, double scrollAmount, boolean includeOffline) { throw new UnsupportedOperationException(); }
	private void setPlayers(Collection<UUID> playerUuids, Map<UUID, SocialInteractionsPlayerListEntry> entriesByUuid) { throw new UnsupportedOperationException(); }
	private void collectOfflinePlayers(Map<UUID, SocialInteractionsPlayerListEntry> entriesByUuid) { throw new UnsupportedOperationException(); }
	private SocialInteractionsPlayerListEntry createListEntry(UUID uuid, PlayerListEntry playerEntry) { throw new UnsupportedOperationException(); }
	private void markOfflineMembers(Map<UUID, SocialInteractionsPlayerListEntry> entries, boolean includeOffline) { throw new UnsupportedOperationException(); }
	private static Map<UUID, GameProfile> collectReportableProfiles(ChatLog log) { throw new UnsupportedOperationException(); }
	private void sortPlayers() { throw new UnsupportedOperationException(); }
	private void refresh(Collection<SocialInteractionsPlayerListEntry> newPlayers, double scrollAmount) { throw new UnsupportedOperationException(); }
	private void filterPlayers() { throw new UnsupportedOperationException(); }
	public void setCurrentSearch(String currentSearch) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void setPlayerOnline(PlayerListEntry player, SocialInteractionsScreen.Tab tab) { throw new UnsupportedOperationException(); }
	public void setPlayerOffline(UUID uuid) { throw new UnsupportedOperationException(); }
	public void updateHasDraftReport() { throw new UnsupportedOperationException(); }
	public SocialInteractionsPlayerListWidget() {}
}
