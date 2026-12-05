package net.minecraft.client.session.report;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.session.report.log.ChatLog;
import net.minecraft.client.session.report.log.ChatLogEntry;
import net.minecraft.client.session.report.log.ReceivedMessage;
import net.minecraft.network.message.MessageLink;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class MessagesListAdder {
	private ChatLog log;
	private ContextMessageCollector contextMessageCollector;
	private Predicate<ReceivedMessage.ChatMessage> reportablePredicate;
	private MessageLink link;
	private int maxLogIndex;
	private int foldedMessageCount;
	private SignedMessage lastMessage;
	public MessagesListAdder(AbuseReportContext context, Predicate<ReceivedMessage.ChatMessage> reportablePredicate) { throw new UnsupportedOperationException(); }
	public void add(int minAmount, MessagesListAdder.MessagesList messages) { throw new UnsupportedOperationException(); }
	private boolean tryAdd(MessagesListAdder.MessagesList messages, ReceivedMessage.ChatMessage message) { throw new UnsupportedOperationException(); }
	public interface MessagesList {
		void addMessage(int index, ReceivedMessage.ChatMessage message);
		void addText(Text text);
	}
	public MessagesListAdder() {}
}
