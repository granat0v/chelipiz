package net.minecraft.entity.boss;

import com.google.common.base.Objects;
import com.google.common.collect.Sets;
import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.function.Function;

public class ServerBossBar extends BossBar {
	private Set<ServerPlayerEntity> players;
	private Set<ServerPlayerEntity> unmodifiablePlayers;
	private boolean visible;
	public ServerBossBar(Text displayName, Color color, Style style) { throw new UnsupportedOperationException(); }
	public void setPercent(float percent) { throw new UnsupportedOperationException(); }
	public void setColor(Color color) { throw new UnsupportedOperationException(); }
	public void setStyle(Style style) { throw new UnsupportedOperationException(); }
	public BossBar setDarkenSky(boolean darkenSky) { throw new UnsupportedOperationException(); }
	public BossBar setDragonMusic(boolean dragonMusic) { throw new UnsupportedOperationException(); }
	public BossBar setThickenFog(boolean thickenFog) { throw new UnsupportedOperationException(); }
	public void setName(Text name) { throw new UnsupportedOperationException(); }
	private void sendPacket(Function<BossBar, BossBarS2CPacket> packetFactory) { throw new UnsupportedOperationException(); }
	public void addPlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void removePlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clearPlayers() { throw new UnsupportedOperationException(); }
	public boolean isVisible() { throw new UnsupportedOperationException(); }
	public void setVisible(boolean visible) { throw new UnsupportedOperationException(); }
	public Collection<ServerPlayerEntity> getPlayers() { throw new UnsupportedOperationException(); }
	public ServerBossBar() {}
}
