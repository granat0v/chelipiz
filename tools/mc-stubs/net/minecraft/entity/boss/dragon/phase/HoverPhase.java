package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class HoverPhase extends AbstractPhase {
	private Vec3d target;
	public HoverPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean isSittingOrHovering() { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public float getMaxYAcceleration() { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	public PhaseType<HoverPhase> getType() { throw new UnsupportedOperationException(); }
	public HoverPhase() {}
}
