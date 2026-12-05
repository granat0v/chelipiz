package net.minecraft.predicate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import java.util.Optional;

public record FluidPredicate(Optional<RegistryEntryList<Fluid>> fluids, Optional<StatePredicate> state) {
	public static Codec<FluidPredicate> CODEC;
	public boolean test(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<RegistryEntryList<Fluid>> tag;
		private Optional<StatePredicate> state;
		public Builder() { throw new UnsupportedOperationException(); }
		public static FluidPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public FluidPredicate.Builder fluid(Fluid fluid) { throw new UnsupportedOperationException(); }
		public FluidPredicate.Builder tag(RegistryEntryList<Fluid> tag) { throw new UnsupportedOperationException(); }
		public FluidPredicate.Builder state(StatePredicate state) { throw new UnsupportedOperationException(); }
		public FluidPredicate build() { throw new UnsupportedOperationException(); }
	}
}
