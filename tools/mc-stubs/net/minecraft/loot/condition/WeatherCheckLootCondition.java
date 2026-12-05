package net.minecraft.loot.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.server.world.ServerWorld;
import java.util.Optional;

public record WeatherCheckLootCondition(Optional<Boolean> raining, Optional<Boolean> thundering) implements LootCondition {
	public static MapCodec<WeatherCheckLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static WeatherCheckLootCondition.Builder create() { throw new UnsupportedOperationException(); }
	public static class Builder implements LootCondition.Builder {
		private Optional<Boolean> raining;
		private Optional<Boolean> thundering;
		public WeatherCheckLootCondition.Builder raining(boolean raining) { throw new UnsupportedOperationException(); }
		public WeatherCheckLootCondition.Builder thundering(boolean thundering) { throw new UnsupportedOperationException(); }
		public WeatherCheckLootCondition build() { throw new UnsupportedOperationException(); }
	}
}
