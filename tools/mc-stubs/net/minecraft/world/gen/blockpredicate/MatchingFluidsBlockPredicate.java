package net.minecraft.world.gen.blockpredicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.fluid.Fluid;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.math.Vec3i;

class MatchingFluidsBlockPredicate extends OffsetPredicate {
	public static MapCodec<MatchingFluidsBlockPredicate> CODEC;
	private RegistryEntryList<Fluid> fluids;
	public MatchingFluidsBlockPredicate(Vec3i offset, RegistryEntryList<Fluid> fluids) { throw new UnsupportedOperationException(); }
	protected boolean test(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPredicateType<?> getType() { throw new UnsupportedOperationException(); }
	public MatchingFluidsBlockPredicate() {}
}
