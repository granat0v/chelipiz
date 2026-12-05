package net.minecraft.server.dedicated.management;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Uuids;
import java.util.Optional;
import java.util.UUID;

public record RpcPlayer(Optional<UUID> id, Optional<String> name) {
	public static MapCodec<RpcPlayer> CODEC;
	public static RpcPlayer of(GameProfile profile) { throw new UnsupportedOperationException(); }
	public static RpcPlayer of(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public static RpcPlayer of(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
}
