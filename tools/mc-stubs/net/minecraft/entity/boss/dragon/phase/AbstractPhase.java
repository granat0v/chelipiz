package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public abstract class AbstractPhase implements Phase {
	protected EnderDragonEntity dragon;
	public AbstractPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public boolean isSittingOrHovering() { throw new UnsupportedOperationException(); }
	public void clientTick() { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void crystalDestroyed(EndCrystalEntity crystal, BlockPos pos, DamageSource source, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public void endPhase() { throw new UnsupportedOperationException(); }
	public float getMaxYAcceleration() { throw new UnsupportedOperationException(); }
	public Vec3d getPathTarget() { throw new UnsupportedOperationException(); }
	public float modifyDamageTaken(DamageSource damageSource, float damage) { throw new UnsupportedOperationException(); }
	public float getYawAcceleration() { throw new UnsupportedOperationException(); }
	public AbstractPhase() {}
}
