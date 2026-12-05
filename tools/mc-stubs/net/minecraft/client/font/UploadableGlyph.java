package net.minecraft.client.font;

import com.mojang.blaze3d.textures.GpuTexture;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface UploadableGlyph {
	public static final float DEFAULT_ASCENT = 0f;
	int getWidth();
	int getHeight();
	void upload(int x, int y, GpuTexture texture);
	boolean hasColor();
	float getOversample();
	default float getXMin() { throw new UnsupportedOperationException(); }
	default float getXMax() { throw new UnsupportedOperationException(); }
	default float getYMin() { throw new UnsupportedOperationException(); }
	default float getYMax() { throw new UnsupportedOperationException(); }
	default float getBearingX() { throw new UnsupportedOperationException(); }
	default float getAscent() { throw new UnsupportedOperationException(); }
}
