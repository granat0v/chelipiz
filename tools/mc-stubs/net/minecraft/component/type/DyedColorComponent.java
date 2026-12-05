package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.DyeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

public record DyedColorComponent(int rgb) implements TooltipAppender {
	public static Codec<DyedColorComponent> CODEC;
	public static PacketCodec<ByteBuf, DyedColorComponent> PACKET_CODEC;
	public static int DEFAULT_COLOR;
	public static int getColor(ItemStack stack, int defaultColor) { throw new UnsupportedOperationException(); }
	public static ItemStack setColor(ItemStack stack, List<DyeItem> dyes) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
