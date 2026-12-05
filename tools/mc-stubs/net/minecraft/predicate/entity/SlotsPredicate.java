package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.inventory.SlotRange;
import net.minecraft.inventory.SlotRanges;
import net.minecraft.inventory.StackReference;
import net.minecraft.inventory.StackReferenceGetter;
import net.minecraft.predicate.item.ItemPredicate;
import java.util.Map;
import java.util.Map.Entry;

public record SlotsPredicate(Map<SlotRange, ItemPredicate> slots) {
	public static Codec<SlotsPredicate> CODEC;
	public boolean matches(StackReferenceGetter stackReferenceGetter) { throw new UnsupportedOperationException(); }
	private static boolean matchesAnySlot(StackReferenceGetter stackReferenceGetter, ItemPredicate itemPredicate, IntList slotIds) { throw new UnsupportedOperationException(); }
}
