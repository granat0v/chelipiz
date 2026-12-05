package net.minecraft.block.entity;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

public record Sherds(Optional<Item> back, Optional<Item> left, Optional<Item> right, Optional<Item> front) implements TooltipAppender {
	public static Sherds DEFAULT;
	public static Codec<Sherds> CODEC;
	public static PacketCodec<RegistryByteBuf, Sherds> PACKET_CODEC;
	private static Optional<Item> getSherd(List<Item> sherds, int index) { throw new UnsupportedOperationException(); }
	public List<Item> toList() { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	private static void appendSherdTooltip(Consumer<Text> textConsumer, Optional<Item> sherdItem) { throw new UnsupportedOperationException(); }
}
