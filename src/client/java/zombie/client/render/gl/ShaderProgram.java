package zombie.client.render.gl;

import zombie.client.fxutil.Resources;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

import static org.lwjgl.opengl.GL33C.*;

/**
 * Tiny raw-OpenGL shader program wrapper (GLSL 330 core) used for our own post passes.
 */
public final class ShaderProgram {
    private final int id;
    private final Object2IntOpenHashMap<String> uniforms = new Object2IntOpenHashMap<>();

    public ShaderProgram(String name, String vertexSource, String fragmentSource) {
        int vertex = compile(name, GL_VERTEX_SHADER, vertexSource);
        int fragment = compile(name, GL_FRAGMENT_SHADER, fragmentSource);
        id = glCreateProgram();
        glAttachShader(id, vertex);
        glAttachShader(id, fragment);
        glLinkProgram(id);
        glDetachShader(id, vertex);
        glDetachShader(id, fragment);
        glDeleteShader(vertex);
        glDeleteShader(fragment);
        if (glGetProgrami(id, GL_LINK_STATUS) == GL_FALSE) {
            String log = glGetProgramInfoLog(id);
            glDeleteProgram(id);
            throw new IllegalStateException("Failed to link shader program '" + name + "': " + log);
        }
        uniforms.defaultReturnValue(Integer.MIN_VALUE);
    }

    private static final org.slf4j.Logger PROBE_LOG = org.slf4j.LoggerFactory.getLogger("Zombie/ShaderProbe");

    public static ShaderProgram fromResources(String name, String vertexPath, String fragmentPath) {
        String frag = Resources.readString(fragmentPath);
        // DIAG PROBE (temporary): prove which copy of the shader the game actually loads.
        try {
            java.net.URL u = ShaderProgram.class.getClassLoader().getResource(fragmentPath);
            int clw = frag.indexOf("CLW_BASE");
            PROBE_LOG.warn("SHADERPROBE {} url={} len={} hash={} clwSnippet={}", name, u, frag.length(),
                    Integer.toHexString(frag.hashCode()),
                    clw >= 0 ? frag.substring(clw, Math.min(frag.length(), clw + 40)).replace('\n', ' ') : "ABSENT");
        } catch (Throwable t) {
            PROBE_LOG.warn("SHADERPROBE {} probe failed", name, t);
        }
        return new ShaderProgram(name, Resources.readString(vertexPath), frag);
    }

    /**
     * Same as {@link #fromResources(String, String, String)} with {@code defines} injected right after the
     * {@code #version} line of the fragment shader. Used to build one specialised program per mode of an uber
     * shader: the dead branches are compiled out, which lowers register pressure (GPU occupancy) and spares
     * software rasterisers, which evaluate every branch of divergent code.
     */
    public static ShaderProgram fromResources(String name, String vertexPath, String fragmentPath, String defines) {
        return new ShaderProgram(name, Resources.readString(vertexPath),
                inject(Resources.readString(fragmentPath), defines));
    }

    /** Inserts {@code defines} after the first line ({@code #version ...}). */
    public static String inject(String source, String defines) {
        if (defines == null || defines.isEmpty()) {
            return source;
        }
        int eol = source.indexOf('\n');
        if (eol < 0 || !source.startsWith("#version")) {
            return defines + "\n" + source;
        }
        return source.substring(0, eol + 1) + defines + "\n#line 2\n" + source.substring(eol + 1);
    }

    private static int compile(String name, int type, String source) {
        int shader = glCreateShader(type);
        glShaderSource(shader, source);
        glCompileShader(shader);
        if (glGetShaderi(shader, GL_COMPILE_STATUS) == GL_FALSE) {
            String log = glGetShaderInfoLog(shader);
            glDeleteShader(shader);
            throw new IllegalStateException("Failed to compile " + (type == GL_VERTEX_SHADER ? "vertex" : "fragment")
                    + " shader of '" + name + "': " + log);
        }
        return shader;
    }

    public int id() {
        return id;
    }

    public void bind() {
        glUseProgram(id);
    }

    public int uniform(String name) {
        int location = uniforms.getInt(name);
        if (location == Integer.MIN_VALUE) {
            location = glGetUniformLocation(id, name);
            uniforms.put(name, location);
        }
        return location;
    }

    public void setInt(String name, int value) {
        glUniform1i(uniform(name), value);
    }

    public void setFloat(String name, float value) {
        glUniform1f(uniform(name), value);
    }

    public void setVec3(String name, float x, float y, float z) {
        glUniform3f(uniform(name), x, y, z);
    }

    /** ARGB int -> vec3 (0..1). */
    public void setColor(String name, int argb) {
        setVec3(name, ((argb >> 16) & 0xFF) / 255f, ((argb >> 8) & 0xFF) / 255f, (argb & 0xFF) / 255f);
    }

    public void setVec2(String name, float x, float y) {
        glUniform2f(uniform(name), x, y);
    }

    public void setVec4(String name, float x, float y, float z, float w) {
        glUniform4f(uniform(name), x, y, z, w);
    }

    public void delete() {
        glDeleteProgram(id);
    }
}
