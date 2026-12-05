package net.minecraft.client.texture;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resource.metadata.TextureResourceMetadata;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import java.io.IOException;

public class CubemapTexture extends ReloadableTexture {
	private static int FACE_COUNT;
	private static String[] TEXTURE_SUFFIXES;
	public CubemapTexture(Identifier identifier) { throw new UnsupportedOperationException(); }
	public TextureContents loadContents(ResourceManager resourceManager) throws IOException { throw new UnsupportedOperationException(); }
	protected void load(NativeImage image) { throw new UnsupportedOperationException(); }
	public CubemapTexture() {}
}
