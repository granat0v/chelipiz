package net.minecraft.enchantment.effect;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.context.ContextType;
import java.util.Optional;

public record EnchantmentEffectEntry<T>(T effect, Optional<LootCondition> requirements) {
	public static Codec<LootCondition> createRequirementsCodec(ContextType lootContextType) { throw new UnsupportedOperationException(); }
	public static <T>Codec<EnchantmentEffectEntry<T>> createCodec(Codec<T> effectCodec, ContextType lootContextType) { throw new UnsupportedOperationException(); }
	public boolean test(LootContext context) { throw new UnsupportedOperationException(); }
}
