package net.minecraft.network.message;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import org.jspecify.annotations.Nullable;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Set;

public class MessageSignatureStorage {
	public static int MISSING;
	private static int MAX_ENTRIES;
	private MessageSignatureData[] signatures;
	public MessageSignatureStorage(int maxEntries) { throw new UnsupportedOperationException(); }
	public static MessageSignatureStorage create() { throw new UnsupportedOperationException(); }
	public int indexOf(MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	public MessageSignatureData get(int index) { throw new UnsupportedOperationException(); }
	public void add(MessageBody body, MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	void addFrom(List<MessageSignatureData> newSignatures) { throw new UnsupportedOperationException(); }
	private void addFrom(ArrayDeque<MessageSignatureData> deque) { throw new UnsupportedOperationException(); }
	public MessageSignatureStorage() {}
}
