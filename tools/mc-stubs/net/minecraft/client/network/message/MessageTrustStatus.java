package net.minecraft.client.network.message;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.Optional;

public enum MessageTrustStatus implements StringIdentifiable {
	SECURE, MODIFIED, NOT_SECURE;
	MessageTrustStatus() {}
	public static Codec<MessageTrustStatus> CODEC;
	private String id;
	MessageTrustStatus(String id) { throw new UnsupportedOperationException(); }
	public static MessageTrustStatus getStatus(SignedMessage message, Text decorated, Instant receptionTimestamp) { throw new UnsupportedOperationException(); }
	private static boolean isModified(SignedMessage message, Text decorated) { throw new UnsupportedOperationException(); }
	private static boolean isNotInDefaultFont(Text content) { throw new UnsupportedOperationException(); }
	private static boolean isNotInDefaultFont(Style style) { throw new UnsupportedOperationException(); }
	public boolean isInsecure() { throw new UnsupportedOperationException(); }
	public MessageIndicator createIndicator(SignedMessage message) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
