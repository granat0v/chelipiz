package net.minecraft.structure.rule.blockentity;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootTable;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class AppendLootRuleBlockEntityModifier implements RuleBlockEntityModifier {
	public static MapCodec<AppendLootRuleBlockEntityModifier> CODEC;
	private RegistryKey<LootTable> lootTable;
	public AppendLootRuleBlockEntityModifier(RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	public NbtCompound modifyBlockEntityNbt(Random random, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public RuleBlockEntityModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public AppendLootRuleBlockEntityModifier() {}
}
