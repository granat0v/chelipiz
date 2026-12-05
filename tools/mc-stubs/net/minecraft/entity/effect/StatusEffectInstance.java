package net.minecraft.entity.effect;

import com.google.common.collect.ComparisonChain;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Optional;

public class StatusEffectInstance implements Comparable<StatusEffectInstance> {
	private static Logger LOGGER;
	public static int INFINITE;
	public static int MIN_AMPLIFIER;
	public static int MAX_AMPLIFIER;
	private static int SHORT_DURATION_THRESHOLD;
	public static Codec<StatusEffectInstance> CODEC;
	public static PacketCodec<RegistryByteBuf, StatusEffectInstance> PACKET_CODEC;
	private RegistryEntry<StatusEffect> type;
	private int duration;
	private int amplifier;
	private boolean ambient;
	private boolean showParticles;
	private boolean showIcon;
	private StatusEffectInstance hiddenEffect;
	private Fading fading;
	public StatusEffectInstance(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier, boolean ambient, boolean visible) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier, boolean ambient, boolean showParticles, boolean showIcon) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier, boolean ambient, boolean showParticles, boolean showIcon, StatusEffectInstance hiddenEffect) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance(StatusEffectInstance instance) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance(RegistryEntry<StatusEffect> effect, Parameters parameters) { throw new UnsupportedOperationException(); }
	private Parameters asParameters() { throw new UnsupportedOperationException(); }
	public float getFadeFactor(LivingEntity entity, float tickProgress) { throw new UnsupportedOperationException(); }
	public ParticleEffect createParticle() { throw new UnsupportedOperationException(); }
	void copyFrom(StatusEffectInstance that) { throw new UnsupportedOperationException(); }
	public boolean upgrade(StatusEffectInstance that) { throw new UnsupportedOperationException(); }
	private boolean lastsShorterThan(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public boolean isInfinite() { throw new UnsupportedOperationException(); }
	public boolean isDurationBelow(int threshold) { throw new UnsupportedOperationException(); }
	public StatusEffectInstance withScaledDuration(float durationMultiplier) { throw new UnsupportedOperationException(); }
	public int mapDuration(Int2IntFunction mapper) { throw new UnsupportedOperationException(); }
	public RegistryEntry<StatusEffect> getEffectType() { throw new UnsupportedOperationException(); }
	public int getDuration() { throw new UnsupportedOperationException(); }
	public int getAmplifier() { throw new UnsupportedOperationException(); }
	public boolean isAmbient() { throw new UnsupportedOperationException(); }
	public boolean shouldShowParticles() { throw new UnsupportedOperationException(); }
	public boolean shouldShowIcon() { throw new UnsupportedOperationException(); }
	public boolean update(ServerWorld world, LivingEntity entity, Runnable hiddenEffectCallback) { throw new UnsupportedOperationException(); }
	public void tickClient() { throw new UnsupportedOperationException(); }
	private boolean isActive() { throw new UnsupportedOperationException(); }
	private void updateDuration() { throw new UnsupportedOperationException(); }
	private boolean tickHiddenEffect() { throw new UnsupportedOperationException(); }
	public void onApplied(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public void onEntityRemoval(ServerWorld world, LivingEntity entity, Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void onEntityDamage(ServerWorld world, LivingEntity entity, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public String getTranslationKey() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	private String getDurationString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public int compareTo(StatusEffectInstance other) { throw new UnsupportedOperationException(); }
	public void playApplySound(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public boolean equals(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	public void copyFadingFrom(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public void skipFading() { throw new UnsupportedOperationException(); }
	static class Fading {
		private float factor;
		private float lastFactor;
		public void skipFading(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
		public void copyFrom(Fading other) { throw new UnsupportedOperationException(); }
		public void update(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
		private static boolean shouldFadeIn(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
		public float calculate(LivingEntity entity, float tickProgress) { throw new UnsupportedOperationException(); }
	}
	record Parameters(int amplifier, int duration, boolean ambient, boolean showParticles, boolean showIcon, Optional<Parameters> hiddenEffect) {
		public static MapCodec<Parameters> CODEC;
		public static PacketCodec<ByteBuf, Parameters> PACKET_CODEC;
		private static Parameters create(int amplifier, int duration, boolean ambient, boolean showParticles, Optional<Boolean> showIcon, Optional<Parameters> hiddenEffect) { throw new UnsupportedOperationException(); }
	}
	public StatusEffectInstance() {}
}
