package net.minecraft.inventory;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.util.dynamic.Codecs;

public record StackWithSlot(int slot, ItemStack stack) {
	public static Codec<StackWithSlot> CODEC;
	public boolean isValidSlot(int inventorySize) { throw new UnsupportedOperationException(); }
}
