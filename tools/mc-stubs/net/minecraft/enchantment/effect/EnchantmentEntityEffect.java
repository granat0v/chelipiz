package net.minecraft.enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.entity.*;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import java.util.function.Function;

public interface EnchantmentEntityEffect extends EnchantmentLocationBasedEffect {
	public static final Codec<EnchantmentEntityEffect> CODEC = null;
	static MapCodec<? extends EnchantmentEntityEffect> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentEntityEffect>> registry) { throw new UnsupportedOperationException(); }
	void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos);
	default void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos, boolean newlyApplied) { throw new UnsupportedOperationException(); }
	MapCodec<? extends EnchantmentEntityEffect> getCodec();
}
