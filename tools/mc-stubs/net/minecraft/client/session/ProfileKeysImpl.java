package net.minecraft.client.session;

import com.google.common.base.Strings;
import com.mojang.authlib.minecraft.InsecurePublicKeyException.MissingException;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.response.KeyPairResponse;
import com.mojang.authlib.yggdrasil.response.KeyPairResponse.KeyPair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.network.encryption.NetworkEncryptionException;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.network.encryption.PlayerKeyPair;
import net.minecraft.network.encryption.PlayerPublicKey;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.PublicKey;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class ProfileKeysImpl implements ProfileKeys {
	private static Logger LOGGER;
	private static Duration TIME_UNTIL_FIRST_EXPIRY_CHECK;
	private static Path PROFILE_KEYS_PATH;
	private UserApiService userApiService;
	private Path jsonPath;
	private CompletableFuture<Optional<PlayerKeyPair>> keyFuture;
	private Instant expiryCheckTime;
	public ProfileKeysImpl(UserApiService userApiService, UUID uuid, Path root) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Optional<PlayerKeyPair>> fetchKeyPair() { throw new UnsupportedOperationException(); }
	public boolean isExpired() { throw new UnsupportedOperationException(); }
	private CompletableFuture<Optional<PlayerKeyPair>> getKeyPair(Optional<PlayerKeyPair> currentKey) { throw new UnsupportedOperationException(); }
	private Optional<PlayerKeyPair> loadKeyPairFromFile() { throw new UnsupportedOperationException(); }
	private void saveKeyPairToFile(PlayerKeyPair keyPair) { throw new UnsupportedOperationException(); }
	private PlayerKeyPair fetchKeyPair(UserApiService userApiService) throws NetworkEncryptionException, IOException { throw new UnsupportedOperationException(); }
	private static PlayerPublicKey.PublicKeyData decodeKeyPairResponse(KeyPairResponse keyPairResponse) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public ProfileKeysImpl() {}
}
