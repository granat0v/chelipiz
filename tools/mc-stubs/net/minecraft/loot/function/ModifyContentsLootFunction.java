package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.ContainerComponentModifier;
import net.minecraft.loot.ContainerComponentModifiers;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import java.util.List;

public class ModifyContentsLootFunction extends ConditionalLootFunction {
	public static MapCodec<ModifyContentsLootFunction> CODEC;
	private ContainerComponentModifier<?> component;
	private LootFunction modifier;
	public ModifyContentsLootFunction(List<LootCondition> conditions, ContainerComponentModifier<?> component, LootFunction modifier) { throw new UnsupportedOperationException(); }
	public LootFunctionType<ModifyContentsLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public ModifyContentsLootFunction() {}
}
