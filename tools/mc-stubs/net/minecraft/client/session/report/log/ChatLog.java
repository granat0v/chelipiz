package net.minecraft.client.session.report.log;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class ChatLog {
	private ChatLogEntry[] entries;
	private int currentIndex;
	public static Codec<ChatLog> createCodec(int maxSize) { throw new UnsupportedOperationException(); }
	public ChatLog(int maxSize) { throw new UnsupportedOperationException(); }
	public ChatLog(int size, List<ChatLogEntry> entries) { throw new UnsupportedOperationException(); }
	private List<ChatLogEntry> toList() { throw new UnsupportedOperationException(); }
	public void add(ChatLogEntry entry) { throw new UnsupportedOperationException(); }
	public ChatLogEntry get(int index) { throw new UnsupportedOperationException(); }
	private int wrapIndex(int index) { throw new UnsupportedOperationException(); }
	public int getMinIndex() { throw new UnsupportedOperationException(); }
	public int getMaxIndex() { throw new UnsupportedOperationException(); }
	private int size() { throw new UnsupportedOperationException(); }
	public ChatLog() {}
}
