package net.minecraft.structure.rule.blockentity;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface RuleBlockEntityModifierType<P> {
	public static final RuleBlockEntityModifierType<ClearRuleBlockEntityModifier> CLEAR = null;
	public static final RuleBlockEntityModifierType<PassthroughRuleBlockEntityModifier> PASSTHROUGH = null;
	public static final RuleBlockEntityModifierType<AppendStaticRuleBlockEntityModifier> APPEND_STATIC = null;
	public static final RuleBlockEntityModifierType<AppendLootRuleBlockEntityModifier> APPEND_LOOT = null;
	MapCodec<P> codec();
	private static <P extends RuleBlockEntityModifier>RuleBlockEntityModifierType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
