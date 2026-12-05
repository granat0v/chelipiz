package net.minecraft.enchantment.effect.entity;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public record ApplyImpulseEnchantmentEffect(Vec3d direction, Vec3d coordinateScale, EnchantmentLevelBasedValue magnitude) implements EnchantmentEntityEffect {
	private static int EXPLOSION_RESET_GRACE_TICKS;
	public static MapCodec<ApplyImpulseEnchantmentEffect> CODEC;
	public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) { throw new UnsupportedOperationException(); }
	public MapCodec<ApplyImpulseEnchantmentEffect> getCodec() { throw new UnsupportedOperationException(); }
}
