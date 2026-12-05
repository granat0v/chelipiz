package net.minecraft.client.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.resource.metadata.TextureResourceMetadata;
import net.minecraft.client.texture.*;
import net.minecraft.client.util.Window;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReload;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntSupplier;

public class SplashOverlay extends Overlay {
	public static Identifier LOGO;
	private static int MOJANG_RED;
	private static int MONOCHROME_BLACK;
	private static IntSupplier BRAND_ARGB;
	private static int LOGO_ALPHA_MAX;
	private static float LOGO_RIGHT_HALF_V;
	private static int FADE_IN_TICKS;
	private static int FADE_OUT_TICKS;
	private static float LOGO_OVERLAP;
	private static float PROGRESS_LERP_DELTA;
	public static long RELOAD_COMPLETE_FADE_DURATION;
	public static long RELOAD_START_FADE_DURATION;
	private MinecraftClient client;
	private ResourceReload reload;
	private Consumer<Optional<Throwable>> exceptionHandler;
	private boolean reloading;
	private float progress;
	private long reloadCompleteTime;
	private long reloadStartTime;
	public SplashOverlay(MinecraftClient client, ResourceReload monitor, Consumer<Optional<Throwable>> exceptionHandler, boolean reloading) { throw new UnsupportedOperationException(); }
	public static void init(TextureManager textureManager) { throw new UnsupportedOperationException(); }
	private static int withAlpha(int color, int alpha) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean isInGracePeriod() { throw new UnsupportedOperationException(); }
	private void renderProgressBar(DrawContext context, int minX, int minY, int maxX, int maxY, float opacity) { throw new UnsupportedOperationException(); }
	public boolean pausesGame() { throw new UnsupportedOperationException(); }
	static class LogoTexture extends ReloadableTexture {
		public LogoTexture() { throw new UnsupportedOperationException(); }
		public TextureContents loadContents(ResourceManager resourceManager) throws IOException { throw new UnsupportedOperationException(); }
	}
	public SplashOverlay() {}
}
