package net.minecraft.client.particle;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.Camera;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public abstract class BillboardParticle extends Particle {
	protected float scale;
	protected float red;
	protected float green;
	protected float blue;
	protected float alpha;
	protected float zRotation;
	protected float lastZRotation;
	protected Sprite sprite;
	public BillboardParticle(ClientWorld world, double x, double y, double z, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, Sprite sprite) { throw new UnsupportedOperationException(); }
	public BillboardParticle.Rotator getRotator() { throw new UnsupportedOperationException(); }
	public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	protected void render(BillboardParticleSubmittable submittable, Camera camera, Quaternionf rotation, float tickProgress) { throw new UnsupportedOperationException(); }
	protected void renderVertex(BillboardParticleSubmittable submittable, Quaternionf rotation, float x, float y, float z, float tickProgress) { throw new UnsupportedOperationException(); }
	public float getSize(float tickProgress) { throw new UnsupportedOperationException(); }
	public Particle scale(float scale) { throw new UnsupportedOperationException(); }
	public ParticleTextureSheet textureSheet() { throw new UnsupportedOperationException(); }
	public void updateSprite(SpriteProvider spriteProvider) { throw new UnsupportedOperationException(); }
	protected void setSprite(Sprite sprite) { throw new UnsupportedOperationException(); }
	protected float getMinU() { throw new UnsupportedOperationException(); }
	protected float getMaxU() { throw new UnsupportedOperationException(); }
	protected float getMinV() { throw new UnsupportedOperationException(); }
	protected float getMaxV() { throw new UnsupportedOperationException(); }
	protected abstract BillboardParticle.RenderType getRenderType();
	public void setColor(float red, float green, float blue) { throw new UnsupportedOperationException(); }
	protected void setAlpha(float alpha) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public record RenderType(boolean translucent, Identifier textureAtlasLocation, RenderPipeline pipeline) {
		public static BillboardParticle.RenderType BLOCK_ATLAS_TRANSLUCENT;
		public static BillboardParticle.RenderType ITEM_ATLAS_TRANSLUCENT;
		public static BillboardParticle.RenderType PARTICLE_ATLAS_OPAQUE;
		public static BillboardParticle.RenderType PARTICLE_ATLAS_TRANSLUCENT;
	}
	public interface Rotator {
		public static final BillboardParticle.Rotator ALL_AXIS = null;
		public static final BillboardParticle.Rotator Y_AND_W_ONLY = null;
		void setRotation(Quaternionf quaternion, Camera camera, float tickProgress);
	}
	public BillboardParticle() {}
}
