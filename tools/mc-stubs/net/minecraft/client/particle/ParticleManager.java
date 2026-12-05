package net.minecraft.client.particle;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.SubmittableBatch;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleGroup;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profilers;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;

public class ParticleManager {
	private static List<ParticleTextureSheet> PARTICLE_TEXTURE_SHEETS;
	protected ClientWorld world;
	private Map<ParticleTextureSheet, ParticleRenderer<?>> particles;
	private Queue<EmitterParticle> newEmitterParticles;
	private Queue<Particle> newParticles;
	private Object2IntOpenHashMap<ParticleGroup> groupCounts;
	private ParticleSpriteManager spriteManager;
	private Random random;
	public ParticleManager(ClientWorld world, ParticleSpriteManager spriteManager) { throw new UnsupportedOperationException(); }
	public void addEmitter(Entity entity, ParticleEffect parameters) { throw new UnsupportedOperationException(); }
	public void addEmitter(Entity entity, ParticleEffect parameters, int maxAge) { throw new UnsupportedOperationException(); }
	public Particle addParticle(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	private <T extends ParticleEffect>Particle createParticle(T parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public void addParticle(Particle particle) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private ParticleRenderer<?> createParticleRenderer(ParticleTextureSheet textureSheet) { throw new UnsupportedOperationException(); }
	protected void addTo(ParticleGroup group, int count) { throw new UnsupportedOperationException(); }
	public void addToBatch(SubmittableBatch batch, Frustum frustum, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	public void setWorld(ClientWorld world) { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	private boolean canAdd(ParticleGroup group) { throw new UnsupportedOperationException(); }
	public void clearParticles() { throw new UnsupportedOperationException(); }
	public ParticleManager() {}
}
