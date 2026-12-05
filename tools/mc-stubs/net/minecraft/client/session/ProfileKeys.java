package net.minecraft.client.session;

import com.mojang.authlib.minecraft.UserApiService;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.encryption.PlayerKeyPair;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface ProfileKeys {
	public static final ProfileKeys MISSING = null;
	static ProfileKeys create(UserApiService userApiService, Session session, Path root) { throw new UnsupportedOperationException(); }
	CompletableFuture<Optional<PlayerKeyPair>> fetchKeyPair();
	boolean isExpired();
}
