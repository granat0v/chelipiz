package net.minecraft.client.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.util.function.Consumer;

public class ScreenshotRecorder {
	private static Logger LOGGER;
	public static String SCREENSHOTS_DIRECTORY;
	public static void saveScreenshot(File gameDirectory, Framebuffer framebuffer, Consumer<Text> messageReceiver) { throw new UnsupportedOperationException(); }
	public static void saveScreenshot(File gameDirectory, String fileName, Framebuffer framebuffer, int downscaleFactor, Consumer<Text> messageReceiver) { throw new UnsupportedOperationException(); }
	public static void takeScreenshot(Framebuffer framebuffer, Consumer<NativeImage> callback) { throw new UnsupportedOperationException(); }
	public static void takeScreenshot(Framebuffer framebuffer, int downscaleFactor, Consumer<NativeImage> callback) { throw new UnsupportedOperationException(); }
	private static File getScreenshotFilename(File directory) { throw new UnsupportedOperationException(); }
}
