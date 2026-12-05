package net.minecraft.client.render.fog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.entry.RegistryEntry;
import org.jspecify.annotations.Nullable;

public abstract class StatusEffectFogModifier extends FogModifier {
	public abstract RegistryEntry<StatusEffect> getStatusEffect();
	public boolean isColorSource() { throw new UnsupportedOperationException(); }
	public boolean isDarknessModifier() { throw new UnsupportedOperationException(); }
	public boolean shouldApply(CameraSubmersionType submersionType, Entity cameraEntity) { throw new UnsupportedOperationException(); }
}
