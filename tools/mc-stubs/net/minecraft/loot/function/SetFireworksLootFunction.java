package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.collection.ListOperation;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;

public class SetFireworksLootFunction extends ConditionalLootFunction {
	public static FireworksComponent DEFAULT_FIREWORKS;
	public static MapCodec<SetFireworksLootFunction> CODEC;
	private Optional<ListOperation.Values<FireworkExplosionComponent>> explosions;
	private Optional<Integer> flightDuration;
	public SetFireworksLootFunction(List<LootCondition> conditions, Optional<ListOperation.Values<FireworkExplosionComponent>> explosions, Optional<Integer> flightDuration) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	private FireworksComponent applyToFireworks(FireworksComponent current) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetFireworksLootFunction> getType() { throw new UnsupportedOperationException(); }
	public SetFireworksLootFunction() {}
}
