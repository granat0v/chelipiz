package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.map.MapState;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.function.Consumer;

public record MapIdComponent(int id) implements TooltipAppender {
	public static Codec<MapIdComponent> CODEC;
	public static PacketCodec<ByteBuf, MapIdComponent> PACKET_CODEC;
	private static Text LOCKED_TOOLTIP_TEXT;
	private static int MAX_MAP_SCALE;
	public String asString() { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
