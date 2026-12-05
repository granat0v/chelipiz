package net.minecraft.component.type;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import org.apache.commons.lang3.function.TriConsumer;
import org.jspecify.annotations.Nullable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public record AttributeModifiersComponent(List<AttributeModifiersComponent.Entry> modifiers) {
	public static AttributeModifiersComponent DEFAULT;
	public static Codec<AttributeModifiersComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, AttributeModifiersComponent> PACKET_CODEC;
	public static DecimalFormat DECIMAL_FORMAT;
	public static AttributeModifiersComponent.Builder builder() { throw new UnsupportedOperationException(); }
	public AttributeModifiersComponent with(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot) { throw new UnsupportedOperationException(); }
	public void applyModifiers(AttributeModifierSlot slot, TriConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier, AttributeModifiersComponent.Display> attributeConsumer) { throw new UnsupportedOperationException(); }
	public void applyModifiers(AttributeModifierSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeConsumer) { throw new UnsupportedOperationException(); }
	public void applyModifiers(EquipmentSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeConsumer) { throw new UnsupportedOperationException(); }
	public double applyOperations(RegistryEntry<EntityAttribute> attribute, double base, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableList.Builder<AttributeModifiersComponent.Entry> entries;
		public Builder() { throw new UnsupportedOperationException(); }
		public AttributeModifiersComponent.Builder add(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot) { throw new UnsupportedOperationException(); }
		public AttributeModifiersComponent.Builder add(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot, AttributeModifiersComponent.Display display) { throw new UnsupportedOperationException(); }
		public AttributeModifiersComponent build() { throw new UnsupportedOperationException(); }
	}
	public interface Display {
		public static final Codec<AttributeModifiersComponent.Display> CODEC = null;
		public static final PacketCodec<RegistryByteBuf, AttributeModifiersComponent.Display> PACKET_CODEC = null;
		static AttributeModifiersComponent.Display getDefault() { throw new UnsupportedOperationException(); }
		static AttributeModifiersComponent.Display getHidden() { throw new UnsupportedOperationException(); }
		static AttributeModifiersComponent.Display createOverride(Text text) { throw new UnsupportedOperationException(); }
		AttributeModifiersComponent.Display.Type getType();
		void addTooltip(Consumer<Text> textConsumer, PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier);
		public record Default() implements AttributeModifiersComponent.Display {
			static AttributeModifiersComponent.Display.Default INSTANCE;
			static MapCodec<AttributeModifiersComponent.Display.Default> CODEC;
			static PacketCodec<RegistryByteBuf, AttributeModifiersComponent.Display.Default> PACKET_CODEC;
			public AttributeModifiersComponent.Display.Type getType() { throw new UnsupportedOperationException(); }
			public void addTooltip(Consumer<Text> textConsumer, PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
		}
		public record Hidden() implements AttributeModifiersComponent.Display {
			static AttributeModifiersComponent.Display.Hidden INSTANCE;
			static MapCodec<AttributeModifiersComponent.Display.Hidden> CODEC;
			static PacketCodec<RegistryByteBuf, AttributeModifiersComponent.Display.Hidden> PACKET_CODEC;
			public AttributeModifiersComponent.Display.Type getType() { throw new UnsupportedOperationException(); }
			public void addTooltip(Consumer<Text> textConsumer, PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
		}
		public record OverrideDisplay(Text value) implements AttributeModifiersComponent.Display {
			static MapCodec<AttributeModifiersComponent.Display.OverrideDisplay> CODEC;
			static PacketCodec<RegistryByteBuf, AttributeModifiersComponent.Display.OverrideDisplay> PACKET_CODEC;
			public AttributeModifiersComponent.Display.Type getType() { throw new UnsupportedOperationException(); }
			public void addTooltip(Consumer<Text> textConsumer, PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
		}
		public enum Type implements StringIdentifiable {
			DEFAULT, HIDDEN, OVERRIDE;
			Type() {}
			static Codec<AttributeModifiersComponent.Display.Type> CODEC;
			private static IntFunction<AttributeModifiersComponent.Display.Type> INDEX_MAPPER;
			static PacketCodec<ByteBuf, AttributeModifiersComponent.Display.Type> PACKET_CODEC;
			private String id;
			private int index;
			public MapCodec<? extends AttributeModifiersComponent.Display> codec;
			private PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec;
			Type(String id, int index, MapCodec<? extends AttributeModifiersComponent.Display> codec, PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec) { throw new UnsupportedOperationException(); }
			public String asString() { throw new UnsupportedOperationException(); }
			private int getIndex() { throw new UnsupportedOperationException(); }
			private PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> getPacketCodec() { throw new UnsupportedOperationException(); }
		}
	}
	public record Entry(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot, AttributeModifiersComponent.Display display) {
		public static Codec<AttributeModifiersComponent.Entry> CODEC;
		public static PacketCodec<RegistryByteBuf, AttributeModifiersComponent.Entry> PACKET_CODEC;
		public boolean matches(RegistryEntry<EntityAttribute> attribute, Identifier modifierId) { throw new UnsupportedOperationException(); }
	}
}
