package net.minecraft.network.message;

import com.google.common.primitives.Ints;
import com.mojang.serialization.Codec;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.encryption.SignatureUpdatable;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Optional;

public record LastSeenMessageList(List<MessageSignatureData> entries) {
	public static Codec<LastSeenMessageList> CODEC;
	public static LastSeenMessageList EMPTY;
	public static int MAX_ENTRIES;
	public void updateSignatures(SignatureUpdatable.SignatureUpdater updater) throws SignatureException { throw new UnsupportedOperationException(); }
	public LastSeenMessageList.Indexed pack(MessageSignatureStorage storage) { throw new UnsupportedOperationException(); }
	public byte calculateChecksum() { throw new UnsupportedOperationException(); }
	public record Acknowledgment(int offset, BitSet acknowledged, byte checksum) {
		public static byte NO_CHECKSUM;
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public boolean checksumEquals(LastSeenMessageList lastSeenMessages) { throw new UnsupportedOperationException(); }
	}
	public record Indexed(List<MessageSignatureData.Indexed> buf) {
		public static LastSeenMessageList.Indexed EMPTY;
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public Optional<LastSeenMessageList> unpack(MessageSignatureStorage storage) { throw new UnsupportedOperationException(); }
	}
}
