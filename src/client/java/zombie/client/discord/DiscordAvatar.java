package zombie.client.discord;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Downloads the Discord avatar reported by {@link DiscordIpc} and exposes it as a UI texture.
 * The network work happens on a daemon thread; the texture upload happens on the render thread
 * via {@link #update()}, which the ClickGui header calls every frame. Best effort and silent.
 */
public final class DiscordAvatar {
    private static volatile String wantedUrl = "";
    private static volatile String shownUrl = "";
    private static volatile byte[] pendingBytes;
    private static volatile String pendingUrl = "";
    private static volatile boolean loading;
    private static NativeImageBackedTexture texture;

    private DiscordAvatar() {
    }

    /** Render thread: starts a download when the Discord avatar changed and none is in flight. */
    public static void ensure() {
        String url = "";
        try {
            url = DiscordIpc.discordAvatarUrl();
        } catch (Throwable ignored) {
        }
        if (url == null || url.isEmpty() || url.equals(shownUrl)) {
            return;
        }
        String target = url;
        if (loading && target.equals(wantedUrl)) {
            return;
        }
        if (pendingBytes != null && target.equals(pendingUrl)) {
            return;
        }
        wantedUrl = target;
        loading = true;
        Thread t = new Thread(() -> {
            byte[] bytes = null;
            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(target).openConnection();
                conn.setConnectTimeout(6000);
                conn.setReadTimeout(6000);
                conn.setRequestProperty("User-Agent", "Mozilla/5.0 (ZombieClient)");
                try (InputStream in = conn.getInputStream()) {
                    bytes = in.readAllBytes();
                }
            } catch (Throwable ignored) {
            }
            pendingBytes = bytes;
            pendingUrl = target;
            loading = false;
        }, "Zombie-DiscordAvatar");
        t.setDaemon(true);
        t.start();
    }

    /** Render thread: uploads a freshly downloaded avatar, if any. */
    public static void update() {
        byte[] bytes = pendingBytes;
        if (bytes == null) {
            return;
        }
        pendingBytes = null;
        String url = pendingUrl;
        if (bytes.length == 0 || !url.equals(wantedUrl)) {
            return;
        }
        try (NativeImage image = NativeImage.read(new ByteArrayInputStream(bytes))) {
            if (image == null) {
                return;
            }
            NativeImage copy = new NativeImage(image.getWidth(), image.getHeight(), false);
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    copy.setColorArgb(x, y, image.getColorArgb(x, y));
                }
            }
            if (texture != null) {
                texture.close();
            }
            texture = new NativeImageBackedTexture(() -> "zombie discord avatar", copy);
            texture.upload();
            shownUrl = url;
        } catch (Throwable ignored) {
        }
    }

    /** The avatar texture for the UI shader, or null while it has not arrived. */
    public static GpuTextureView view() {
        if (texture == null) {
            return null;
        }
        try {
            return texture.getGlTextureView();
        } catch (Throwable ignored) {
            return null;
        }
    }
}
