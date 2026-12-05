package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.DyeColor;
import java.util.List;

public class SetBannerPatternLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetBannerPatternLootFunction> CODEC;
	private BannerPatternsComponent patterns;
	private boolean append;
	public SetBannerPatternLootFunction(List<LootCondition> conditions, BannerPatternsComponent patterns, boolean append) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetBannerPatternLootFunction> getType() { throw new UnsupportedOperationException(); }
	public static Builder builder(boolean append) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private BannerPatternsComponent.Builder patterns;
		private boolean append;
		public Builder(boolean append) { throw new UnsupportedOperationException(); }
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public Builder pattern(RegistryEntry<BannerPattern> pattern, DyeColor color) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public SetBannerPatternLootFunction() {}
}
