package net.minecraft.network.message;

import com.google.common.primitives.Ints;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.encryption.SignatureUpdatable;
import net.minecraft.util.Util;
import net.minecraft.util.Uuids;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.security.SignatureException;
import java.util.UUID;

public record MessageLink(int index, UUID sender, UUID sessionId) {
	public static Codec<MessageLink> CODEC;
	public static MessageLink of(UUID sender) { throw new UnsupportedOperationException(); }
	public static MessageLink of(UUID sender, UUID sessionId) { throw new UnsupportedOperationException(); }
	public void update(SignatureUpdatable.SignatureUpdater updater) throws SignatureException { throw new UnsupportedOperationException(); }
	public boolean linksTo(MessageLink preceding) { throw new UnsupportedOperationException(); }
	public MessageLink next() { throw new UnsupportedOperationException(); }
}
