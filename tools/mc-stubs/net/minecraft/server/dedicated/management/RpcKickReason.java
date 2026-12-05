package net.minecraft.server.dedicated.management;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.text.Text;
import java.util.List;
import java.util.Optional;

public record RpcKickReason(Optional<String> literal, Optional<String> translatable, Optional<List<String>> translatableParams) {
	public static Codec<RpcKickReason> CODEC;
	public Optional<Text> toText() { throw new UnsupportedOperationException(); }
}
