package net.minecraft.network.message;

import com.mojang.logging.LogUtils;
import net.minecraft.network.encryption.SignatureVerifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.function.BooleanSupplier;

public interface MessageVerifier {
	public static final Logger LOGGER = null;
	public static final MessageVerifier NO_SIGNATURE = null;
	public static final MessageVerifier UNVERIFIED = null;
	SignedMessage ensureVerified(SignedMessage message);
	class Impl implements MessageVerifier {
		private SignatureVerifier signatureVerifier;
		private BooleanSupplier expirationChecker;
		private SignedMessage lastVerifiedMessage;
		private boolean lastMessageVerified;
		public Impl(SignatureVerifier signatureVerifier, BooleanSupplier expirationChecker) { throw new UnsupportedOperationException(); }
		private boolean verifyPrecedingSignature(SignedMessage message) { throw new UnsupportedOperationException(); }
		private boolean verify(SignedMessage message) { throw new UnsupportedOperationException(); }
		public SignedMessage ensureVerified(SignedMessage message) { throw new UnsupportedOperationException(); }
		public Impl() {}
	}
}
