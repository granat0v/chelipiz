package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.math.Vec3d;

public class EmitterParticle extends NoRenderParticle {
	private Entity entity;
	private int emitterAge;
	private int maxEmitterAge;
	private ParticleEffect parameters;
	public EmitterParticle(ClientWorld world, Entity entity, ParticleEffect parameters) { throw new UnsupportedOperationException(); }
	public EmitterParticle(ClientWorld world, Entity entity, ParticleEffect parameters, int maxEmitterAge) { throw new UnsupportedOperationException(); }
	public EmitterParticle(ClientWorld world, Entity entity, ParticleEffect parameters, int maxEmitterAge, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public EmitterParticle() {}
}
