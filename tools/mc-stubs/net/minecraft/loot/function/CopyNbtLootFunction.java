package net.minecraft.loot.function;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.nbt.ContextLootNbtProvider;
import net.minecraft.loot.provider.nbt.LootNbtProvider;
import net.minecraft.loot.provider.nbt.LootNbtProviderTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.context.ContextParameter;
import org.apache.commons.lang3.mutable.MutableObject;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class CopyNbtLootFunction extends ConditionalLootFunction {
	public static MapCodec<CopyNbtLootFunction> CODEC;
	private LootNbtProvider source;
	private List<CopyNbtLootFunction.Operation> operations;
	public CopyNbtLootFunction(List<LootCondition> conditions, LootNbtProvider source, List<CopyNbtLootFunction.Operation> operations) { throw new UnsupportedOperationException(); }
	public LootFunctionType<CopyNbtLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static CopyNbtLootFunction.Builder builder(LootNbtProvider source) { throw new UnsupportedOperationException(); }
	public static CopyNbtLootFunction.Builder builder(LootContext.EntityReference target) { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<CopyNbtLootFunction.Builder> {
		private LootNbtProvider source;
		private List<CopyNbtLootFunction.Operation> operations;
		public Builder(LootNbtProvider source) { throw new UnsupportedOperationException(); }
		public CopyNbtLootFunction.Builder withOperation(String sourcePath, String targetPath, CopyNbtLootFunction.Operator operator) { throw new UnsupportedOperationException(); }
		public CopyNbtLootFunction.Builder withOperation(String sourcePath, String targetPath) { throw new UnsupportedOperationException(); }
		protected CopyNbtLootFunction.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	record Operation(NbtPathArgumentType.NbtPath parsedSourcePath, NbtPathArgumentType.NbtPath parsedTargetPath, CopyNbtLootFunction.Operator operator) {
		public static Codec<CopyNbtLootFunction.Operation> CODEC;
		public void execute(Supplier<NbtElement> itemNbtGetter, NbtElement sourceEntityNbt) { throw new UnsupportedOperationException(); }
	}
	public enum Operator implements StringIdentifiable {
		REPLACE, APPEND, MERGE;
		Operator() {}
		public static Codec<CopyNbtLootFunction.Operator> CODEC;
		private String name;
		public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		Operator(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public CopyNbtLootFunction() {}
}
