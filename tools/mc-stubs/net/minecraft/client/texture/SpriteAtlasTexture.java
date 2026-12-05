package net.minecraft.client.texture;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.renderer.v1.sprite.FabricSpriteAtlasTexture;
import net.minecraft.SharedConstants;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.Map.Entry;

public class SpriteAtlasTexture extends AbstractTexture implements DynamicTexture, TextureTickListener, FabricSpriteAtlasTexture {
	private static Logger LOGGER;
	public static Identifier BLOCK_ATLAS_TEXTURE;
	public static Identifier ITEMS_ATLAS_TEXTURE;
	public static Identifier PARTICLE_ATLAS_TEXTURE;
	private List<Sprite> spritesToLoad;
	private List<SpriteContents.Animator> animators;
	private Map<Identifier, Sprite> sprites;
	private Sprite missingSprite;
	private Identifier id;
	private int maxTextureSize;
	private int width;
	private int height;
	private int mipLevel;
	private int numMipLevels;
	private GpuTextureView[] mipTextures;
	private GpuBuffer uniformBuffer;
	public SpriteAtlasTexture(Identifier id) { throw new UnsupportedOperationException(); }
	private void createTexture(int width, int height, int mipLevel) { throw new UnsupportedOperationException(); }
	public void create(SpriteLoader.StitchResult stitchResult) { throw new UnsupportedOperationException(); }
	private void upload() { throw new UnsupportedOperationException(); }
	public void save(Identifier id, Path path) throws IOException { throw new UnsupportedOperationException(); }
	private static void dumpAtlasInfos(Path path, String id, Map<Identifier, Sprite> sprites) { throw new UnsupportedOperationException(); }
	public void tickAnimatedSprites() { throw new UnsupportedOperationException(); }
	private void uploadAnimations() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public Sprite getSprite(Identifier id) { throw new UnsupportedOperationException(); }
	public Sprite getMissingSprite() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public int getMaxTextureSize() { throw new UnsupportedOperationException(); }
	int getWidth() { throw new UnsupportedOperationException(); }
	int getHeight() { throw new UnsupportedOperationException(); }
	public SpriteAtlasTexture() {}
}
