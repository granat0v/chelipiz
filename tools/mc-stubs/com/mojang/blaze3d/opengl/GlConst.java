package com.mojang.blaze3d.opengl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.PolygonMode;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.annotation.DeobfuscateClass;

public class GlConst {
	public static int GL_READ_FRAMEBUFFER;
	public static int GL_DRAW_FRAMEBUFFER;
	public static int GL_TRUE;
	public static int GL_FALSE;
	public static int GL_NONE;
	public static int GL_LINES;
	public static int GL_LINE_STRIP;
	public static int GL_TRIANGLE_STRIP;
	public static int GL_TRIANGLE_FAN;
	public static int GL_TRIANGLES;
	public static int GL_POINTS;
	public static int GL_WRITE_ONLY;
	public static int GL_READ_ONLY;
	public static int GL_READ_WRITE;
	public static int GL_MAP_READ_BIT;
	public static int GL_MAP_WRITE_BIT;
	public static int GL_EQUAL;
	public static int GL_LEQUAL;
	public static int GL_LESS;
	public static int GL_GREATER;
	public static int GL_GEQUAL;
	public static int GL_ALWAYS;
	public static int GL_TEXTURE_MAG_FILTER;
	public static int GL_TEXTURE_MIN_FILTER;
	public static int GL_TEXTURE_WRAP_S;
	public static int GL_TEXTURE_WRAP_T;
	public static int GL_NEAREST;
	public static int GL_LINEAR;
	public static int GL_NEAREST_MIPMAP_LINEAR;
	public static int GL_LINEAR_MIPMAP_LINEAR;
	public static int GL_CLAMP_TO_EDGE;
	public static int GL_REPEAT;
	public static int GL_FRONT;
	public static int GL_FRONT_AND_BACK;
	public static int GL_LINE;
	public static int GL_FILL;
	public static int GL_BYTE;
	public static int GL_UNSIGNED_BYTE;
	public static int GL_SHORT;
	public static int GL_UNSIGNED_SHORT;
	public static int GL_INT;
	public static int GL_UNSIGNED_INT;
	public static int GL_FLOAT;
	public static int GL_ZERO;
	public static int GL_ONE;
	public static int GL_SRC_COLOR;
	public static int GL_ONE_MINUS_SRC_COLOR;
	public static int GL_SRC_ALPHA;
	public static int GL_ONE_MINUS_SRC_ALPHA;
	public static int GL_DST_ALPHA;
	public static int GL_ONE_MINUS_DST_ALPHA;
	public static int GL_DST_COLOR;
	public static int GL_ONE_MINUS_DST_COLOR;
	public static int GL_SRC_ALPHA_SATURATE;
	public static int GL_CONSTANT_COLOR;
	public static int GL_ONE_MINUS_CONSTANT_COLOR;
	public static int GL_CONSTANT_ALPHA;
	public static int GL_ONE_MINUS_CONSTANT_ALPHA;
	public static int GL_REPLACE;
	public static int GL_DEPTH_BUFFER_BIT;
	public static int GL_COLOR_BUFFER_BIT;
	public static int GL_RGBA8;
	public static int GL_PROXY_TEXTURE_2D;
	public static int GL_RGBA;
	public static int GL_TEXTURE_WIDTH;
	public static int GL_BGR;
	public static int GL_FUNC_ADD;
	public static int GL_MIN;
	public static int GL_MAX;
	public static int GL_FUNC_SUBTRACT;
	public static int GL_FUNC_REVERSE_SUBTRACT;
	public static int GL_DEPTH_COMPONENT24;
	public static int GL_STATIC_DRAW;
	public static int GL_DYNAMIC_DRAW;
	public static int GL_STREAM_DRAW;
	public static int GL_STATIC_READ;
	public static int GL_DYNAMIC_READ;
	public static int GL_STREAM_READ;
	public static int GL_STATIC_COPY;
	public static int GL_DYNAMIC_COPY;
	public static int GL_STREAM_COPY;
	public static int GL_SYNC_GPU_COMMANDS_COMPLETE;
	public static int GL_TIMEOUT_EXPIRED;
	public static int GL_WAIT_FAILED;
	public static int GL_UNPACK_SWAP_BYTES;
	public static int GL_UNPACK_LSB_FIRST;
	public static int GL_UNPACK_ROW_LENGTH;
	public static int GL_UNPACK_SKIP_ROWS;
	public static int GL_UNPACK_SKIP_PIXELS;
	public static int GL_UNPACK_ALIGNMENT;
	public static int GL_PACK_ALIGNMENT;
	public static int GL_PACK_ROW_LENGTH;
	public static int GL_MAX_TEXTURE_SIZE;
	public static int GL_TEXTURE_2D;
	public static int[] CUBEMAP_TARGETS;
	public static int GL_DEPTH_COMPONENT;
	public static int GL_DEPTH_COMPONENT32;
	public static int GL_FRAMEBUFFER;
	public static int GL_RENDERBUFFER;
	public static int GL_COLOR_ATTACHMENT0;
	public static int GL_DEPTH_ATTACHMENT;
	public static int GL_FRAMEBUFFER_COMPLETE;
	public static int GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT;
	public static int GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT;
	public static int GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER;
	public static int GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER;
	public static int GL_FRAMEBUFFER_UNSUPPORTED;
	public static int GL_LINK_STATUS;
	public static int GL_COMPILE_STATUS;
	public static int GL_VERTEX_SHADER;
	public static int GL_FRAGMENT_SHADER;
	public static int GL_TEXTURE0;
	public static int GL_TEXTURE1;
	public static int GL_TEXTURE2;
	public static int GL_DEPTH_TEXTURE_MODE;
	public static int GL_TEXTURE_COMPARE_MODE;
	public static int GL_ARRAY_BUFFER;
	public static int GL_ELEMENT_ARRAY_BUFFER;
	public static int GL_PIXEL_PACK_BUFFER;
	public static int GL_COPY_READ_BUFFER;
	public static int GL_COPY_WRITE_BUFFER;
	public static int GL_PIXEL_UNPACK_BUFFER;
	public static int GL_UNIFORM_BUFFER;
	public static int GL_ALPHA_BIAS;
	public static int GL_RGB;
	public static int GL_RG;
	public static int GL_R8;
	public static int GL_R8I;
	public static int GL_RED;
	public static int GL_BLEND;
	public static int GL_OUT_OF_MEMORY;
	private static int GL_BUFFER_FLAG_READ_CLIENT;
	private static int GL_BUFFER_FLAG_WRITE_CLIENT;
	private static int GL_MAP_PERSISTENT_BIT;
	public static int toGl(DepthTestFunction function) { throw new UnsupportedOperationException(); }
	public static int toGl(PolygonMode polygonMode) { throw new UnsupportedOperationException(); }
	public static int toGl(DestFactor factor) { throw new UnsupportedOperationException(); }
	public static int toGl(SourceFactor factor) { throw new UnsupportedOperationException(); }
	public static int toGl(VertexFormat.DrawMode drawMode) { throw new UnsupportedOperationException(); }
	public static int toGl(VertexFormat.IndexType type) { throw new UnsupportedOperationException(); }
	public static int toGl(NativeImage.Format format) { throw new UnsupportedOperationException(); }
	public static int toGl(AddressMode addressMode) { throw new UnsupportedOperationException(); }
	public static int toGl(VertexFormatElement.Type type) { throw new UnsupportedOperationException(); }
	public static int toGlInternalId(TextureFormat format) { throw new UnsupportedOperationException(); }
	public static int toGlExternalId(TextureFormat format) { throw new UnsupportedOperationException(); }
	public static int toGlType(TextureFormat format) { throw new UnsupportedOperationException(); }
	public static int toGl(ShaderType type) { throw new UnsupportedOperationException(); }
	public static int bufferUsageToGlFlag(int usage) { throw new UnsupportedOperationException(); }
	public static int bufferUsageToGlEnum(int usage) { throw new UnsupportedOperationException(); }
}
