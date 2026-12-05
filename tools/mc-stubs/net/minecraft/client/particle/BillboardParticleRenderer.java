package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.Submittable;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;

public class BillboardParticleRenderer extends ParticleRenderer<BillboardParticle> {
	private ParticleTextureSheet textureSheet;
	public BillboardParticleSubmittable submittable;
	public BillboardParticleRenderer(ParticleManager manager, ParticleTextureSheet textureSheet) { throw new UnsupportedOperationException(); }
	public Submittable render(Frustum frustum, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	public BillboardParticleRenderer() {}
}
