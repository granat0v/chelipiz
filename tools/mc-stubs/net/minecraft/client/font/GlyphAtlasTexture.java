package net.minecraft.client.font;

import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.DynamicTexture;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;
import java.util.function.Supplier;

public class GlyphAtlasTexture extends AbstractTexture implements DynamicTexture {
	private static int ATLAS_SIZE;
	private static float ATLAS_SIZE_F;
	private static float UV_PADDING;
	private TextRenderLayerSet textRenderLayers;
	private boolean hasColor;
	private GlyphAtlasTexture.Slot rootSlot;
	public GlyphAtlasTexture(Supplier<String> nameSupplier, TextRenderLayerSet textRenderLayers, boolean hasColor) { throw new UnsupportedOperationException(); }
	public BakedGlyphImpl bake(GlyphMetrics metrics, UploadableGlyph glyph) { throw new UnsupportedOperationException(); }
	public void save(Identifier id, Path path) { throw new UnsupportedOperationException(); }
	static class Slot {
		public int x;
		public int y;
		private int width;
		private int height;
		private GlyphAtlasTexture.Slot subSlot1;
		private GlyphAtlasTexture.Slot subSlot2;
		private boolean occupied;
		public Slot(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
		GlyphAtlasTexture.Slot findSlotFor(UploadableGlyph glyph) { throw new UnsupportedOperationException(); }
		public Slot() {}
	}
	public GlyphAtlasTexture() {}
}
