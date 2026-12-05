package net.minecraft.loot.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.util.Util;
import java.util.List;

public class AllOfLootCondition extends AlternativeLootCondition {
	public static MapCodec<AllOfLootCondition> CODEC;
	public static Codec<AllOfLootCondition> INLINE_CODEC;
	public AllOfLootCondition(List<LootCondition> terms) { throw new UnsupportedOperationException(); }
	public static AllOfLootCondition create(List<LootCondition> terms) { throw new UnsupportedOperationException(); }
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public static AllOfLootCondition.Builder builder(LootCondition.Builder... terms) { throw new UnsupportedOperationException(); }
	public static class Builder extends AlternativeLootCondition.Builder {
		public Builder(LootCondition.Builder... builders) { throw new UnsupportedOperationException(); }
		public AllOfLootCondition.Builder and(LootCondition.Builder builder) { throw new UnsupportedOperationException(); }
		protected LootCondition build(List<LootCondition> terms) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public AllOfLootCondition() {}
}
