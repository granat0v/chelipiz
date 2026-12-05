package net.minecraft.network.message;

import com.mojang.logging.LogUtils;
import net.minecraft.network.encryption.PlayerPublicKey;
import net.minecraft.network.encryption.SignatureVerifier;
import net.minecraft.network.encryption.Signer;
import net.minecraft.text.Text;
import net.minecraft.util.TextifiedException;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Instant;
import java.util.UUID;
import java.util.function.BooleanSupplier;

public class MessageChain {
	static Logger LOGGER;
	public MessageLink link;
	public Instant lastTimestamp;
	public MessageChain(UUID sender, UUID sessionId) { throw new UnsupportedOperationException(); }
	public MessageChain.Packer getPacker(Signer signer) { throw new UnsupportedOperationException(); }
	public MessageChain.Unpacker getUnpacker(PlayerPublicKey playerPublicKey) { throw new UnsupportedOperationException(); }
	public static class MessageChainException extends TextifiedException {
		static Text MISSING_PROFILE_KEY_EXCEPTION;
		static Text CHAIN_BROKEN_EXCEPTION;
		static Text EXPIRED_PROFILE_KEY_EXCEPTION;
		static Text INVALID_SIGNATURE_EXCEPTION;
		static Text OUT_OF_ORDER_CHAT_EXCEPTION;
		public MessageChainException(Text message) { throw new UnsupportedOperationException(); }
		public MessageChainException() {}
	}
	public interface Packer {
		public static final Packer NONE = null;
		MessageSignatureData pack(MessageBody body);
	}
	public interface Unpacker {
		static MessageChain.Unpacker unsigned(UUID sender, BooleanSupplier secureProfileEnforced) { throw new UnsupportedOperationException(); }
		SignedMessage unpack(MessageSignatureData signature, MessageBody body) throws MessageChain.MessageChainException;
		default void setChainBroken() { throw new UnsupportedOperationException(); }
	}
	public MessageChain() {}
}
