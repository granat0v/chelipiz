package net.minecraft.predicate.block;

import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;

public class BlockStatePredicate implements Predicate<BlockState> {
	public static Predicate<BlockState> ANY;
	private StateManager<Block, BlockState> manager;
	private Map<Property<?>, Predicate<Object>> propertyTests;
	public BlockStatePredicate(StateManager<Block, BlockState> manager) { throw new UnsupportedOperationException(); }
	public static BlockStatePredicate forBlock(Block block) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState blockState) { throw new UnsupportedOperationException(); }
	protected <T extends Comparable<T>>boolean testProperty(BlockState blockState, Property<T> property, Predicate<Object> predicate) { throw new UnsupportedOperationException(); }
	public <V extends Comparable<V>>BlockStatePredicate with(Property<V> property, Predicate<Object> predicate) { throw new UnsupportedOperationException(); }
	public BlockStatePredicate() {}
}
