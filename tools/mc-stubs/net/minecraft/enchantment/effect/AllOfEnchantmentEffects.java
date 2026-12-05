package net.minecraft.enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.function.Function;

public interface AllOfEnchantmentEffects {
	static <T, A extends T>MapCodec<A> buildCodec(Codec<T> baseCodec, Function<List<T>, A> fromList, Function<A, List<T>> toList) { throw new UnsupportedOperationException(); }
	static EntityEffects allOf(EnchantmentEntityEffect... entityEffects) { throw new UnsupportedOperationException(); }
	static LocationBasedEffects allOf(EnchantmentLocationBasedEffect... locationBasedEffects) { throw new UnsupportedOperationException(); }
	static ValueEffects allOf(EnchantmentValueEffect... valueEffects) { throw new UnsupportedOperationException(); }
	record EntityEffects(List<EnchantmentEntityEffect> effects) implements EnchantmentEntityEffect {
		public static MapCodec<EntityEffects> CODEC;
		public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) { throw new UnsupportedOperationException(); }
		public MapCodec<EntityEffects> getCodec() { throw new UnsupportedOperationException(); }
	}
	record LocationBasedEffects(List<EnchantmentLocationBasedEffect> effects) implements EnchantmentLocationBasedEffect {
		public static MapCodec<LocationBasedEffects> CODEC;
		public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos, boolean newlyApplied) { throw new UnsupportedOperationException(); }
		public void remove(EnchantmentEffectContext context, Entity user, Vec3d pos, int level) { throw new UnsupportedOperationException(); }
		public MapCodec<LocationBasedEffects> getCodec() { throw new UnsupportedOperationException(); }
	}
	record ValueEffects(List<EnchantmentValueEffect> effects) implements EnchantmentValueEffect {
		public static MapCodec<ValueEffects> CODEC;
		public float apply(int level, Random random, float inputValue) { throw new UnsupportedOperationException(); }
		public MapCodec<ValueEffects> getCodec() { throw new UnsupportedOperationException(); }
	}
}
