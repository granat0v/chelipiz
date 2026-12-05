package net.minecraft.client.network.message;

import com.google.common.collect.Queues;
import com.mojang.authlib.GameProfile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.session.report.log.ChatLog;
import net.minecraft.client.session.report.log.ReceivedMessage;
import net.minecraft.network.message.FilterMask;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.Text;
import net.minecraft.text.TextVisitFactory;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.Deque;
import java.util.UUID;
import java.util.function.BooleanSupplier;

public class MessageHandler {
	private static Text VALIDATION_ERROR_TEXT;
	private MinecraftClient client;
	private Deque<MessageHandler.ProcessableMessage> delayedMessages;
	private long chatDelay;
	private long lastProcessTime;
	public MessageHandler(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void processDelayedMessages() { throw new UnsupportedOperationException(); }
	public void setChatDelay(double chatDelay) { throw new UnsupportedOperationException(); }
	public void process() { throw new UnsupportedOperationException(); }
	public long getUnprocessedMessageCount() { throw new UnsupportedOperationException(); }
	public void processAll() { throw new UnsupportedOperationException(); }
	public boolean removeDelayedMessage(MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	public void onChatMessage(SignedMessage message, GameProfile sender, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	public void onUnverifiedMessage(UUID sender, MessageSignatureData signature, MessageType.Parameters parameters) { throw new UnsupportedOperationException(); }
	public void onProfilelessMessage(Text content, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	public void onGameMessage(Text message, boolean overlay) { throw new UnsupportedOperationException(); }
	private boolean shouldDelay() { throw new UnsupportedOperationException(); }
	private void process(MessageSignatureData signature, BooleanSupplier processor) { throw new UnsupportedOperationException(); }
	private boolean processChatMessageInternal(MessageType.Parameters params, SignedMessage message, Text decorated, GameProfile sender, boolean onlyShowSecureChat, Instant receptionTimestamp) { throw new UnsupportedOperationException(); }
	private void narrate(MessageType.Parameters params, Text message) { throw new UnsupportedOperationException(); }
	private MessageTrustStatus getStatus(SignedMessage message, Text decorated, Instant receptionTimestamp) { throw new UnsupportedOperationException(); }
	private void addToChatLog(SignedMessage message, GameProfile gameProfile, MessageTrustStatus trustStatus) { throw new UnsupportedOperationException(); }
	private void addToChatLog(Text message, Instant timestamp) { throw new UnsupportedOperationException(); }
	private UUID extractSender(Text text) { throw new UnsupportedOperationException(); }
	private boolean isAlwaysTrusted(UUID sender) { throw new UnsupportedOperationException(); }
	record ProcessableMessage(MessageSignatureData signature, BooleanSupplier handler) {
		public boolean accept() { throw new UnsupportedOperationException(); }
	}
	public MessageHandler() {}
}
