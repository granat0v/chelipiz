package net.minecraft.component.type;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.potion.Potion;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.World;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Consumer;

public record PotionContentsComponent(Optional<RegistryEntry<Potion>> potion, Optional<Integer> customColor, List<StatusEffectInstance> customEffects, Optional<String> customName) implements Consumable, TooltipAppender {
	public static PotionContentsComponent DEFAULT;
	private static Text NONE_TEXT;
	public static int EFFECTLESS_COLOR;
	private static Codec<PotionContentsComponent> BASE_CODEC;
	public static Codec<PotionContentsComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, PotionContentsComponent> PACKET_CODEC;
	public static ItemStack createStack(Item item, RegistryEntry<Potion> potion) { throw new UnsupportedOperationException(); }
	public boolean matches(RegistryEntry<Potion> potionEntry) { throw new UnsupportedOperationException(); }
	public Iterable<StatusEffectInstance> getEffects() { throw new UnsupportedOperationException(); }
	public void forEachEffect(Consumer<StatusEffectInstance> effectConsumer, float durationMultiplier) { throw new UnsupportedOperationException(); }
	public PotionContentsComponent with(RegistryEntry<Potion> newPotion) { throw new UnsupportedOperationException(); }
	public PotionContentsComponent with(StatusEffectInstance customEffect) { throw new UnsupportedOperationException(); }
	public int getColor() { throw new UnsupportedOperationException(); }
	public int getColor(int defaultColor) { throw new UnsupportedOperationException(); }
	public Text getName(String prefix) { throw new UnsupportedOperationException(); }
	public static OptionalInt mixColors(Iterable<StatusEffectInstance> effects) { throw new UnsupportedOperationException(); }
	public boolean hasEffects() { throw new UnsupportedOperationException(); }
	public void apply(LivingEntity user, float durationMultiplier) { throw new UnsupportedOperationException(); }
	public static void buildTooltip(Iterable<StatusEffectInstance> effects, Consumer<Text> textConsumer, float durationMultiplier, float tickRate) { throw new UnsupportedOperationException(); }
	public static MutableText getEffectText(RegistryEntry<StatusEffect> effect, int amplifier) { throw new UnsupportedOperationException(); }
	public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
