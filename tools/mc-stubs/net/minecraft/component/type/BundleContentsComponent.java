package net.minecraft.component.type;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.screen.slot.Slot;
import org.apache.commons.lang3.math.Fraction;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public final class BundleContentsComponent implements TooltipData {
	private static Fraction NESTED_BUNDLE_OCCUPANCY;
	public static int NO_SELECTED_SLOT;
	public static BundleContentsComponent DEFAULT;
	public static Codec<BundleContentsComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, BundleContentsComponent> PACKET_CODEC;
	public List<ItemStack> stacks;
	public Fraction occupancy;
	public int selectedStackIndex;
	public BundleContentsComponent(List<ItemStack> stacks, Fraction occupancy, int selectedStackIndex) { throw new UnsupportedOperationException(); }
	private static DataResult<BundleContentsComponent> validateOccupancy(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public BundleContentsComponent(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	private static Fraction calculateOccupancy(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	static Fraction getOccupancy(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean canBeBundled(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getNumberOfStacksShown() { throw new UnsupportedOperationException(); }
	public ItemStack get(int index) { throw new UnsupportedOperationException(); }
	public Stream<ItemStack> stream() { throw new UnsupportedOperationException(); }
	public Iterable<ItemStack> iterate() { throw new UnsupportedOperationException(); }
	public Iterable<ItemStack> iterateCopy() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public Fraction getOccupancy() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public int getSelectedStackIndex() { throw new UnsupportedOperationException(); }
	public boolean hasSelectedStack() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private List<ItemStack> stacks;
		private Fraction occupancy;
		private int selectedStackIndex;
		public Builder(BundleContentsComponent base) { throw new UnsupportedOperationException(); }
		public BundleContentsComponent.Builder clear() { throw new UnsupportedOperationException(); }
		private int getInsertionIndex(ItemStack stack) { throw new UnsupportedOperationException(); }
		private int getMaxAllowed(ItemStack stack) { throw new UnsupportedOperationException(); }
		public int add(ItemStack stack) { throw new UnsupportedOperationException(); }
		public int add(Slot slot, PlayerEntity player) { throw new UnsupportedOperationException(); }
		public void setSelectedStackIndex(int index) { throw new UnsupportedOperationException(); }
		private boolean isOutOfBounds(int index) { throw new UnsupportedOperationException(); }
		public ItemStack removeSelected() { throw new UnsupportedOperationException(); }
		public Fraction getOccupancy() { throw new UnsupportedOperationException(); }
		public BundleContentsComponent build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public BundleContentsComponent() {}
}
