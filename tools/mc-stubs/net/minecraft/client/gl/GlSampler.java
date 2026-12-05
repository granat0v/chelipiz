package net.minecraft.client.gl;

import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL33C;
import java.util.OptionalDouble;

public class GlSampler extends GpuSampler {
	private static int GL_TEXTURE_WRAP_S;
	private static int GL_TEXTURE_WRAP_T;
	private static int GL_TEXTURE_MAX_ANISOTROPY_EXT;
	private static int GL_TEXTURE_MIN_FILTER;
	private static int GL_TEXTURE_MAG_FILTER;
	private static int GL_NEAREST_MIPMAP_LINEAR;
	private static int GL_LINEAR_MIPMAP_LINEAR;
	private static int GL_NEAREST;
	private static int GL_LINEAR;
	private static int GL_TEXTURE_MAX_LOD;
	private int samplerId;
	private AddressMode addressModeU;
	private AddressMode addressModeV;
	private FilterMode minFilterMode;
	private FilterMode magFilterMode;
	private int maxAnisotropy;
	private OptionalDouble maxLevelOfDetail;
	private boolean closed;
	public GlSampler(AddressMode addressModeU, AddressMode addressModeV, FilterMode minFilterMode, FilterMode magFilterMode, int maxAnisotropy, OptionalDouble maxLevelOfDetail) { throw new UnsupportedOperationException(); }
	public int getSamplerId() { throw new UnsupportedOperationException(); }
	public AddressMode getAddressModeU() { throw new UnsupportedOperationException(); }
	public AddressMode getAddressModeV() { throw new UnsupportedOperationException(); }
	public FilterMode getMinFilterMode() { throw new UnsupportedOperationException(); }
	public FilterMode getMagFilterMode() { throw new UnsupportedOperationException(); }
	public int getMaxAnisotropy() { throw new UnsupportedOperationException(); }
	public OptionalDouble getMaxLevelOfDetail() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public boolean isClosed() { throw new UnsupportedOperationException(); }
	public GlSampler() {}
}
