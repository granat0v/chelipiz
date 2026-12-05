package net.minecraft.network.encryption;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import java.security.PrivateKey;
import java.security.Signature;

public interface Signer {
	public static final Logger LOGGER = null;
	byte[] sign(SignatureUpdatable updatable);
	default byte[] sign(byte[] data) { throw new UnsupportedOperationException(); }
	static Signer create(PrivateKey privateKey, String algorithm) { throw new UnsupportedOperationException(); }
}
