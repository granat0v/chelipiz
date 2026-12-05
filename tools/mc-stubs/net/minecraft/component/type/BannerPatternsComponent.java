package net.minecraft.component.type;

import com.google.common.collect.ImmutableList;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public record BannerPatternsComponent(List<BannerPatternsComponent.Layer> layers) implements TooltipAppender {
	private static Logger LOGGER;
	public static BannerPatternsComponent DEFAULT;
	public static Codec<BannerPatternsComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, BannerPatternsComponent> PACKET_CODEC;
	private static int MAX_TOOLTIP_LAYERS;
	public BannerPatternsComponent withoutTopLayer() { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableList.Builder<BannerPatternsComponent.Layer> entries;
		public BannerPatternsComponent.Builder add(RegistryEntryLookup<BannerPattern> patternLookup, RegistryKey<BannerPattern> pattern, DyeColor color) { throw new UnsupportedOperationException(); }
		public BannerPatternsComponent.Builder add(RegistryEntry<BannerPattern> pattern, DyeColor color) { throw new UnsupportedOperationException(); }
		public BannerPatternsComponent.Builder add(BannerPatternsComponent.Layer layer) { throw new UnsupportedOperationException(); }
		public BannerPatternsComponent.Builder addAll(BannerPatternsComponent patterns) { throw new UnsupportedOperationException(); }
		public BannerPatternsComponent build() { throw new UnsupportedOperationException(); }
	}
	public record Layer(RegistryEntry<BannerPattern> pattern, DyeColor color) {
		public static Codec<BannerPatternsComponent.Layer> CODEC;
		public static PacketCodec<RegistryByteBuf, BannerPatternsComponent.Layer> PACKET_CODEC;
		public MutableText getTooltipText() { throw new UnsupportedOperationException(); }
	}
}
