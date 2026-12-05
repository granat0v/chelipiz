package net.minecraft.util;

import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.ServicesKeySet;
import com.mojang.authlib.yggdrasil.ServicesKeyType;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import net.minecraft.network.encryption.SignatureVerifier;
import net.minecraft.server.GameProfileResolver;
import org.jspecify.annotations.Nullable;
import java.io.File;

public record ApiServices(MinecraftSessionService sessionService, ServicesKeySet servicesKeySet, GameProfileRepository profileRepository, NameToIdCache nameToIdCache, GameProfileResolver profileResolver) {
	private static String USER_CACHE_FILE_NAME;
	public static ApiServices create(YggdrasilAuthenticationService authenticationService, File rootDirectory) { throw new UnsupportedOperationException(); }
	public SignatureVerifier serviceSignatureVerifier() { throw new UnsupportedOperationException(); }
	public boolean providesProfileKeys() { throw new UnsupportedOperationException(); }
}
