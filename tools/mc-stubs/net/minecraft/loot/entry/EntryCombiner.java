package net.minecraft.loot.entry;

import net.minecraft.loot.LootChoice;
import net.minecraft.loot.context.LootContext;
import java.util.Objects;
import java.util.function.Consumer;

interface EntryCombiner {
	public static final EntryCombiner ALWAYS_FALSE = null;
	public static final EntryCombiner ALWAYS_TRUE = null;
	boolean expand(LootContext context, Consumer<LootChoice> choiceConsumer);
	default EntryCombiner and(EntryCombiner other) { throw new UnsupportedOperationException(); }
	default EntryCombiner or(EntryCombiner other) { throw new UnsupportedOperationException(); }
}
