package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class ToggleTooltipsLootFunction extends ConditionalLootFunction {
	public static MapCodec<ToggleTooltipsLootFunction> CODEC;
	private Map<ComponentType<?>, Boolean> toggles;
	public ToggleTooltipsLootFunction(List<LootCondition> conditions, Map<ComponentType<?>, Boolean> toggles) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public LootFunctionType<ToggleTooltipsLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ToggleTooltipsLootFunction() {}
}
