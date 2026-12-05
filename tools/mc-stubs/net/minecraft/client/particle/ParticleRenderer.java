package net.minecraft.client.particle;

import com.google.common.collect.EvictingQueue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.Submittable;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import java.util.Iterator;
import java.util.Queue;

public abstract class ParticleRenderer<P> {
	private static int QUEUE_SIZE;
	protected ParticleManager particleManager;
	protected Queue<P> particles;
	public ParticleRenderer(ParticleManager particleManager) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tickParticle(Particle particle) { throw new UnsupportedOperationException(); }
	public void add(Particle particle) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public abstract Submittable render(Frustum frustum, Camera camera, float tickProgress);
	public Queue<P> getParticles() { throw new UnsupportedOperationException(); }
	public ParticleRenderer() {}
}
