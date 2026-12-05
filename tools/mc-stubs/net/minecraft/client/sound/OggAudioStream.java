package net.minecraft.client.sound;

import com.jcraft.jogg.Packet;
import com.jcraft.jogg.Page;
import com.jcraft.jogg.StreamState;
import com.jcraft.jogg.SyncState;
import com.jcraft.jorbis.Block;
import com.jcraft.jorbis.Comment;
import com.jcraft.jorbis.DspState;
import com.jcraft.jorbis.Info;
import it.unimi.dsi.fastutil.floats.FloatConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import javax.sound.sampled.AudioFormat;
import java.io.IOException;
import java.io.InputStream;

public class OggAudioStream implements BufferedAudioStream {
	private static int OGG_BUFFER_SIZE;
	private static int PAGE_RESULT_ERROR;
	private static int PAGE_RESULT_NEED_MORE;
	private static int PAGE_RESULT_SUCCESS;
	private static int PACKET_RESULT_ERROR;
	private static int PACKET_RESULT_NEED_MORE;
	private static int PACKET_RESULT_SUCCESS;
	private SyncState syncState;
	private Page page;
	private StreamState streamState;
	private Packet packet;
	private Info info;
	private DspState dspState;
	private Block block;
	private AudioFormat format;
	private InputStream inputStream;
	private long samplesRead;
	private long totalSamples;
	public OggAudioStream(InputStream inputStream) throws IOException { throw new UnsupportedOperationException(); }
	private static boolean isError(int code) { throw new UnsupportedOperationException(); }
	public AudioFormat getFormat() { throw new UnsupportedOperationException(); }
	private boolean read() throws IOException { throw new UnsupportedOperationException(); }
	private Page readPage() throws IOException { throw new UnsupportedOperationException(); }
	private Packet readIdentificationPacket(Page page) throws IOException { throw new UnsupportedOperationException(); }
	private Packet readPacket() throws IOException { throw new UnsupportedOperationException(); }
	private long clampSampleCount(int i) { throw new UnsupportedOperationException(); }
	public boolean read(FloatConsumer consumer) throws IOException { throw new UnsupportedOperationException(); }
	private static void consumeMultiChannelSamples(float[][] fs, int i, int[] is, long l, FloatConsumer floatConsumer) { throw new UnsupportedOperationException(); }
	private static void consumeMonoSamples(float[] fs, int i, long l, FloatConsumer floatConsumer) { throw new UnsupportedOperationException(); }
	private static void consumeStereoSamples(float[] fs, int i, float[] gs, int j, long l, FloatConsumer floatConsumer) { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public OggAudioStream() {}
}
