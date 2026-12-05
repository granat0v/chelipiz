package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.Optional;

public abstract class Particle {
	private static Box EMPTY_BOUNDING_BOX;
	private static double MAX_SQUARED_COLLISION_CHECK_DISTANCE;
	protected ClientWorld world;
	protected double lastX;
	protected double lastY;
	protected double lastZ;
	protected double x;
	protected double y;
	protected double z;
	protected double velocityX;
	protected double velocityY;
	protected double velocityZ;
	private Box boundingBox;
	protected boolean onGround;
	protected boolean collidesWithWorld;
	private boolean stopped;
	protected boolean dead;
	protected float spacingXZ;
	protected float spacingY;
	protected Random random;
	protected int age;
	protected int maxAge;
	protected float gravityStrength;
	protected float velocityMultiplier;
	protected boolean ascending;
	public Particle(ClientWorld world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Particle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public Particle move(float speed) { throw new UnsupportedOperationException(); }
	public void setVelocity(double velocityX, double velocityY, double velocityZ) { throw new UnsupportedOperationException(); }
	public Particle scale(float scale) { throw new UnsupportedOperationException(); }
	public void setMaxAge(int maxAge) { throw new UnsupportedOperationException(); }
	public int getMaxAge() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public abstract ParticleTextureSheet textureSheet();
	public String toString() { throw new UnsupportedOperationException(); }
	public void markDead() { throw new UnsupportedOperationException(); }
	protected void setBoundingBoxSpacing(float spacingXZ, float spacingY) { throw new UnsupportedOperationException(); }
	public void setPos(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void move(double dx, double dy, double dz) { throw new UnsupportedOperationException(); }
	protected void repositionFromBoundingBox() { throw new UnsupportedOperationException(); }
	protected int getBrightness(float tint) { throw new UnsupportedOperationException(); }
	public boolean isAlive() { throw new UnsupportedOperationException(); }
	public Box getBoundingBox() { throw new UnsupportedOperationException(); }
	public void setBoundingBox(Box boundingBox) { throw new UnsupportedOperationException(); }
	public Optional<ParticleGroup> getGroup() { throw new UnsupportedOperationException(); }
	public record DynamicAlpha(float startAlpha, float endAlpha, float startAtNormalizedAge, float endAtNormalizedAge) {
		public static Particle.DynamicAlpha OPAQUE;
		public boolean isOpaque() { throw new UnsupportedOperationException(); }
		public float getAlpha(int age, int maxAge, float tickProgress) { throw new UnsupportedOperationException(); }
	}
	public Particle() {}
}
