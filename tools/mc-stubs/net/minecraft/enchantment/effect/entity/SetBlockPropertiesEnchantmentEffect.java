package net.minecraft.enchantment.effect.entity;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.component.type.BlockStateComponent;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.event.GameEvent;
import java.util.Optional;

public record SetBlockPropertiesEnchantmentEffect(BlockStateComponent properties, Vec3i offset, Optional<RegistryEntry<GameEvent>> triggerGameEvent) implements EnchantmentEntityEffect {
	public static MapCodec<SetBlockPropertiesEnchantmentEffect> CODEC;
	public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) { throw new UnsupportedOperationException(); }
	public MapCodec<SetBlockPropertiesEnchantmentEffect> getCodec() { throw new UnsupportedOperationException(); }
}
