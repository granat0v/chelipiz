package net.minecraft.server.filter;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface TextStream {
	public static final TextStream UNFILTERED = null;
	default void onConnect() { throw new UnsupportedOperationException(); }
	default void onDisconnect() { throw new UnsupportedOperationException(); }
	CompletableFuture<FilteredMessage> filterText(String text);
	CompletableFuture<List<FilteredMessage>> filterTexts(List<String> texts);
}
