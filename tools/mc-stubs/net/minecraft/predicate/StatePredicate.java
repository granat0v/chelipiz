package net.minecraft.predicate;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.BlockState;
import net.minecraft.fluid.FluidState;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.util.StringIdentifiable;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public record StatePredicate(List<StatePredicate.Condition> conditions) {
	private static Codec<List<StatePredicate.Condition>> CONDITION_LIST_CODEC;
	public static Codec<StatePredicate> CODEC;
	public static PacketCodec<ByteBuf, StatePredicate> PACKET_CODEC;
	public <S extends State<?, S>>boolean test(StateManager<?, S> stateManager, S container) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean test(FluidState state) { throw new UnsupportedOperationException(); }
	public Optional<String> findMissing(StateManager<?, ?> stateManager) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableList.Builder<StatePredicate.Condition> conditions;
		public Builder() { throw new UnsupportedOperationException(); }
		public static StatePredicate.Builder create() { throw new UnsupportedOperationException(); }
		public StatePredicate.Builder exactMatch(Property<?> property, String valueName) { throw new UnsupportedOperationException(); }
		public StatePredicate.Builder exactMatch(Property<Integer> property, int value) { throw new UnsupportedOperationException(); }
		public StatePredicate.Builder exactMatch(Property<Boolean> property, boolean value) { throw new UnsupportedOperationException(); }
		public <T extends Comparable<T> & StringIdentifiable>StatePredicate.Builder exactMatch(Property<T> property, T value) { throw new UnsupportedOperationException(); }
		public Optional<StatePredicate> build() { throw new UnsupportedOperationException(); }
	}
	record Condition(String key, StatePredicate.ValueMatcher valueMatcher) {
		public static PacketCodec<ByteBuf, StatePredicate.Condition> PACKET_CODEC;
		public <S extends State<?, S>>boolean test(StateManager<?, S> stateManager, S state) { throw new UnsupportedOperationException(); }
		public Optional<String> reportMissing(StateManager<?, ?> factory) { throw new UnsupportedOperationException(); }
	}
	record ExactValueMatcher(String value) implements StatePredicate.ValueMatcher {
		public static Codec<StatePredicate.ExactValueMatcher> CODEC;
		public static PacketCodec<ByteBuf, StatePredicate.ExactValueMatcher> PACKET_CODEC;
		public <T extends Comparable<T>>boolean test(State<?, ?> state, Property<T> property) { throw new UnsupportedOperationException(); }
	}
	record RangedValueMatcher(Optional<String> min, Optional<String> max) implements StatePredicate.ValueMatcher {
		public static Codec<StatePredicate.RangedValueMatcher> CODEC;
		public static PacketCodec<ByteBuf, StatePredicate.RangedValueMatcher> PACKET_CODEC;
		public <T extends Comparable<T>>boolean test(State<?, ?> state, Property<T> property) { throw new UnsupportedOperationException(); }
	}
	interface ValueMatcher {
		public static final Codec<StatePredicate.ValueMatcher> CODEC = null;
		public static final PacketCodec<ByteBuf, StatePredicate.ValueMatcher> PACKET_CODEC = null;
		<T extends Comparable<T>>boolean test(State<?, ?> state, Property<T> property);
	}
}
