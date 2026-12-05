package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.World;
import java.util.List;
import java.util.function.Consumer;

public record OminousBottleAmplifierComponent(int value) implements Consumable, TooltipAppender {
	public static int DURATION;
	public static int MIN_VALUE;
	public static int MAX_VALUE;
	public static Codec<OminousBottleAmplifierComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, OminousBottleAmplifierComponent> PACKET_CODEC;
	public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
