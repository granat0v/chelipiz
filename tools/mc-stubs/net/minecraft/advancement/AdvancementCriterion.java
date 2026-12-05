package net.minecraft.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.advancement.criterion.Criterion;
import net.minecraft.advancement.criterion.CriterionConditions;
import net.minecraft.util.dynamic.Codecs;

public record AdvancementCriterion<T>(Criterion<T> trigger, T conditions) {
	private static MapCodec<AdvancementCriterion<?>> MAP_CODEC;
	public static Codec<AdvancementCriterion<?>> CODEC;
	private static <C extends CriterionConditions>MapCodec<AdvancementCriterion<C>> buildMapCodec() { throw new UnsupportedOperationException(); }
	private static <T extends CriterionConditions>Codec<AdvancementCriterion<T>> getCodec(Criterion<T> criterion) { throw new UnsupportedOperationException(); }
}
