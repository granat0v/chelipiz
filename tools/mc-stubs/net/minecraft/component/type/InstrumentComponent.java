package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Instrument;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import java.util.Optional;
import java.util.function.Consumer;

public record InstrumentComponent(LazyRegistryEntryReference<Instrument> instrument) implements TooltipAppender {
	public static Codec<InstrumentComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, InstrumentComponent> PACKET_CODEC;
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry<Instrument>> getInstrument(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
}
