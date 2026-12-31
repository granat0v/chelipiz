package zombie.client.aqua.render;

import zombie.client.aqua.TopHud;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Loads official Lucide vector icons and the Aquamarine 'A' brand mark baked as Euclidean Signed Distance Fields
 * and renders them via {@link AquaPipelines#SMOOTH_ICON} with zero pixelation at any scale.
 */
public final class IconManager {
    private static final Map<String, NativeImageBackedTexture> CACHE = new HashMap<>();

    private IconManager() {
    }

    private static NativeImageBackedTexture getOrLoad(String iconName) {
        return CACHE.computeIfAbsent(iconName, name -> {
            String relPath = "textures/icons/" + name + ".png";
            try {
                Identifier id = Identifier.of(TopHud.MOD_ID, relPath);
                Optional<Resource> res = MinecraftClient.getInstance().getResourceManager().getResource(id);
                NativeImage img;
                if (res.isPresent()) {
                    try (InputStream in = res.get().getInputStream()) {
                        img = NativeImage.read(in);
                    }
                } else {
                    String cp = "/assets/" + TopHud.MOD_ID + "/" + relPath;
                    try (InputStream in = IconManager.class.getResourceAsStream(cp)) {
                        if (in == null) {
                            TopHud.LOGGER.error("Missing icon resource: {}", cp);
                            return null;
                        }
                        img = NativeImage.read(in);
                    }
                }
                return new NativeImageBackedTexture(() -> "aquamarine_icon_" + name, img);
            } catch (Exception e) {
                TopHud.LOGGER.error("Failed loading icon {}", name, e);
                return null;
            }
        });
    }

    public static void drawIcon(DrawContext context, String iconName, float x, float y, float size, int argbColor) {
        if (ColorUtil.alpha(argbColor) <= 1 || size <= 0.0f) {
            return;
        }
        NativeImageBackedTexture tex = getOrLoad(iconName);
        if (tex == null || tex.getGlTextureView() == null) {
            return;
        }
        GpuSampler linearSampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        TextureSetup setup = TextureSetup.of(tex.getGlTextureView(), linearSampler);
        Render2DEngine.drawTexturedQuad(
                context,
                AquaPipelines.SMOOTH_ICON,
                setup,
                x, y, x + size, y + size,
                0.0f, 0.0f, 1.0f, 1.0f,
                argbColor
        );
    }

    /**
     * Renders an SDF brand icon (e.g. 'logo_a') with a continuous travelling diagonal shimmer wave.
     */
    public static void drawShimmerIcon(
            DrawContext context,
            String iconName,
            float x,
            float y,
            float size,
            int accentArgb,
            int textPrimaryArgb,
            float timeSeconds,
            float alphaFactor
    ) {
        if (alphaFactor <= 0.005f || size <= 0.0f) {
            return;
        }
        NativeImageBackedTexture tex = getOrLoad(iconName);
        if (tex == null || tex.getGlTextureView() == null) {
            return;
        }
        GpuSampler linearSampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        TextureSetup setup = TextureSetup.of(tex.getGlTextureView(), linearSampler);

        int slices = 6;
        for (int i = 0; i < slices; i++) {
            float u0 = (float) i / slices;
            float u1 = (float) (i + 1) / slices;
            float x0 = x + size * u0;
            float x1 = x + size * u1;

            int cTL = ColorUtil.brandShimmer(accentArgb, textPrimaryArgb, u0 * 0.75f, timeSeconds, alphaFactor);
            int cBL = ColorUtil.brandShimmer(accentArgb, textPrimaryArgb, u0 * 0.75f + 0.25f, timeSeconds, alphaFactor);
            int cBR = ColorUtil.brandShimmer(accentArgb, textPrimaryArgb, u1 * 0.75f + 0.25f, timeSeconds, alphaFactor);
            int cTR = ColorUtil.brandShimmer(accentArgb, textPrimaryArgb, u1 * 0.75f, timeSeconds, alphaFactor);

            Render2DEngine.drawTexturedQuadGradient(
                    context,
                    AquaPipelines.SMOOTH_ICON,
                    setup,
                    x0, y, x1, y + size,
                    u0, 0.0f, u1, 1.0f,
                    cTL, cBL, cBR, cTR
            );
        }
    }
}
