package net.minecraft.server.world;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.MathHelper;
import java.util.List;

public class SleepManager {
	private int total;
	private int sleeping;
	public boolean canSkipNight(int percentage) { throw new UnsupportedOperationException(); }
	public boolean canResetTime(int percentage, List<ServerPlayerEntity> players) { throw new UnsupportedOperationException(); }
	public int getNightSkippingRequirement(int percentage) { throw new UnsupportedOperationException(); }
	public void clearSleeping() { throw new UnsupportedOperationException(); }
	public int getSleeping() { throw new UnsupportedOperationException(); }
	public boolean update(List<ServerPlayerEntity> players) { throw new UnsupportedOperationException(); }
}
