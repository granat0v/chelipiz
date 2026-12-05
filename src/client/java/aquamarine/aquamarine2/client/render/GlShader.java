package aquamarine.aquamarine2.client.render;

import aquamarine.aquamarine2.Aquamarine2;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL20C;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public final class GlShader implements AutoCloseable {
    private final int programId;
    private final Map<String, Integer> uniformCache = new HashMap<>();

    public GlShader(String vertResourcePath, String fragResourcePath) {
        String vertSrc = readResource(vertResourcePath);
        String fragSrc = readResource(fragResourcePath);

        int vertId = compile(GL20C.GL_VERTEX_SHADER, vertSrc, vertResourcePath);
        int fragId = compile(GL20C.GL_FRAGMENT_SHADER, fragSrc, fragResourcePath);

        this.programId = GL20C.glCreateProgram();
        GL20C.glAttachShader(this.programId, vertId);
        GL20C.glAttachShader(this.programId, fragId);
        GL20C.glLinkProgram(this.programId);

        if (GL20C.glGetProgrami(this.programId, GL20C.GL_LINK_STATUS) == GL11C.GL_FALSE) {
            String log = GL20C.glGetProgramInfoLog(this.programId);
            Aquamarine2.LOGGER.error("Shader link failed ({} + {}): {}", vertResourcePath, fragResourcePath, log);
        }

        GL20C.glDetachShader(this.programId, vertId);
        GL20C.glDetachShader(this.programId, fragId);
        GL20C.glDeleteShader(vertId);
        GL20C.glDeleteShader(fragId);
    }

    private static int compile(int type, String source, String debugName) {
        int id = GL20C.glCreateShader(type);
        GL20C.glShaderSource(id, source);
        GL20C.glCompileShader(id);
        if (GL20C.glGetShaderi(id, GL20C.GL_COMPILE_STATUS) == GL11C.GL_FALSE) {
            String log = GL20C.glGetShaderInfoLog(id);
            Aquamarine2.LOGGER.error("Shader compile failed ({}): {}", debugName, log);
        }
        return id;
    }

    private static String readResource(String path) {
        try (InputStream in = GlShader.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Missing shader resource: " + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed reading shader resource: " + path, e);
        }
    }

    public int id() {
        return programId;
    }

    public void bind() {
        GL20C.glUseProgram(programId);
    }

    public int uniformLocation(String name) {
        return uniformCache.computeIfAbsent(name, n -> GL20C.glGetUniformLocation(programId, n));
    }

    public void setInt(String name, int v) {
        int loc = uniformLocation(name);
        if (loc >= 0) {
            GL20C.glUniform1i(loc, v);
        }
    }

    public void setFloat(String name, float v) {
        int loc = uniformLocation(name);
        if (loc >= 0) {
            GL20C.glUniform1f(loc, v);
        }
    }

    public void setVec2(String name, float x, float y) {
        int loc = uniformLocation(name);
        if (loc >= 0) {
            GL20C.glUniform2f(loc, x, y);
        }
    }

    public void setVec4(String name, float x, float y, float z, float w) {
        int loc = uniformLocation(name);
        if (loc >= 0) {
            GL20C.glUniform4f(loc, x, y, z, w);
        }
    }

    @Override
    public void close() {
        if (programId != 0) {
            GL20C.glDeleteProgram(programId);
        }
    }
}
