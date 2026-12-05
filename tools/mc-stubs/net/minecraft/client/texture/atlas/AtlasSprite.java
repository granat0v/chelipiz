package net.minecraft.client.texture.atlas;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class AtlasSprite {
	private Identifier id;
	private Resource resource;
	private AtomicReference< NativeImage> image;
	private AtomicInteger regionCount;
	public AtlasSprite(Identifier id, Resource resource, int regionCount) { throw new UnsupportedOperationException(); }
	public NativeImage read() throws IOException { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public AtlasSprite() {}
}
