package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.context.ContextParameter;
import java.util.List;
import java.util.Set;

public class FillPlayerHeadLootFunction extends ConditionalLootFunction {
	public static MapCodec<FillPlayerHeadLootFunction> CODEC;
	private LootContext.EntityReference entity;
	public FillPlayerHeadLootFunction(List<LootCondition> conditions, LootContext.EntityReference entity) { throw new UnsupportedOperationException(); }
	public LootFunctionType<FillPlayerHeadLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(LootContext.EntityReference target) { throw new UnsupportedOperationException(); }
	public FillPlayerHeadLootFunction() {}
}
