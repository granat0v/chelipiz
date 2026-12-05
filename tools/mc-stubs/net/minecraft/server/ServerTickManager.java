package net.minecraft.server;

import net.minecraft.network.packet.s2c.play.TickStepS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateTickRateS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.TimeHelper;
import net.minecraft.world.tick.TickManager;
import java.util.Locale;

public class ServerTickManager extends TickManager {
	private long sprintTicks;
	private long sprintStartTime;
	private long sprintTime;
	private long scheduledSprintTicks;
	private boolean wasFrozen;
	private MinecraftServer server;
	public ServerTickManager(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public boolean isSprinting() { throw new UnsupportedOperationException(); }
	public void setFrozen(boolean frozen) { throw new UnsupportedOperationException(); }
	private void sendUpdateTickRatePacket() { throw new UnsupportedOperationException(); }
	private void sendStepPacket() { throw new UnsupportedOperationException(); }
	public boolean step(int ticks) { throw new UnsupportedOperationException(); }
	public boolean stopStepping() { throw new UnsupportedOperationException(); }
	public boolean stopSprinting() { throw new UnsupportedOperationException(); }
	public boolean startSprint(int ticks) { throw new UnsupportedOperationException(); }
	private void finishSprinting() { throw new UnsupportedOperationException(); }
	public boolean sprint() { throw new UnsupportedOperationException(); }
	public void updateSprintTime() { throw new UnsupportedOperationException(); }
	public void setTickRate(float tickRate) { throw new UnsupportedOperationException(); }
	public void sendPackets(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public ServerTickManager() {}
}
