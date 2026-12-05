package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.List;
import java.util.function.Consumer;

public record BeesComponent(List<BeehiveBlockEntity.BeeData> bees) implements TooltipAppender {
	public static Codec<BeesComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, BeesComponent> PACKET_CODEC;
	public static int MAX_BEES;
	public static BeesComponent DEFAULT;
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
