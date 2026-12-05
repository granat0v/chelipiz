package net.minecraft.block;

import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.Optional;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public interface Oxidizable extends Degradable<Oxidizable.OxidationLevel> {
	public static final com.google.common.base.Supplier<BiMap<Block, Block>> OXIDATION_LEVEL_INCREASES_GUAVA = null;
	public static final Supplier<BiMap<Block, Block>> OXIDATION_LEVEL_INCREASES = null;
	public static final com.google.common.base.Supplier<BiMap<Block, Block>> OXIDATION_LEVEL_DECREASES_GUAVA = null;
	public static final Supplier<BiMap<Block, Block>> OXIDATION_LEVEL_DECREASES = null;
	static Optional<Block> getDecreasedOxidationBlock(Block block) { throw new UnsupportedOperationException(); }
	static Block getUnaffectedOxidationBlock(Block block) { throw new UnsupportedOperationException(); }
	static Optional<BlockState> getDecreasedOxidationState(BlockState state) { throw new UnsupportedOperationException(); }
	static Optional<Block> getIncreasedOxidationBlock(Block block) { throw new UnsupportedOperationException(); }
	static BlockState getUnaffectedOxidationState(BlockState state) { throw new UnsupportedOperationException(); }
	default Optional<BlockState> getDegradationResult(BlockState state) { throw new UnsupportedOperationException(); }
	default float getDegradationChanceMultiplier() { throw new UnsupportedOperationException(); }
	enum OxidationLevel implements StringIdentifiable {
		UNAFFECTED, EXPOSED, WEATHERED, OXIDIZED;
		OxidationLevel() {}
		public static IntFunction<Oxidizable.OxidationLevel> indexMapper;
		public static Codec<Oxidizable.OxidationLevel> CODEC;
		public static PacketCodec<ByteBuf, Oxidizable.OxidationLevel> PACKET_CODEC;
		private String id;
		OxidationLevel(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public Oxidizable.OxidationLevel getIncreased() { throw new UnsupportedOperationException(); }
		public Oxidizable.OxidationLevel getDecreased() { throw new UnsupportedOperationException(); }
	}
}
