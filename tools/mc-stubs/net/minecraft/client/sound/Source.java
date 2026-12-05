package net.minecraft.client.sound;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import org.lwjgl.openal.AL10;
import org.slf4j.Logger;
import javax.sound.sampled.AudioFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

public class Source {
	private static Logger LOGGER;
	private static int BUFFER_COUNT;
	public static int STREAM_BUFFER_COUNT;
	private static int DEFAULT_BUFFER_SIZE;
	private int pointer;
	private AtomicBoolean playing;
	private int bufferSize;
	private AudioStream stream;
	static Source create() { throw new UnsupportedOperationException(); }
	public Source(int pointer) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void play() { throw new UnsupportedOperationException(); }
	private int getSourceState() { throw new UnsupportedOperationException(); }
	public void pause() { throw new UnsupportedOperationException(); }
	public void resume() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean isPlaying() { throw new UnsupportedOperationException(); }
	public boolean isStopped() { throw new UnsupportedOperationException(); }
	public void setPosition(Vec3d pos) { throw new UnsupportedOperationException(); }
	public void setPitch(float pitch) { throw new UnsupportedOperationException(); }
	public void setLooping(boolean looping) { throw new UnsupportedOperationException(); }
	public void setVolume(float volume) { throw new UnsupportedOperationException(); }
	public void disableAttenuation() { throw new UnsupportedOperationException(); }
	public void setAttenuation(float attenuation) { throw new UnsupportedOperationException(); }
	public void setRelative(boolean relative) { throw new UnsupportedOperationException(); }
	public void setBuffer(StaticSound sound) { throw new UnsupportedOperationException(); }
	public void setStream(AudioStream stream) { throw new UnsupportedOperationException(); }
	private static int getBufferSize(AudioFormat format, int time) { throw new UnsupportedOperationException(); }
	private void read(int count) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private int removeProcessedBuffers() { throw new UnsupportedOperationException(); }
	public Source() {}
}
