package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.RawFilteredPair;
import java.util.List;
import java.util.stream.Stream;

public record WritableBookContentComponent(List<RawFilteredPair<String>> pages) implements BookContent<String, WritableBookContentComponent> {
	public static WritableBookContentComponent DEFAULT;
	public static int MAX_PAGE_LENGTH;
	public static int MAX_PAGE_COUNT;
	private static Codec<RawFilteredPair<String>> PAGE_CODEC;
	public static Codec<List<RawFilteredPair<String>>> PAGES_CODEC;
	public static Codec<WritableBookContentComponent> CODEC;
	public static PacketCodec<ByteBuf, WritableBookContentComponent> PACKET_CODEC;
	public Stream<String> stream(boolean shouldFilter) { throw new UnsupportedOperationException(); }
	public WritableBookContentComponent withPages(List<RawFilteredPair<String>> newPages) { throw new UnsupportedOperationException(); }
}
