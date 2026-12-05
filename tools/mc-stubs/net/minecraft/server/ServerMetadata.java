package net.minecraft.server;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.GameVersion;
import net.minecraft.SharedConstants;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

public record ServerMetadata(Text description, Optional<ServerMetadata.Players> players, Optional<ServerMetadata.Version> version, Optional<ServerMetadata.Favicon> favicon, boolean secureChatEnforced) {
	public static Codec<ServerMetadata> CODEC;
	public record Favicon(byte iconBytes) {
		private static String DATA_URI_PREFIX;
		public static Codec<ServerMetadata.Favicon> CODEC;
	}
	public record Players(int max, int online, List<PlayerConfigEntry> sample) {
		public static Codec<ServerMetadata.Players> CODEC;
	}
	public record Version(String gameVersion, int protocolVersion) {
		public static Codec<ServerMetadata.Version> CODEC;
		public static ServerMetadata.Version create() { throw new UnsupportedOperationException(); }
	}
}
