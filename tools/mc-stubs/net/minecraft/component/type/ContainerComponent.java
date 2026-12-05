package net.minecraft.component.type;

import com.google.common.collect.Iterables;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.collection.DefaultedList;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.Consumer;
import java.util.stream.Stream;

public final class ContainerComponent implements TooltipAppender {
	private static int NO_ITEMS;
	private static int MAX_SLOTS;
	private static int MAX_TOOLTIP_ITEMS;
	public static ContainerComponent DEFAULT;
	public static Codec<ContainerComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, ContainerComponent> PACKET_CODEC;
	public DefaultedList<ItemStack> stacks;
	private int hashCode;
	public ContainerComponent(DefaultedList<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public ContainerComponent(int size) { throw new UnsupportedOperationException(); }
	public ContainerComponent(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	private static ContainerComponent fromSlots(List<ContainerComponent.Slot> slots) { throw new UnsupportedOperationException(); }
	public static ContainerComponent fromStacks(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	private static int findLastNonEmptyIndex(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	private List<ContainerComponent.Slot> collectSlots() { throw new UnsupportedOperationException(); }
	public void copyTo(DefaultedList<ItemStack> target) { throw new UnsupportedOperationException(); }
	public ItemStack copyFirstStack() { throw new UnsupportedOperationException(); }
	public Stream<ItemStack> stream() { throw new UnsupportedOperationException(); }
	public Stream<ItemStack> streamNonEmpty() { throw new UnsupportedOperationException(); }
	public Iterable<ItemStack> iterateNonEmpty() { throw new UnsupportedOperationException(); }
	public Iterable<ItemStack> iterateNonEmptyCopy() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	record Slot(int index, ItemStack item) {
		public static Codec<ContainerComponent.Slot> CODEC;
	}
	public ContainerComponent() {}
}
