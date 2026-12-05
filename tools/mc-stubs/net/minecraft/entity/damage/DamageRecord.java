package net.minecraft.entity.damage;

import org.jspecify.annotations.Nullable;

public record DamageRecord(DamageSource damageSource, float damage, FallLocation fallLocation, float fallDistance) {
}
