package net.minecraft.loot.function;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.Component;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootEntityValueSource;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import net.minecraft.util.context.ContextParameter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class CopyComponentsLootFunction extends ConditionalLootFunction {
	private static Codec<LootEntityValueSource<ComponentsAccess>> SOURCE_CODEC;
	public static MapCodec<CopyComponentsLootFunction> CODEC;
	private LootEntityValueSource<ComponentsAccess> source;
	private Optional<List<ComponentType<?>>> include;
	private Optional<List<ComponentType<?>>> exclude;
	private Predicate<ComponentType<?>> filter;
	public CopyComponentsLootFunction(List<LootCondition> conditions, LootEntityValueSource<ComponentsAccess> source, Optional<List<ComponentType<?>>> include, Optional<List<ComponentType<?>>> exclude) { throw new UnsupportedOperationException(); }
	public LootFunctionType<CopyComponentsLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static CopyComponentsLootFunction.Builder entity(ContextParameter<? extends Entity> parameter) { throw new UnsupportedOperationException(); }
	public static CopyComponentsLootFunction.Builder blockEntity(ContextParameter<? extends BlockEntity> parameter) { throw new UnsupportedOperationException(); }
	record BlockEntityComponentsSource(ContextParameter<? extends BlockEntity> contextParam) implements LootEntityValueSource.ContextComponentBased<BlockEntity, ComponentsAccess> {
		public ComponentsAccess get(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	}
	public static class Builder extends ConditionalLootFunction.Builder<CopyComponentsLootFunction.Builder> {
		private LootEntityValueSource<ComponentsAccess> source;
		private Optional<ImmutableList.Builder<ComponentType<?>>> include;
		private Optional<ImmutableList.Builder<ComponentType<?>>> exclude;
		public Builder(LootEntityValueSource<ComponentsAccess> source) { throw new UnsupportedOperationException(); }
		public CopyComponentsLootFunction.Builder include(ComponentType<?> type) { throw new UnsupportedOperationException(); }
		public CopyComponentsLootFunction.Builder exclude(ComponentType<?> type) { throw new UnsupportedOperationException(); }
		protected CopyComponentsLootFunction.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	record ComponentAccessSource<T>(ContextParameter<? extends T> contextParam) implements LootEntityValueSource.ContextComponentBased<T, ComponentsAccess> {
		public ComponentsAccess get(T componentsAccess) { throw new UnsupportedOperationException(); }
	}
	public CopyComponentsLootFunction() {}
}
