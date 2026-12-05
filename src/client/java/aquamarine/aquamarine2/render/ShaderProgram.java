package aquamarine.aquamarine2.render;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;

/** Compiled GLSL program (vert+frag) loaded from the mod resources. */
public final class ShaderProgram {
    private int program;
    private final java.util.HashMap<String, Integer> uniforms = new java.util.HashMap<>();

    public ShaderProgram(String name) {
        String vs = read("assets/aquamarine2/shaders/" + name + ".vert");
        String fs = read("assets/aquamarine2/shaders/" + name + ".frag");
        int v = compile(GL20.GL_VERTEX_SHADER, vs, name + ".vert");
        int f = compile(GL20.GL_FRAGMENT_SHADER, fs, name + ".frag");
        program = GL20.glCreateProgram();
        GL20.glAttachShader(program, v);
        GL20.glAttachShader(program, f);
        GL20.glLinkProgram(program);
        if (GL20.glGetProgrami(program, GL20.GL_LINK_STATUS) == GL11.GL_FALSE) {
            throw new IllegalStateException("link failed " + name + ": " + GL20.glGetProgramInfoLog(program));
        }
        GL20.glDeleteShader(v);
        GL20.glDeleteShader(f);
    }

    private static String read(String path) {
        try (InputStream in = ShaderProgram.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) throw new IllegalStateException("missing shader resource: " + path);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            return out.toString(StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static int compile(int type, String src, String label) {
        int id = GL20.glCreateShader(type);
        GL20.glShaderSource(id, src);
        GL20.glCompileShader(id);
        if (GL20.glGetShaderi(id, GL20.GL_COMPILE_STATUS) == GL11.GL_FALSE) {
            String log = GL20.glGetShaderInfoLog(id);
            GL20.glDeleteShader(id);
            throw new IllegalStateException("compile failed " + label + ": " + log);
        }
        return id;
    }

    public void use() {
        GL20.glUseProgram(program);
    }

    public int loc(String name) {
        Integer cached = uniforms.get(name);
        if (cached == null) {
            int l = GL20.glGetUniformLocation(program, name);
            uniforms.put(name, l);
            return l;
        }
        return cached;
    }

    public void setInt(String n, int v) { GL20.glUniform1i(loc(n), v); }
    public void setFloat(String n, float v) { GL20.glUniform1f(loc(n), v); }
    public void setVec2(String n, float x, float y) { GL20.glUniform2f(loc(n), x, y); }
    public void setVec4(String n, float x, float y, float z, float w) { GL20.glUniform4f(loc(n), x, y, z, w); }

    public void setMat4(String n, FloatBuffer m) { GL20.glUniformMatrix4fv(loc(n), false, m); }

    public void delete() {
        if (program != 0) GL20.glDeleteProgram(program);
        program = 0;
    }
}
