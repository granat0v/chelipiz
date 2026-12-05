package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public record SuspiciousStewEffectsComponent(List<SuspiciousStewEffectsComponent.StewEffect> effects) implements Consumable, TooltipAppender {
	public static SuspiciousStewEffectsComponent DEFAULT;
	public static int DEFAULT_DURATION;
	public static Codec<SuspiciousStewEffectsComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, SuspiciousStewEffectsComponent> PACKET_CODEC;
	public SuspiciousStewEffectsComponent with(SuspiciousStewEffectsComponent.StewEffect stewEffect) { throw new UnsupportedOperationException(); }
	public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public record StewEffect(RegistryEntry<StatusEffect> effect, int duration) {
		public static Codec<SuspiciousStewEffectsComponent.StewEffect> CODEC;
		public static PacketCodec<RegistryByteBuf, SuspiciousStewEffectsComponent.StewEffect> PACKET_CODEC;
		public StatusEffectInstance createStatusEffectInstance() { throw new UnsupportedOperationException(); }
	}
}
