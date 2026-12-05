package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.StringNbtReader;
import java.util.List;

public class SetCustomDataLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetCustomDataLootFunction> CODEC;
	private NbtCompound nbt;
	public SetCustomDataLootFunction(List<LootCondition> conditions, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetCustomDataLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public SetCustomDataLootFunction() {}
}
