package net.minecraft.predicate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public record LightPredicate(NumberRange.IntRange range) {
	public static Codec<LightPredicate> CODEC;
	public boolean test(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private NumberRange.IntRange light;
		public static LightPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public LightPredicate.Builder light(NumberRange.IntRange light) { throw new UnsupportedOperationException(); }
		public LightPredicate build() { throw new UnsupportedOperationException(); }
	}
}
