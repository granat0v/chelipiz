package net.minecraft.client.session.report;

import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.session.report.log.ChatLog;
import net.minecraft.client.session.report.log.ReceivedMessage;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.message.SignedMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class ContextMessageCollector {
	public int leadingContextMessageCount;
	private List<ContextMessageCollector.ContextMessage> contextMessages;
	public ContextMessageCollector(int leadingContextMessageCount) { throw new UnsupportedOperationException(); }
	public void add(ChatLog log, IntCollection selections, ContextMessageCollector.IndexedMessageConsumer consumer) { throw new UnsupportedOperationException(); }
	public void add(SignedMessage message) { throw new UnsupportedOperationException(); }
	public boolean tryLink(SignedMessage message) { throw new UnsupportedOperationException(); }
	public boolean hasContextMessage() { throw new UnsupportedOperationException(); }
	class ContextMessage {
		private Set<MessageSignatureData> lastSeenEntries;
		private SignedMessage message;
		private boolean linkSuccessful;
		private int count;
		public ContextMessage(SignedMessage message) { throw new UnsupportedOperationException(); }
		boolean linkTo(SignedMessage message) { throw new UnsupportedOperationException(); }
		boolean isInvalid() { throw new UnsupportedOperationException(); }
		public ContextMessage() {}
	}
	public interface IndexedMessageConsumer {
		void accept(int index, ReceivedMessage.ChatMessage message);
	}
	public ContextMessageCollector() {}
}
