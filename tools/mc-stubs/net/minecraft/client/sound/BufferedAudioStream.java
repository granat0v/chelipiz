package net.minecraft.client.sound;

import it.unimi.dsi.fastutil.floats.FloatConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.io.IOException;
import java.nio.ByteBuffer;

public interface BufferedAudioStream extends NonRepeatingAudioStream {
	public static final int CHUNK_SIZE = 0;
	boolean read(FloatConsumer consumer) throws IOException;
	default ByteBuffer read(int size) throws IOException { throw new UnsupportedOperationException(); }
	default ByteBuffer readAll() throws IOException { throw new UnsupportedOperationException(); }
}
