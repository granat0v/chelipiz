package net.minecraft.network.encryption;

import com.mojang.authlib.yggdrasil.ServicesKeyInfo;
import com.mojang.authlib.yggdrasil.ServicesKeySet;
import com.mojang.authlib.yggdrasil.ServicesKeyType;
import com.mojang.logging.LogUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.util.Collection;

public interface SignatureVerifier {
	public static final SignatureVerifier NOOP = null;
	public static final Logger LOGGER = null;
	boolean validate(SignatureUpdatable updatable, byte[] signatureData);
	default boolean validate(byte[] signedData, byte[] signatureData) { throw new UnsupportedOperationException(); }
	private static boolean verify(SignatureUpdatable updatable, byte[] signatureData, Signature signature) throws SignatureException { throw new UnsupportedOperationException(); }
	static SignatureVerifier create(PublicKey publicKey, String algorithm) { throw new UnsupportedOperationException(); }
	static SignatureVerifier create(ServicesKeySet servicesKeySet, ServicesKeyType servicesKeyType) { throw new UnsupportedOperationException(); }
}
