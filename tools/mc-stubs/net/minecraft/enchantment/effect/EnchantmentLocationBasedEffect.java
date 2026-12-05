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

public interface EnchantmentLocationBasedEffect {
	public static final Codec<EnchantmentLocationBasedEffect> CODEC = null;
	static MapCodec<? extends EnchantmentLocationBasedEffect> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentLocationBasedEffect>> registry) { throw new UnsupportedOperationException(); }
	void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos, boolean newlyApplied);
	default void remove(EnchantmentEffectContext context, Entity user, Vec3d pos, int level) { throw new UnsupportedOperationException(); }
	MapCodec<? extends EnchantmentLocationBasedEffect> getCodec();
}
