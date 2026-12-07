package aquamarine.aquamarine2.client.fxutil;

import org.lwjgl.system.MemoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/**
 * Reads files bundled inside the mod jar (shaders, fonts).
 */
public final class Resources {
    private Resources() {
    }

    public static byte[] readBytes(String path) {
        try (InputStream in = Resources.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Missing bundled resource: " + path);
            }
            return in.readAllBytes();
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read bundled resource: " + path, e);
        }
    }

    public static String readString(String path) {
        return new String(readBytes(path), StandardCharsets.UTF_8);
    }

    /**
     * Copies a resource into native memory. The caller owns the buffer (free with {@link MemoryUtil#memFree}).
     */
    public static ByteBuffer readDirect(String path) {
        byte[] bytes = readBytes(path);
        ByteBuffer buffer = MemoryUtil.memAlloc(bytes.length);
        buffer.put(bytes).flip();
        return buffer;
    }
}
