package net.minecraft.entity.ai.brain;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.annotation.Debug;
import java.util.Optional;

public class Memory<T> {
	private T value;
	private long expiry;
	public Memory(T value, long expiry) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static <T>Memory<T> permanent(T value) { throw new UnsupportedOperationException(); }
	public static <T>Memory<T> timed(T value, long expiry) { throw new UnsupportedOperationException(); }
	public long getExpiry() { throw new UnsupportedOperationException(); }
	public T getValue() { throw new UnsupportedOperationException(); }
	public boolean isExpired() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean isTimed() { throw new UnsupportedOperationException(); }
	public static <T>Codec<Memory<T>> createCodec(Codec<T> codec) { throw new UnsupportedOperationException(); }
	public Memory() {}
}
