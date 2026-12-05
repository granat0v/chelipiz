package net.minecraft.client.texture;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Collection;
import java.util.Locale;

public class TextureStitcherCannotFitException extends RuntimeException {
	private Collection<TextureStitcher.Stitchable> sprites;
	public TextureStitcherCannotFitException(TextureStitcher.Stitchable sprite, Collection<TextureStitcher.Stitchable> sprites) { throw new UnsupportedOperationException(); }
	public Collection<TextureStitcher.Stitchable> getSprites() { throw new UnsupportedOperationException(); }
	public TextureStitcherCannotFitException() {}
}
