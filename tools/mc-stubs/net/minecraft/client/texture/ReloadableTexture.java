package net.minecraft.client.texture;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import java.io.IOException;

public abstract class ReloadableTexture extends AbstractTexture {
	private Identifier textureId;
	public ReloadableTexture(Identifier textureId) { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public void reload(TextureContents textureContents) { throw new UnsupportedOperationException(); }
	protected void load(NativeImage image) { throw new UnsupportedOperationException(); }
	public abstract TextureContents loadContents(ResourceManager resourceManager) throws IOException;
	public ReloadableTexture() {}
}
