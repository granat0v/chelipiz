package net.minecraft.loot.condition;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.Util;
import java.util.List;

public class AnyOfLootCondition extends AlternativeLootCondition {
	public static MapCodec<AnyOfLootCondition> CODEC;
	public AnyOfLootCondition(List<LootCondition> terms) { throw new UnsupportedOperationException(); }
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public static AnyOfLootCondition.Builder builder(LootCondition.Builder... terms) { throw new UnsupportedOperationException(); }
	public static class Builder extends AlternativeLootCondition.Builder {
		public Builder(LootCondition.Builder... builders) { throw new UnsupportedOperationException(); }
		public AnyOfLootCondition.Builder or(LootCondition.Builder builder) { throw new UnsupportedOperationException(); }
		protected LootCondition build(List<LootCondition> terms) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public AnyOfLootCondition() {}
}
