package net.minecraft.client.render.fog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;

public class BlindnessEffectFogModifier extends StatusEffectFogModifier {
	public RegistryEntry<StatusEffect> getStatusEffect() { throw new UnsupportedOperationException(); }
	public void applyStartEndModifier(FogData data, Camera camera, ClientWorld clientWorld, float f, RenderTickCounter renderTickCounter) { throw new UnsupportedOperationException(); }
	public float applyDarknessModifier(LivingEntity cameraEntity, float darkness, float tickProgress) { throw new UnsupportedOperationException(); }
}
