package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.client.util.Color;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;

/**
 * OpenGL 3.2+ shader program wrapper with fixed vertex attribute bindings:
 * 0 = aPos (vec2), 1 = aUV (vec2), 2 = aColor (vec4).
 */
public final class Shader {

    public final int program;
    private final Map<String, Integer> uniforms = new HashMap<>();
    private final FloatBuffer matBuf = BufferUtils.createFloatBuffer(16);

    public Shader(String vert, String frag) {
        int v = compile(GL20.GL_VERTEX_SHADER, vert);
        int f = compile(GL20.GL_FRAGMENT_SHADER, frag);
        program = GL20.glCreateProgram();
        GL20.glAttachShader(program, v);
        GL20.glAttachShader(program, f);
        GL20.glBindAttribLocation(program, 0, "aPos");
        GL20.glBindAttribLocation(program, 1, "aUV");
        GL20.glBindAttribLocation(program, 2, "aColor");
        GL30.glBindFragDataLocation(program, 0, "fragColor");
        GL20.glLinkProgram(program);
        if (GL20.glGetProgrami(program, GL20.GL_LINK_STATUS) == 0) {
            throw new RuntimeException("Aquamarine shader link failed: " + GL20.glGetProgramInfoLog(program));
        }
        GL20.glDeleteShader(v);
        GL20.glDeleteShader(f);
    }

    private int compile(int type, String src) {
        int s = GL20.glCreateShader(type);
        GL20.glShaderSource(s, src);
        GL20.glCompileShader(s);
        if (GL20.glGetShaderi(s, GL20.GL_COMPILE_STATUS) == 0) {
            throw new RuntimeException("Aquamarine shader compile failed:\n"
                    + GL20.glGetShaderInfoLog(s) + "\n--- source ---\n" + src);
        }
        return s;
    }

    public void bind() {
        GL20.glUseProgram(program);
    }

    public int loc(String name) {
        return uniforms.computeIfAbsent(name, n -> GL20.glGetUniformLocation(program, n));
    }

    public void setFloat(String name, float v) {
        int l = loc(name);
        if (l >= 0) GL20.glUniform1f(l, v);
    }

    public void setInt(String name, int v) {
        int l = loc(name);
        if (l >= 0) GL20.glUniform1i(l, v);
    }

    public void setVec2(String name, float x, float y) {
        int l = loc(name);
        if (l >= 0) GL20.glUniform2f(l, x, y);
    }

    public void setVec3(String name, float x, float y, float z) {
        int l = loc(name);
        if (l >= 0) GL20.glUniform3f(l, x, y, z);
    }

    public void setVec4(String name, float x, float y, float z, float w) {
        int l = loc(name);
        if (l >= 0) GL20.glUniform4f(l, x, y, z, w);
    }

    public void setColor(String name, int argb) {
        setVec4(name, Color.rf(argb), Color.gf(argb), Color.bf(argb), Color.af(argb));
    }

    public void setMat4(String name, Matrix4f m) {
        int l = loc(name);
        if (l >= 0) {
            matBuf.clear();
            m.get(matBuf);
            GL20.glUniformMatrix4fv(l, false, matBuf);
        }
    }

    public void dispose() {
        GL20.glDeleteProgram(program);
    }
}
