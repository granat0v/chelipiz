package net.minecraft.entity.effect;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.fabric.api.entity.event.v1.effect.FabricMobEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.featuretoggle.FeatureFlag;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class StatusEffect implements ToggleableFeature, FabricMobEffect {
	public static Codec<RegistryEntry<StatusEffect>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<StatusEffect>> ENTRY_PACKET_CODEC;
	private static int AMBIENT_PARTICLE_ALPHA;
	private Map<RegistryEntry<EntityAttribute>, EffectAttributeModifierCreator> attributeModifiers;
	private StatusEffectCategory category;
	private int color;
	private Function<StatusEffectInstance, ParticleEffect> particleFactory;
	private String translationKey;
	private int fadeInTicks;
	private int fadeOutTicks;
	private int fadeOutThresholdTicks;
	private Optional<SoundEvent> applySound;
	private FeatureSet requiredFeatures;
	public StatusEffect(StatusEffectCategory category, int color) { throw new UnsupportedOperationException(); }
	public StatusEffect(StatusEffectCategory category, int color, ParticleEffect particleEffect) { throw new UnsupportedOperationException(); }
	public int getFadeInTicks() { throw new UnsupportedOperationException(); }
	public int getFadeOutTicks() { throw new UnsupportedOperationException(); }
	public int getFadeOutThresholdTicks() { throw new UnsupportedOperationException(); }
	public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public void applyInstantEffect(ServerWorld world, Entity effectEntity, Entity attacker, LivingEntity target, int amplifier, double proximity) { throw new UnsupportedOperationException(); }
	public boolean canApplyUpdateEffect(int duration, int amplifier) { throw new UnsupportedOperationException(); }
	public void onApplied(LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public void playApplySound(LivingEntity entity, int amplifier) { throw new UnsupportedOperationException(); }
	public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	public void onEntityDamage(ServerWorld world, LivingEntity entity, int amplifier, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean isInstant() { throw new UnsupportedOperationException(); }
	protected String loadTranslationKey() { throw new UnsupportedOperationException(); }
	public String getTranslationKey() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public StatusEffectCategory getCategory() { throw new UnsupportedOperationException(); }
	public int getColor() { throw new UnsupportedOperationException(); }
	public StatusEffect addAttributeModifier(RegistryEntry<EntityAttribute> attribute, Identifier id, double amount, EntityAttributeModifier.Operation operation) { throw new UnsupportedOperationException(); }
	public StatusEffect fadeTicks(int fadeTicks) { throw new UnsupportedOperationException(); }
	public StatusEffect fadeTicks(int fadeInTicks, int fadeOutTicks, int fadeOutThresholdTicks) { throw new UnsupportedOperationException(); }
	public void forEachAttributeModifier(int amplifier, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> consumer) { throw new UnsupportedOperationException(); }
	public void onRemoved(AttributeContainer attributeContainer) { throw new UnsupportedOperationException(); }
	public void onApplied(AttributeContainer attributeContainer, int amplifier) { throw new UnsupportedOperationException(); }
	public boolean isBeneficial() { throw new UnsupportedOperationException(); }
	public ParticleEffect createParticle(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public StatusEffect applySound(SoundEvent sound) { throw new UnsupportedOperationException(); }
	public StatusEffect requires(FeatureFlag... requiredFeatures) { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	record EffectAttributeModifierCreator(Identifier id, double baseValue, EntityAttributeModifier.Operation operation) {
		public EntityAttributeModifier createAttributeModifier(int amplifier) { throw new UnsupportedOperationException(); }
	}
	public StatusEffect() {}
}
