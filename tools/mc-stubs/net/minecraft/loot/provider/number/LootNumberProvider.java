package net.minecraft.loot.provider.number;

import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextAware;

public interface LootNumberProvider extends LootContextAware {
	float nextFloat(LootContext context);
	default int nextInt(LootContext context) { throw new UnsupportedOperationException(); }
	LootNumberProviderType getType();
}
