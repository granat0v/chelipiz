package com.mojang.blaze3d.platform;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntArrayFIFOQueue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.annotation.DeobfuscateClass;
import net.minecraft.util.math.ColorHelper;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntUnaryOperator;

public class TextureUtil {
	private static Logger LOGGER;
	public static int MIN_MIPMAP_LEVEL;
	private static int DEFAULT_IMAGE_BUFFER_SIZE;
	private static int[][] DIRECTIONS;
	public static ByteBuffer readResource(InputStream inputStream) throws IOException { throw new UnsupportedOperationException(); }
	private static ByteBuffer readResource(ReadableByteChannel channel, int bufSize) throws IOException { throw new UnsupportedOperationException(); }
	public static void writeAsPNG(Path directory, String prefix, GpuTexture texture, int scales, IntUnaryOperator colorFunction) { throw new UnsupportedOperationException(); }
	public static Path getDebugTexturePath(Path path) { throw new UnsupportedOperationException(); }
	public static Path getDebugTexturePath() { throw new UnsupportedOperationException(); }
	public static void solidify(NativeImage image) { throw new UnsupportedOperationException(); }
	public static void fillEmptyAreasWithDarkColor(NativeImage image) { throw new UnsupportedOperationException(); }
	private static int pack(int x, int y, int width) { throw new UnsupportedOperationException(); }
	private static int x(int packed, int width) { throw new UnsupportedOperationException(); }
	private static int y(int packed, int width) { throw new UnsupportedOperationException(); }
}
