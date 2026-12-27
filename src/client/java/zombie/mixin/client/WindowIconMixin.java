package zombie.mixin.client;

import net.minecraft.client.util.Icons;
import net.minecraft.client.util.Window;
import net.minecraft.resource.ResourcePack;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

/** Replaces the default Minecraft window icon with the custom Zombie Client icon set. */
@Mixin(Window.class)
public abstract class WindowIconMixin {
    private static final Logger ZOMBIE_LOGGER = LoggerFactory.getLogger("Zombie/Icon");
    private static final String[] ICON_PATHS = {
            "/assets/zombie/icons/icon_16x16.png",
            "/assets/zombie/icons/icon_32x32.png",
            "/assets/zombie/icons/icon_48x48.png",
            "/assets/zombie/icons/icon_128x128.png",
            "/assets/zombie/icons/icon_256x256.png"
    };

    @Shadow
    @Final
    private long handle;

    @Inject(method = "setIcon", at = @At("HEAD"), cancellable = true)
    private void zombie$setWindowIcon(ResourcePack resourcePack, Icons icons, CallbackInfo ci) {
        if (Platform.get() == Platform.MACOSX) {
            return;
        }
        List<ByteBuffer> decoded = new ArrayList<>(ICON_PATHS.length);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer w = stack.mallocInt(1);
            IntBuffer h = stack.mallocInt(1);
            IntBuffer ch = stack.mallocInt(1);
            List<int[]> sizes = new ArrayList<>(ICON_PATHS.length);

            for (String path : ICON_PATHS) {
                try (InputStream in = WindowIconMixin.class.getResourceAsStream(path)) {
                    if (in == null) {
                        continue;
                    }
                    byte[] bytes = in.readAllBytes();
                    ByteBuffer raw = MemoryUtil.memAlloc(bytes.length);
                    raw.put(bytes).flip();
                    try {
                        ByteBuffer pixels = STBImage.stbi_load_from_memory(raw, w, h, ch, 4);
                        if (pixels != null) {
                            decoded.add(pixels);
                            sizes.add(new int[]{w.get(0), h.get(0)});
                        }
                    } finally {
                        MemoryUtil.memFree(raw);
                    }
                }
            }

            if (decoded.isEmpty()) {
                return;
            }
            GLFWImage.Buffer buf = GLFWImage.malloc(decoded.size(), stack);
            for (int i = 0; i < decoded.size(); i++) {
                buf.position(i);
                buf.width(sizes.get(i)[0]);
                buf.height(sizes.get(i)[1]);
                buf.pixels(decoded.get(i));
            }
            buf.position(0);
            GLFW.glfwSetWindowIcon(handle, buf);
            ci.cancel();
        } catch (Throwable t) {
            ZOMBIE_LOGGER.warn("Could not apply custom Zombie window icon: {}", t.toString());
        } finally {
            for (ByteBuffer img : decoded) {
                STBImage.stbi_image_free(img);
            }
        }
    }
}
