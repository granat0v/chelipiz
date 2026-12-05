package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import java.util.Optional;

public class ChangedDimensionCriterion extends AbstractCriterion<ChangedDimensionCriterion.Conditions> {
	public Codec<ChangedDimensionCriterion.Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, RegistryKey<World> from, RegistryKey<World> to) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<RegistryKey<World>> from, Optional<RegistryKey<World>> to) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> create() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> create(RegistryKey<World> from, RegistryKey<World> to) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> to(RegistryKey<World> to) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> from(RegistryKey<World> from) { throw new UnsupportedOperationException(); }
		public boolean matches(RegistryKey<World> from, RegistryKey<World> to) { throw new UnsupportedOperationException(); }
	}
}
