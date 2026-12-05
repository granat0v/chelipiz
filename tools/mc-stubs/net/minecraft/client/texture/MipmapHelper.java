package net.minecraft.client.texture;

import com.mojang.blaze3d.platform.TextureUtil;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;

public class MipmapHelper {
	private static String ITEM_PREFIX;
	private static float DEFAULT_ALPHA_THRESHOLD;
	private static float STRICT_CUTOUT_ALPHA_THRESHOLD;
	public MipmapHelper() { throw new UnsupportedOperationException(); }
	private static float getOpacityCoverage(NativeImage image, float alphaThreshold, float alphaMulti) { throw new UnsupportedOperationException(); }
	private static void adjustAlphaForTargetCoverage(NativeImage image, float targetCoverage, float alphaThreshold, float cutoffBias) { throw new UnsupportedOperationException(); }
	public static NativeImage[] getMipmapLevelsImages(Identifier id, NativeImage[] mipmapLevelImages, int mipmapLevels, MipmapStrategy strategy, float cutoffBias) { throw new UnsupportedOperationException(); }
	private static boolean hasAlpha(NativeImage image) { throw new UnsupportedOperationException(); }
	private static int blendDarkenedCutout(int nw, int ne, int sw, int se) { throw new UnsupportedOperationException(); }
}
