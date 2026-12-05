package net.minecraft.server;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.response.NameAndId;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Uuids;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public record PlayerConfigEntry(UUID id, String name) {
	public static Codec<PlayerConfigEntry> CODEC;
	public static PlayerConfigEntry read(JsonObject object) { throw new UnsupportedOperationException(); }
	public void write(JsonObject object) { throw new UnsupportedOperationException(); }
	public static PlayerConfigEntry fromNickname(String nickname) { throw new UnsupportedOperationException(); }
}
