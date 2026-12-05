package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiler.ScopedProfiler;

public class OtherClientPlayerEntity extends AbstractClientPlayerEntity {
	private Vec3d clientVelocity;
	private int velocityLerpDivisor;
	public OtherClientPlayerEntity(ClientWorld world, GameProfile gameProfile) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public void setVelocityClient(Vec3d velocity) { throw new UnsupportedOperationException(); }
	protected void updatePose() { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public OtherClientPlayerEntity() {}
}
