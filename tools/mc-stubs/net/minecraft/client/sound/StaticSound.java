package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.openal.AL10;
import javax.sound.sampled.AudioFormat;
import java.nio.ByteBuffer;
import java.util.OptionalInt;

public class StaticSound {
	private ByteBuffer sample;
	private AudioFormat format;
	private boolean hasBuffer;
	private int streamBufferPointer;
	public StaticSound(ByteBuffer sample, AudioFormat format) { throw new UnsupportedOperationException(); }
	OptionalInt getStreamBufferPointer() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public OptionalInt takeStreamBufferPointer() { throw new UnsupportedOperationException(); }
	public StaticSound() {}
}
