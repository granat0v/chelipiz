package net.minecraft.world.tick;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.Hash.Strategy;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import org.jspecify.annotations.Nullable;
import java.util.List;

public record Tick<T>(T type, BlockPos pos, int delay, TickPriority priority) {
	public static Strategy<Tick<?>> HASH_STRATEGY;
	public static <T>Codec<Tick<T>> createCodec(Codec<T> typeCodec) { throw new UnsupportedOperationException(); }
	public static <T>List<Tick<T>> filter(List<Tick<T>> ticks, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public OrderedTick<T> createOrderedTick(long currentTime, long subTickOrder) { throw new UnsupportedOperationException(); }
	public static <T>Tick<T> create(T type, BlockPos pos) { throw new UnsupportedOperationException(); }
}
