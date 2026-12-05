package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.server.GameProfileResolver;
import java.util.Optional;
import java.util.UUID;

public class ClientPlayerProfileResolver implements GameProfileResolver {
	private MinecraftClient client;
	private GameProfileResolver profileResolver;
	public ClientPlayerProfileResolver(MinecraftClient client, GameProfileResolver profileResolver) { throw new UnsupportedOperationException(); }
	public Optional<GameProfile> getProfileByName(String name) { throw new UnsupportedOperationException(); }
	public Optional<GameProfile> getProfileById(UUID id) { throw new UnsupportedOperationException(); }
	public ClientPlayerProfileResolver() {}
}
