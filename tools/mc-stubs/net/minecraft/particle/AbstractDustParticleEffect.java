package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.util.math.MathHelper;

public abstract class AbstractDustParticleEffect implements ParticleEffect {
	public static float MIN_SCALE;
	public static float MAX_SCALE;
	protected static Codec<Float> SCALE_CODEC;
	private float scale;
	public AbstractDustParticleEffect(float scale) { throw new UnsupportedOperationException(); }
	public float getScale() { throw new UnsupportedOperationException(); }
	public AbstractDustParticleEffect() {}
}
