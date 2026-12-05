package net.minecraft.predicate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;

public record BlockPredicate(Optional<RegistryEntryList<Block>> blocks, Optional<StatePredicate> state, Optional<NbtPredicate> nbt, ComponentsPredicate components) {
	public static Codec<BlockPredicate> CODEC;
	public static PacketCodec<RegistryByteBuf, BlockPredicate> PACKET_CODEC;
	public boolean test(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean test(CachedBlockPosition pos) { throw new UnsupportedOperationException(); }
	private boolean testState(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean testNbt(WorldView world, BlockEntity blockEntity, NbtPredicate nbtPredicate) { throw new UnsupportedOperationException(); }
	private static boolean testComponents(BlockEntity blockEntity, ComponentsPredicate components) { throw new UnsupportedOperationException(); }
	public boolean hasNbt() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<RegistryEntryList<Block>> blocks;
		private Optional<StatePredicate> state;
		private Optional<NbtPredicate> nbt;
		private ComponentsPredicate components;
		public Builder() { throw new UnsupportedOperationException(); }
		public static BlockPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public BlockPredicate.Builder blocks(RegistryEntryLookup<Block> blockRegistry, Block... blocks) { throw new UnsupportedOperationException(); }
		public BlockPredicate.Builder blocks(RegistryEntryLookup<Block> blockRegistry, Collection<Block> blocks) { throw new UnsupportedOperationException(); }
		public BlockPredicate.Builder tag(RegistryEntryLookup<Block> blockRegistry, TagKey<Block> tag) { throw new UnsupportedOperationException(); }
		public BlockPredicate.Builder nbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public BlockPredicate.Builder state(StatePredicate.Builder state) { throw new UnsupportedOperationException(); }
		public BlockPredicate.Builder components(ComponentsPredicate components) { throw new UnsupportedOperationException(); }
		public BlockPredicate build() { throw new UnsupportedOperationException(); }
	}
}
