package net.minecraft.network.encryption;

import net.minecraft.network.message.MessageChain;
import java.util.UUID;

public record ClientPlayerSession(UUID sessionId, PlayerKeyPair keyPair) {
	public static ClientPlayerSession create(PlayerKeyPair keyPair) { throw new UnsupportedOperationException(); }
	public MessageChain.Packer createPacker(UUID sender) { throw new UnsupportedOperationException(); }
	public PublicPlayerSession toPublicSession() { throw new UnsupportedOperationException(); }
}
