package net.minecraft.server.dedicated.management.listener;

import com.google.common.collect.Lists;
import net.minecraft.server.BannedIpEntry;
import net.minecraft.server.BannedPlayerEntry;
import net.minecraft.server.OperatorEntry;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.rule.GameRule;
import java.util.List;

public class CompositeManagementListener implements ManagementListener {
	private List<ManagementListener> listeners;
	public void addListener(ManagementListener listener) { throw new UnsupportedOperationException(); }
	public void onPlayerJoined(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onPlayerLeft(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onServerStarted() { throw new UnsupportedOperationException(); }
	public void onServerStopping() { throw new UnsupportedOperationException(); }
	public void onServerSaving() { throw new UnsupportedOperationException(); }
	public void onServerSaved() { throw new UnsupportedOperationException(); }
	public void onServerActivity() { throw new UnsupportedOperationException(); }
	public void onOperatorAdded(OperatorEntry operator) { throw new UnsupportedOperationException(); }
	public void onOperatorRemoved(OperatorEntry operator) { throw new UnsupportedOperationException(); }
	public void onAllowlistAdded(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public void onAllowlistRemoved(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public void onIpBanAdded(BannedIpEntry entry) { throw new UnsupportedOperationException(); }
	public void onIpBanRemoved(String string) { throw new UnsupportedOperationException(); }
	public void onBanAdded(BannedPlayerEntry entry) { throw new UnsupportedOperationException(); }
	public void onBanRemoved(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public <T>void onGameRuleUpdated(GameRule<T> rule, T value) { throw new UnsupportedOperationException(); }
	public void onServerStatusHeartbeat() { throw new UnsupportedOperationException(); }
}
