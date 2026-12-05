package net.minecraft.client.texture;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import java.io.IOException;

public class ResourceTexture extends ReloadableTexture {
	public ResourceTexture(Identifier location) { throw new UnsupportedOperationException(); }
	public TextureContents loadContents(ResourceManager resourceManager) throws IOException { throw new UnsupportedOperationException(); }
	public ResourceTexture() {}
}
