package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public class CuredZombieVillagerCriterion extends AbstractCriterion<CuredZombieVillagerCriterion.Conditions> {
	public Codec<CuredZombieVillagerCriterion.Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, ZombieEntity zombie, VillagerEntity villager) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<LootContextPredicate> zombie, Optional<LootContextPredicate> villager) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> any() { throw new UnsupportedOperationException(); }
		public boolean matches(LootContext zombieContext, LootContext villagerContext) { throw new UnsupportedOperationException(); }
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
