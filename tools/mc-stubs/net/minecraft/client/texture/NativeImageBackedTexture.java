package net.minecraft.client.texture;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Path;
import java.util.function.Supplier;

public class NativeImageBackedTexture extends AbstractTexture implements DynamicTexture {
	private static Logger LOGGER;
	private NativeImage image;
	public NativeImageBackedTexture(Supplier<String> nameSupplier, NativeImage image) { throw new UnsupportedOperationException(); }
	public NativeImageBackedTexture(String name, int width, int height, boolean useStb) { throw new UnsupportedOperationException(); }
	public NativeImageBackedTexture(Supplier<String> nameSupplier, int width, int height, boolean useStb) { throw new UnsupportedOperationException(); }
	private void createTexture(Supplier<String> nameSupplier) { throw new UnsupportedOperationException(); }
	private void createTexture(String name) { throw new UnsupportedOperationException(); }
	public void upload() { throw new UnsupportedOperationException(); }
	public NativeImage getImage() { throw new UnsupportedOperationException(); }
	public void setImage(NativeImage image) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void save(Identifier id, Path path) throws IOException { throw new UnsupportedOperationException(); }
	public NativeImageBackedTexture() {}
}
