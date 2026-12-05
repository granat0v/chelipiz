package net.minecraft.client.sound;

import com.google.common.collect.Sets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Channel {
	private Set<Channel.SourceManager> sources;
	public SoundEngine soundEngine;
	public Executor executor;
	public Channel(SoundEngine soundEngine, Executor executor) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Channel.SourceManager> createSource(SoundEngine.RunMode mode) { throw new UnsupportedOperationException(); }
	public void execute(Consumer<Stream<Source>> sourcesConsumer) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public class SourceManager {
		public Source source;
		private boolean stopped;
		public boolean isStopped() { throw new UnsupportedOperationException(); }
		public SourceManager(Source source) { throw new UnsupportedOperationException(); }
		public void run(Consumer<Source> action) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public SourceManager() {}
	}
	public Channel() {}
}
