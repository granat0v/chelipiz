package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public class EnterBlockCriterion extends AbstractCriterion<EnterBlockCriterion.Conditions> {
	public Codec<EnterBlockCriterion.Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, BlockState state) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<RegistryEntry<Block>> block, Optional<StatePredicate> state) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		private static DataResult<Conditions> validate(Conditions conditions) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> block(Block block) { throw new UnsupportedOperationException(); }
		public boolean matches(BlockState blockState) { throw new UnsupportedOperationException(); }
	}
}
