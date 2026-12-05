package net.minecraft.item;

import com.google.common.collect.ImmutableBiMap;
import net.minecraft.block.Block;
import net.minecraft.block.CopperBlockSet;
import java.util.function.Consumer;
import java.util.function.Function;

public record CopperBlockItemSet(Item unaffected, Item exposed, Item weathered, Item oxidized, Item waxed, Item waxedExposed, Item waxedWeathered, Item waxedOxidized) {
	public static CopperBlockItemSet create(CopperBlockSet blockSet, Function<Block, Item> registerFunction) { throw new UnsupportedOperationException(); }
	public ImmutableBiMap<Item, Item> getWaxingMap() { throw new UnsupportedOperationException(); }
	public void forEach(Consumer<Item> consumer) { throw new UnsupportedOperationException(); }
}
