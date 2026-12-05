package net.minecraft.client.sound;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class SoundLoader {
	private ResourceFactory resourceFactory;
	private Map<Identifier, CompletableFuture<StaticSound>> loadedSounds;
	public SoundLoader(ResourceFactory resourceFactory) { throw new UnsupportedOperationException(); }
	public CompletableFuture<StaticSound> loadStatic(Identifier id) { throw new UnsupportedOperationException(); }
	public CompletableFuture<AudioStream> loadStreamed(Identifier id, boolean repeatInstantly) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> loadStatic(Collection<Sound> sounds) { throw new UnsupportedOperationException(); }
	public SoundLoader() {}
}
