package net.minecraft.entity.spawn;

import com.mojang.serialization.Codec;
import net.minecraft.entity.VariantSelectorProvider;
import java.util.List;

public record SpawnConditionSelectors(List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> selectors) {
	public static SpawnConditionSelectors EMPTY;
	public static Codec<SpawnConditionSelectors> CODEC;
	public static SpawnConditionSelectors createSingle(SpawnCondition condition, int priority) { throw new UnsupportedOperationException(); }
	public static SpawnConditionSelectors createFallback(int priority) { throw new UnsupportedOperationException(); }
}
