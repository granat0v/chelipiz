package net.minecraft.network.message;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import org.jspecify.annotations.Nullable;
import java.util.BitSet;
import java.util.Objects;

public class LastSeenMessagesCollector {
	private AcknowledgedMessage[] acknowledgedMessages;
	private int nextIndex;
	private int messageCount;
	private MessageSignatureData lastAdded;
	public LastSeenMessagesCollector(int size) { throw new UnsupportedOperationException(); }
	public boolean add(MessageSignatureData signature, boolean displayed) { throw new UnsupportedOperationException(); }
	private void addToBuffer(AcknowledgedMessage message) { throw new UnsupportedOperationException(); }
	public void remove(MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	public int resetMessageCount() { throw new UnsupportedOperationException(); }
	public LastSeenMessagesCollector.LastSeenMessages collect() { throw new UnsupportedOperationException(); }
	public int getMessageCount() { throw new UnsupportedOperationException(); }
	public record LastSeenMessages(LastSeenMessageList lastSeen, LastSeenMessageList.Acknowledgment update) {
	}
	public LastSeenMessagesCollector() {}
}
