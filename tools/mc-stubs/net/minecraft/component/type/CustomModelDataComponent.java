package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.List;

public record CustomModelDataComponent(List<Float> floats, List<Boolean> flags, List<String> strings, List<Integer> colors) {
	public static CustomModelDataComponent DEFAULT;
	public static Codec<CustomModelDataComponent> CODEC;
	public static PacketCodec<ByteBuf, CustomModelDataComponent> PACKET_CODEC;
	private static <T>T getValue(List<T> values, int index) { throw new UnsupportedOperationException(); }
	public Float getFloat(int index) { throw new UnsupportedOperationException(); }
	public Boolean getFlag(int index) { throw new UnsupportedOperationException(); }
	public String getString(int index) { throw new UnsupportedOperationException(); }
	public Integer getColor(int index) { throw new UnsupportedOperationException(); }
}
