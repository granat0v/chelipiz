package aquamarine.aquamarine2.client.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

import java.io.InputStream;
import java.util.Optional;

/** Font registry. Main = Inter, secondary = Montserrat, display = Montserrat ExtraBold. */
public final class Fonts {
    private Fonts() {
    }

    public static final Font MAIN = new Font();
    public static final Font SECONDARY = new Font();
    public static final Font DISPLAY = new Font();

    private static boolean loading;
    private static boolean done;
    private static int logoTexture;

    public static synchronized void ensureLoaded() {
        if (done || loading) return;
        loading = true;
        try {
            MAIN.load(read("fonts/inter.ttf"));
            SECONDARY.load(read("fonts/montserrat-semibold.ttf"));
            DISPLAY.load(read("fonts/montserrat-extrabold.ttf"));
            byte[] logo = read("textures/logo.png");
            if (logo != null && logoTexture == 0) logoTexture = Render2D.createTextureFromPng(logo);
            // retry next frame if resources were not ready yet
            done = MAIN.loaded();
        } catch (Exception e) {
            System.err.println("[Aquamarine] font load failed: " + e);
        } finally {
            loading = false;
        }
    }

    public static int logoTexture() {
        return logoTexture;
    }

    private static byte[] read(String path) {
        try {
            Identifier id = Identifier.of("aquamarine2", path);
            Optional<net.minecraft.resource.Resource> res =
                    MinecraftClient.getInstance().getResourceManager().getResource(id);
            if (res.isEmpty()) return null;
            try (InputStream in = res.get().getInputStream()) {
                return in.readAllBytes();
            }
        } catch (Exception e) {
            return null;
        }
    }
}
