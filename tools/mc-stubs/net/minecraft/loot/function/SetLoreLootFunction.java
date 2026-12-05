package net.minecraft.loot.function;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.collection.ListOperation;
import net.minecraft.util.context.ContextParameter;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;

public class SetLoreLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetLoreLootFunction> CODEC;
	private List<Text> lore;
	private ListOperation operation;
	private Optional<LootContext.EntityReference> entity;
	public SetLoreLootFunction(List<LootCondition> conditions, List<Text> lore, ListOperation operation, Optional<LootContext.EntityReference> entity) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetLoreLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	private List<Text> buildNewLore(LoreComponent current, LootContext context) { throw new UnsupportedOperationException(); }
	public static SetLoreLootFunction.Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<SetLoreLootFunction.Builder> {
		private Optional<LootContext.EntityReference> target;
		private ImmutableList.Builder<Text> lore;
		private ListOperation operation;
		public SetLoreLootFunction.Builder operation(ListOperation operation) { throw new UnsupportedOperationException(); }
		public SetLoreLootFunction.Builder target(LootContext.EntityReference target) { throw new UnsupportedOperationException(); }
		public SetLoreLootFunction.Builder lore(Text loreText) { throw new UnsupportedOperationException(); }
		protected SetLoreLootFunction.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
	}
	public SetLoreLootFunction() {}
}
