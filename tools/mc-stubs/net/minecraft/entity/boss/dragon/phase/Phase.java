package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public interface Phase {
	boolean isSittingOrHovering();
	void clientTick();
	void serverTick(ServerWorld world);
	void crystalDestroyed(EndCrystalEntity crystal, BlockPos pos, DamageSource source, PlayerEntity player);
	void beginPhase();
	void endPhase();
	float getMaxYAcceleration();
	float getYawAcceleration();
	PhaseType<? extends Phase> getType();
	Vec3d getPathTarget();
	float modifyDamageTaken(DamageSource damageSource, float damage);
}
