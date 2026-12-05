package net.minecraft.entity.boss.dragon.phase;

import com.mojang.logging.LogUtils;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class ChargingPlayerPhase extends AbstractPhase {
	private static Logger LOGGER;
	private static int CHARGE_COMPLETE_TICKS;
	private static double MIN_DIST_SQ;
	private static double MAX_DIST_SQ;
	private Vec3d pathTarget;
	private int chargingTicks;
	public ChargingPlayerPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public void setPathTarget(Vec3d target) { throw new UnsupportedOperationException(); }
	public float getMaxYAcceleration() { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	public PhaseType<ChargingPlayerPhase> getType() { throw new UnsupportedOperationException(); }
	public ChargingPlayerPhase() {}
}
