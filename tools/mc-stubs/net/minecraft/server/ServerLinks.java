package net.minecraft.server;

import com.mojang.datafixers.util.Either;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.function.ValueLists;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.function.IntFunction;

public record ServerLinks(List<ServerLinks.Entry> entries) {
	public static ServerLinks EMPTY;
	public static PacketCodec<ByteBuf, Either<ServerLinks.Known, Text>> TYPE_CODEC;
	public static PacketCodec<ByteBuf, List<ServerLinks.StringifiedEntry>> LIST_CODEC;
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public Optional<ServerLinks.Entry> getEntryFor(ServerLinks.Known known) { throw new UnsupportedOperationException(); }
	public List<ServerLinks.StringifiedEntry> getLinks() { throw new UnsupportedOperationException(); }
	public record Entry(Either<ServerLinks.Known, Text> type, URI link) {
		public static ServerLinks.Entry create(ServerLinks.Known known, URI link) { throw new UnsupportedOperationException(); }
		public static ServerLinks.Entry create(Text name, URI link) { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
	}
	public enum Known {
		BUG_REPORT, COMMUNITY_GUIDELINES, SUPPORT, STATUS, FEEDBACK, COMMUNITY, WEBSITE, FORUMS, NEWS, ANNOUNCEMENTS;
		Known() {}
		private static IntFunction<ServerLinks.Known> FROM_ID;
		public static PacketCodec<ByteBuf, ServerLinks.Known> CODEC;
		private int id;
		private String name;
		Known(int id, String name) { throw new UnsupportedOperationException(); }
		private Text getText() { throw new UnsupportedOperationException(); }
		public ServerLinks.Entry createEntry(URI link) { throw new UnsupportedOperationException(); }
	}
	public record StringifiedEntry(Either<ServerLinks.Known, Text> type, String link) {
		public static PacketCodec<ByteBuf, ServerLinks.StringifiedEntry> CODEC;
	}
}
