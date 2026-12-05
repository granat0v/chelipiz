package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentChanges;
import net.minecraft.component.ComponentType;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import java.util.List;

public class SetComponentsLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetComponentsLootFunction> CODEC;
	private ComponentChanges changes;
	public SetComponentsLootFunction(List<LootCondition> conditions, ComponentChanges changes) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetComponentsLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static <T>ConditionalLootFunction.Builder<?> builder(ComponentType<T> componentType, T value) { throw new UnsupportedOperationException(); }
	public SetComponentsLootFunction() {}
}
