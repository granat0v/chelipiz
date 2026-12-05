package net.minecraft.item;

import it.unimi.dsi.fastutil.Hash.Strategy;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public class ItemStackSet {
	private static Strategy<? super ItemStack> HASH_STRATEGY;
	public static Set<ItemStack> create() { throw new UnsupportedOperationException(); }
}
