package net.minecraft.server.network;

import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.network.packet.s2c.play.CooldownUpdateS2CPacket;
import net.minecraft.util.Identifier;

public class ServerItemCooldownManager extends ItemCooldownManager {
	private ServerPlayerEntity player;
	public ServerItemCooldownManager(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	protected void onCooldownUpdate(Identifier groupId, int duration) { throw new UnsupportedOperationException(); }
	protected void onCooldownUpdate(Identifier groupId) { throw new UnsupportedOperationException(); }
	public ServerItemCooldownManager() {}
}
