package net.minecraft.entity.damage;
public record DamageRecord(DamageSource damageSource, float damage, FallLocation fallLocation, float fallDistance) {
}
