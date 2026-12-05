package net.minecraft.client.sound;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.floats.FloatConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.BufferUtils;
import java.nio.ByteBuffer;
import java.util.List;

public class ChannelList implements FloatConsumer {
	private List<ByteBuffer> buffers;
	private int size;
	private int currentBufferSize;
	private ByteBuffer buffer;
	public ChannelList(int size) { throw new UnsupportedOperationException(); }
	public void accept(float value) { throw new UnsupportedOperationException(); }
	public ByteBuffer getBuffer() { throw new UnsupportedOperationException(); }
	public int getCurrentBufferSize() { throw new UnsupportedOperationException(); }
	public ChannelList() {}
}
