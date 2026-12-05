package net.minecraft.component.type;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import java.util.List;
import java.util.function.Consumer;

public record LoreComponent(List<Text> lines, List<Text> styledLines) implements TooltipAppender {
	public static LoreComponent DEFAULT;
	public static int MAX_LORES;
	private static Style STYLE;
	public static Codec<LoreComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, LoreComponent> PACKET_CODEC;
	public LoreComponent with(Text line) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
