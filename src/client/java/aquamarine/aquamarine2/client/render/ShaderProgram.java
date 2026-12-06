package aquamarine.aquamarine2.client.render;

import org.lwjgl.opengl.GL20;

import java.util.HashMap;
import java.util.Map;

/** Minimal GLSL program wrapper (core profile, #version 150). */
public final class ShaderProgram {
    private final int id;
    private final Map<String, Integer> uniforms = new HashMap<>();

    public ShaderProgram(String vertexSrc, String fragmentSrc) {
        int vs = compile(GL20.GL_VERTEX_SHADER, vertexSrc);
        int fs = compile(GL20.GL_FRAGMENT_SHADER, fragmentSrc);
        id = GL20.glCreateProgram();
        GL20.glAttachShader(id, vs);
        GL20.glAttachShader(id, fs);
        // Fixed attribute locations shared by every program (single VAO layout).
        GL20.glBindAttribLocation(id, 0, "inPos");
        GL20.glBindAttribLocation(id, 1, "inUV");
        GL20.glBindAttribLocation(id, 2, "inColor");
        GL20.glLinkProgram(id);
        if (GL20.glGetProgrami(id, GL20.GL_LINK_STATUS) == 0) {
            throw new IllegalStateException("Shader link failed: " + GL20.glGetProgramInfoLog(id));
        }
        GL20.glDeleteShader(vs);
        GL20.glDeleteShader(fs);
    }

    private static int compile(int type, String src) {
        int shader = GL20.glCreateShader(type);
        GL20.glShaderSource(shader, src);
        GL20.glCompileShader(shader);
        if (GL20.glGetShaderi(shader, GL20.GL_COMPILE_STATUS) == 0) {
            String log = GL20.glGetShaderInfoLog(shader);
            GL20.glDeleteShader(shader);
            throw new IllegalStateException("Shader compile failed: " + log);
        }
        return shader;
    }

    public void bind() {
        GL20.glUseProgram(id);
    }

    public int uniform(String name) {
        Integer loc = uniforms.get(name);
        if (loc == null) {
            loc = GL20.glGetUniformLocation(id, name);
            uniforms.put(name, loc);
        }
        return loc;
    }

    public void uniform1f(String name, float v) {
        GL20.glUniform1f(uniform(name), v);
    }

    public void uniform2f(String name, float x, float y) {
        GL20.glUniform2f(uniform(name), x, y);
    }

    public void uniform4f(String name, float x, float y, float z, float w) {
        GL20.glUniform4f(uniform(name), x, y, z, w);
    }

    public void uniform1i(String name, int v) {
        GL20.glUniform1i(uniform(name), v);
    }

    public int id() {
        return id;
    }
}
