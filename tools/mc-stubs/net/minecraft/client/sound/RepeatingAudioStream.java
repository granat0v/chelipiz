package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import javax.sound.sampled.AudioFormat;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class RepeatingAudioStream implements AudioStream {
	private RepeatingAudioStream.DelegateFactory delegateFactory;
	private AudioStream delegate;
	private BufferedInputStream inputStream;
	public RepeatingAudioStream(RepeatingAudioStream.DelegateFactory delegateFactory, InputStream inputStream) throws IOException { throw new UnsupportedOperationException(); }
	public AudioFormat getFormat() { throw new UnsupportedOperationException(); }
	public ByteBuffer read(int size) throws IOException { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public interface DelegateFactory {
		AudioStream create(InputStream stream) throws IOException;
	}
	static class ReusableInputStream extends FilterInputStream {
		public ReusableInputStream(InputStream stream) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public ReusableInputStream() {}
	}
	public RepeatingAudioStream() {}
}
