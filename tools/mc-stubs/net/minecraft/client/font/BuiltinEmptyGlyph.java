package net.minecraft.client.font;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public enum BuiltinEmptyGlyph implements GlyphMetrics {
	WHITE, MISSING;
	BuiltinEmptyGlyph() {}
	public NativeImage image;
	BuiltinEmptyGlyph(Supplier<NativeImage> imageSupplier) { throw new UnsupportedOperationException(); }
	public float getAdvance() { throw new UnsupportedOperationException(); }
	public BakedGlyphImpl bake(GlyphBaker glyphBaker) { throw new UnsupportedOperationException(); }
	private static NativeImage createRectImage(int width, int height, BuiltinEmptyGlyph.ColorSupplier colorSupplier) { throw new UnsupportedOperationException(); }
	interface ColorSupplier {
		int getColor(int x, int y);
	}
}
