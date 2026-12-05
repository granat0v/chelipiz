package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import java.util.List;
import java.util.Optional;

public class SetFireworkExplosionLootFunction extends ConditionalLootFunction {
	public static FireworkExplosionComponent DEFAULT_EXPLOSION;
	public static MapCodec<SetFireworkExplosionLootFunction> CODEC;
	public Optional<FireworkExplosionComponent.Type> shape;
	public Optional<IntList> colors;
	public Optional<IntList> fadeColors;
	public Optional<Boolean> trail;
	public Optional<Boolean> twinkle;
	public SetFireworkExplosionLootFunction(List<LootCondition> conditions, Optional<FireworkExplosionComponent.Type> shape, Optional<IntList> colors, Optional<IntList> fadeColors, Optional<Boolean> trail, Optional<Boolean> twinkle) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	private FireworkExplosionComponent applyToExplosion(FireworkExplosionComponent current) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetFireworkExplosionLootFunction> getType() { throw new UnsupportedOperationException(); }
	public SetFireworkExplosionLootFunction() {}
}
