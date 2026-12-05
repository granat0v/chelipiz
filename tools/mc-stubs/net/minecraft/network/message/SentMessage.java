package net.minecraft.network.message;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public interface SentMessage {
	Text content();
	void send(ServerPlayerEntity sender, boolean filterMaskEnabled, MessageType.Parameters params);
	static SentMessage of(SignedMessage message) { throw new UnsupportedOperationException(); }
	record Chat(SignedMessage message) implements SentMessage {
		public Text content() { throw new UnsupportedOperationException(); }
		public void send(ServerPlayerEntity sender, boolean filterMaskEnabled, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	}
	record Profileless(Text content) implements SentMessage {
		public void send(ServerPlayerEntity sender, boolean filterMaskEnabled, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	}
}
