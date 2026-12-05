package net.minecraft.loot.condition;

import com.mojang.serialization.MapCodec;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.random.Random;
import java.util.Set;

public class SurvivesExplosionLootCondition implements LootCondition {
	private static SurvivesExplosionLootCondition INSTANCE;
	public static MapCodec<SurvivesExplosionLootCondition> CODEC;
	public SurvivesExplosionLootCondition() { throw new UnsupportedOperationException(); }
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder() { throw new UnsupportedOperationException(); }
}
