package net.minecraft.client.texture;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resource.metadata.TextureResourceMetadata;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public record TextureContents(NativeImage image, TextureResourceMetadata metadata) implements Closeable {
	public static TextureContents load(ResourceManager resourceManager, Identifier textureId) throws IOException { throw new UnsupportedOperationException(); }
	public static TextureContents createMissing() { throw new UnsupportedOperationException(); }
	public boolean blur() { throw new UnsupportedOperationException(); }
	public boolean clamp() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
}
