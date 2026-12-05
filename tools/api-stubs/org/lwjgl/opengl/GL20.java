package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/** Compile-time stub of LWJGL GL20 (only members Aquamarine uses). */
public final class GL20 {
    private GL20() {}
    public static final int GL_VERTEX_SHADER = 0x8B31;
    public static final int GL_FRAGMENT_SHADER = 0x8B30;
    public static final int GL_COMPILE_STATUS = 0x8B81;
    public static final int GL_LINK_STATUS = 0x8B82;
    public static final int GL_VALIDATE_STATUS = 0x8B83;
    public static final int GL_DELETE_STATUS = 0x8B80;
    public static final int GL_INFO_LOG_LENGTH = 0x8B84;
    public static final int GL_ATTACHED_SHADERS = 0x8B85;
    public static final int GL_ACTIVE_UNIFORMS = 0x8B86;
    public static final int GL_ACTIVE_UNIFORM_MAX_LENGTH = 0x8B87;
    public static final int GL_ACTIVE_ATTRIBUTES = 0x8B89;
    public static final int GL_ACTIVE_ATTRIBUTE_MAX_LENGTH = 0x8B8A;
    public static final int GL_SHADING_LANGUAGE_VERSION = 0x8B8C;
    public static final int GL_CURRENT_PROGRAM = 0x8B8D;
    public static final int GL_SHADER_TYPE = 0x8B4F;
    public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS = 0x8B4A;
    public static final int GL_MAX_VARYING_FLOATS = 0x8B4B;
    public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS = 0x8B4C;
    public static final int GL_MAX_TEXTURE_IMAGE_UNITS = 0x8872;
    public static final int GL_MAX_FRAGMENT_UNIFORM_COMPONENTS = 0x8B49;
    public static final int GL_MAX_VERTEX_ATTRIBS = 0x8869;
    public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS = 0x8B4D;
    public static final int GL_SHADER_BINARY_FORMATS = 0x8DF8;
    public static final int GL_NUM_SHADER_BINARY_FORMATS = 0x8DF9;
    public static final int GL_FLOAT_VEC2 = 0x8B50;
    public static final int GL_FLOAT_VEC3 = 0x8B51;
    public static final int GL_FLOAT_VEC4 = 0x8B52;
    public static final int GL_INT_VEC2 = 0x8B53;
    public static final int GL_INT_VEC3 = 0x8B54;
    public static final int GL_INT_VEC4 = 0x8B55;
    public static final int GL_BOOL = 0x8B56;
    public static final int GL_FLOAT_MAT2 = 0x8B5A;
    public static final int GL_FLOAT_MAT3 = 0x8B5B;
    public static final int GL_FLOAT_MAT4 = 0x8B5C;
    public static final int GL_SAMPLER_2D = 0x8B5E;
    public static final int GL_SAMPLER_3D = 0x8B5F;
    public static final int GL_SAMPLER_CUBE = 0x8B60;
    public static final int GL_SAMPLER_2D_SHADOW = 0x8B62;
    public static final int GL_MAX_DRAW_BUFFERS = 0x8824;
    public static final int GL_DRAW_BUFFER0 = 0x8825;
    public static final int GL_PIXEL_UNPACK_BUFFER = 0x88EC;
    public static final int GL_PIXEL_PACK_BUFFER = 0x88EB;
    public static final int GL_POINT_SPRITE_COORD_ORIGIN = 0x8CA0;
    public static final int GL_LOWER_LEFT = 0x8CA1;
    public static final int GL_UPPER_LEFT = 0x8CA2;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_TYPE = 0x8CD0;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_NAME = 0x8CD1;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LEVEL = 0x8CD2;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_CUBE_MAP_FACE = 0x8CD3;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LAYER = 0x8CD4;

    public static int glCreateShader(int type) { return 0; }
    public static void glDeleteShader(int shader) {}
    public static void glShaderSource(int shader, CharSequence string) {}
    public static void glCompileShader(int shader) {}
    public static void glGetShaderiv(int shader, int pname, IntBuffer params) {}
    public static void glGetShaderiv(int shader, int pname, int[] params) {}
    public static String glGetShaderInfoLog(int shader) { return null; }
    public static void glAttachShader(int program, int shader) {}
    public static void glDetachShader(int program, int shader) {}
    public static int glCreateProgram() { return 0; }
    public static void glDeleteProgram(int program) {}
    public static void glLinkProgram(int program) {}
    public static void glValidateProgram(int program) {}
    public static void glGetProgramiv(int program, int pname, IntBuffer params) {}
    public static void glGetProgramiv(int program, int pname, int[] params) {}
    public static String glGetProgramInfoLog(int program) { return null; }
    public static void glBindAttribLocation(int program, int index, CharSequence name) {}
    public static int glGetAttribLocation(int program, CharSequence name) { return 0; }
    public static int glGetUniformLocation(int program, CharSequence name) { return 0; }
    public static void glGetActiveUniform(int program, int index, IntBuffer length, ByteBuffer name) {}
    public static String glGetActiveUniform(int program, int index, IntBuffer length) { return null; }
    public static void glGetActiveAttrib(int program, int index, IntBuffer length, ByteBuffer name) {}
    public static String glGetActiveAttrib(int program, int index, IntBuffer length) { return null; }
    public static void glUniform1f(int location, float v0) {}
    public static void glUniform2f(int location, float v0, float v1) {}
    public static void glUniform3f(int location, float v0, float v1, float v2) {}
    public static void glUniform4f(int location, float v0, float v1, float v2, float v3) {}
    public static void glUniform1i(int location, int v0) {}
    public static void glUniform2i(int location, int v0, int v1) {}
    public static void glUniform3i(int location, int v0, int v1, int v2) {}
    public static void glUniform4i(int location, int v0, int v1, int v2, int v3) {}
    public static void glUniform1fv(int location, FloatBuffer value) {}
    public static void glUniform2fv(int location, FloatBuffer value) {}
    public static void glUniform3fv(int location, FloatBuffer value) {}
    public static void glUniform4fv(int location, FloatBuffer value) {}
    public static void glUniform1iv(int location, IntBuffer value) {}
    public static void glUniformMatrix2fv(int location, boolean transpose, FloatBuffer value) {}
    public static void glUniformMatrix3fv(int location, boolean transpose, FloatBuffer value) {}
    public static void glUniformMatrix4fv(int location, boolean transpose, FloatBuffer value) {}
    public static void glDisableVertexAttribArray(int index) {}
    public static void glEnableVertexAttribArray(int index) {}
    public static void glVertexAttribPointer(int index, int size, int type, boolean normalized, int stride, ByteBuffer pointer) {}
    public static void glVertexAttribPointer(int index, int size, int type, boolean normalized, int stride, long pointer) {}
    public static void glGetVertexAttribiv(int index, int pname, IntBuffer params) {}
    public static void glGetUniformiv(int program, int location, IntBuffer params) {}
    public static void glGetUniformfv(int program, int location, FloatBuffer params) {}
    public static void glBlendEquationSeparate(int modeRGB, int modeAlpha) {}
    public static void glStencilOpSeparate(int face, int sfail, int dpfail, int dppass) {}
    public static void glStencilFuncSeparate(int face, int func, int ref, int mask) {}
    public static void glStencilMaskSeparate(int face, int mask) {}
    public static boolean glIsShader(int shader) { return false; }
    public static boolean glIsProgram(int program) { return false; }
    public static void glUseProgram(int program) {}
    public static int glGetProgrami(int program, int pname) { return 0; }
    public static int glGetShaderi(int shader, int pname) { return 0; }
}
