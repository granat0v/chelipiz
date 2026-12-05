package net.minecraft.client.texture;

import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.jtracy.MemoryPool;
import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.FreeTypeUtil;
import net.minecraft.client.util.Untracker;
import net.minecraft.util.PngMetadata;
import net.minecraft.util.math.ColorHelper;
import org.apache.commons.io.IOUtils;
import org.jspecify.annotations.Nullable;
import org.lwjgl.stb.STBIWriteCallback;
import org.lwjgl.stb.STBImage;
import org.lwjgl.stb.STBImageResize;
import org.lwjgl.stb.STBImageWrite;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Bitmap;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FT_GlyphSlot;
import org.lwjgl.util.freetype.FreeType;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.IntUnaryOperator;

public final class NativeImage implements AutoCloseable {
	private static Logger LOGGER;
	private static MemoryPool MEMORY_POOL;
	private static Set<StandardOpenOption> WRITE_TO_FILE_OPEN_OPTIONS;
	private NativeImage.Format format;
	private int width;
	private int height;
	private boolean isStbImage;
	private long pointer;
	private long sizeBytes;
	public NativeImage(int width, int height, boolean useStb) { throw new UnsupportedOperationException(); }
	public NativeImage(NativeImage.Format format, int width, int height, boolean useStb) { throw new UnsupportedOperationException(); }
	public NativeImage(NativeImage.Format format, int width, int height, boolean useStb, long pointer) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	private boolean isOutOfBounds(int x, int y) { throw new UnsupportedOperationException(); }
	public static NativeImage read(InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	public static NativeImage read(NativeImage.Format format, InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	public static NativeImage read(ByteBuffer buffer) throws IOException { throw new UnsupportedOperationException(); }
	public static NativeImage read(byte[] bytes) throws IOException { throw new UnsupportedOperationException(); }
	private static NativeImage putAndRead(ByteBuffer buffer, byte[] bytes) throws IOException { throw new UnsupportedOperationException(); }
	public static NativeImage read(NativeImage.Format format, ByteBuffer buffer) throws IOException { throw new UnsupportedOperationException(); }
	private void checkAllocated() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public NativeImage.Format getFormat() { throw new UnsupportedOperationException(); }
	private int getColor(int x, int y) { throw new UnsupportedOperationException(); }
	public int getColorArgb(int x, int y) { throw new UnsupportedOperationException(); }
	public void setColor(int x, int y, int color) { throw new UnsupportedOperationException(); }
	public void setColorArgb(int x, int y, int color) { throw new UnsupportedOperationException(); }
	public NativeImage applyToCopy(IntUnaryOperator operator) { throw new UnsupportedOperationException(); }
	public int[] copyPixelsAbgr() { throw new UnsupportedOperationException(); }
	public int[] copyPixelsArgb() { throw new UnsupportedOperationException(); }
	public byte getOpacity(int x, int y) { throw new UnsupportedOperationException(); }
	public int[] makePixelArray() { throw new UnsupportedOperationException(); }
	public void writeTo(File path) throws IOException { throw new UnsupportedOperationException(); }
	public boolean makeGlyphBitmapSubpixel(FT_Face face, int glyphIndex) { throw new UnsupportedOperationException(); }
	public void writeTo(Path path) throws IOException { throw new UnsupportedOperationException(); }
	private boolean write(WritableByteChannel channel) throws IOException { throw new UnsupportedOperationException(); }
	public void copyFrom(NativeImage image) { throw new UnsupportedOperationException(); }
	public void fillRect(int x, int y, int width, int height, int color) { throw new UnsupportedOperationException(); }
	public void copyRect(int x, int y, int translateX, int translateY, int width, int height, boolean flipX, boolean flipY) { throw new UnsupportedOperationException(); }
	public void copyRect(NativeImage image, int x, int y, int destX, int destY, int width, int height, boolean flipX, boolean flipY) { throw new UnsupportedOperationException(); }
	public void resizeSubRectTo(int x, int y, int width, int height, NativeImage targetImage) { throw new UnsupportedOperationException(); }
	public void untrack() { throw new UnsupportedOperationException(); }
	public long imageId() { throw new UnsupportedOperationException(); }
	public enum Format {
		RGBA, RGB, LUMINANCE_ALPHA, LUMINANCE;
		Format() {}
		public int channelCount;
		private boolean hasRed;
		private boolean hasGreen;
		private boolean hasBlue;
		private boolean hasLuminance;
		private boolean hasAlpha;
		private int redOffset;
		private int greenOffset;
		private int blueOffset;
		private int luminanceOffset;
		private int alphaOffset;
		private boolean writeable;
		Format(int channelCount, boolean hasRed, boolean hasGreen, boolean hasBlue, boolean hasLuminance, boolean hasAlpha, int redOffset, int greenOffset, int blueOffset, int luminanceOffset, int alphaOffset, boolean writeable) { throw new UnsupportedOperationException(); }
		public int getChannelCount() { throw new UnsupportedOperationException(); }
		public boolean hasRed() { throw new UnsupportedOperationException(); }
		public boolean hasGreen() { throw new UnsupportedOperationException(); }
		public boolean hasBlue() { throw new UnsupportedOperationException(); }
		public boolean hasLuminance() { throw new UnsupportedOperationException(); }
		public boolean hasAlpha() { throw new UnsupportedOperationException(); }
		public int getRedOffset() { throw new UnsupportedOperationException(); }
		public int getGreenOffset() { throw new UnsupportedOperationException(); }
		public int getBlueOffset() { throw new UnsupportedOperationException(); }
		public int getLuminanceOffset() { throw new UnsupportedOperationException(); }
		public int getAlphaOffset() { throw new UnsupportedOperationException(); }
		public boolean hasRedChannel() { throw new UnsupportedOperationException(); }
		public boolean hasGreenChannel() { throw new UnsupportedOperationException(); }
		public boolean hasBlueChannel() { throw new UnsupportedOperationException(); }
		public boolean hasOpacityChannel() { throw new UnsupportedOperationException(); }
		public int getRedChannelOffset() { throw new UnsupportedOperationException(); }
		public int getGreenChannelOffset() { throw new UnsupportedOperationException(); }
		public int getBlueChannelOffset() { throw new UnsupportedOperationException(); }
		public int getOpacityChannelOffset() { throw new UnsupportedOperationException(); }
		public boolean isWriteable() { throw new UnsupportedOperationException(); }
		static NativeImage.Format fromChannelCount(int channelCount) { throw new UnsupportedOperationException(); }
	}
	static class WriteCallback extends STBIWriteCallback {
		private WritableByteChannel channel;
		private IOException exception;
		public WriteCallback(WritableByteChannel channel) { throw new UnsupportedOperationException(); }
		public void invoke(long context, long data, int size) { throw new UnsupportedOperationException(); }
		public void throwStoredException() throws IOException { throw new UnsupportedOperationException(); }
		public WriteCallback() {}
	}
	public NativeImage() {}
}
