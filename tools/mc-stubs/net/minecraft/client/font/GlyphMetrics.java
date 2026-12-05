package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface GlyphMetrics {
	float getAdvance();
	default float getAdvance(boolean bold) { throw new UnsupportedOperationException(); }
	default float getBoldOffset() { throw new UnsupportedOperationException(); }
	default float getShadowOffset() { throw new UnsupportedOperationException(); }
	static GlyphMetrics empty(float advance) { throw new UnsupportedOperationException(); }
}
