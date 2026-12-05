package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.random.Random;
import java.util.List;

public record AmbientParticle(ParticleEffect particle, float probability) {
	public static Codec<AmbientParticle> CODEC;
	public boolean shouldAddParticle(Random random) { throw new UnsupportedOperationException(); }
	public static List<AmbientParticle> of(ParticleEffect particle, float probability) { throw new UnsupportedOperationException(); }
}
