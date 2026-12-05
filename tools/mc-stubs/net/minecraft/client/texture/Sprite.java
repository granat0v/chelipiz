package net.minecraft.client.texture;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.textures.GpuTexture;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.SpriteTexturedVertexConsumer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import java.nio.ByteBuffer;

public class Sprite implements AutoCloseable {
	private Identifier atlasId;
	private SpriteContents contents;
	private int x;
	private int y;
	private float minU;
	private float maxU;
	private float minV;
	private float maxV;
	private int padding;
	public Sprite(Identifier atlasId, SpriteContents contents, int atlasWidth, int atlasHeight, int x, int y, int padding) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public float getMinU() { throw new UnsupportedOperationException(); }
	public float getMaxU() { throw new UnsupportedOperationException(); }
	public float getMinV() { throw new UnsupportedOperationException(); }
	public float getMaxV() { throw new UnsupportedOperationException(); }
	public SpriteContents getContents() { throw new UnsupportedOperationException(); }
	public Identifier getAtlasId() { throw new UnsupportedOperationException(); }
	public SpriteContents.Animator createAnimator(GpuBufferSlice bufferSlice, int animationInfoSize) { throw new UnsupportedOperationException(); }
	public float getFrameU(float frame) { throw new UnsupportedOperationException(); }
	public float getFrameV(float frame) { throw new UnsupportedOperationException(); }
	public VertexConsumer getTextureSpecificVertexConsumer(VertexConsumer consumer) { throw new UnsupportedOperationException(); }
	boolean isAnimated() { throw new UnsupportedOperationException(); }
	public void putSpriteInfo(ByteBuffer buffer, int offset, int maxLevel, int width, int height, int stride) { throw new UnsupportedOperationException(); }
	public void upload(GpuTexture texture, int mipmap) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Sprite() {}
}
