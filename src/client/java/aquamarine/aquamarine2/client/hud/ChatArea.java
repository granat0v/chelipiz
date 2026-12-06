package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.mixin.client.ChatHudAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.Window;

import java.util.ArrayList;
import java.util.List;

/**
 * Screen areas taken by the open chat, in logical UI units: the input bar across the bottom and the
 * column of visible messages above it. HUD blocks that overlap them move up out of the way.
 */
public final class ChatArea {
    private static final List<float[]> AREAS = new ArrayList<>();

    private ChatArea() {
    }

    /** Rectangles {x, y, w, h}, bottom-most first; empty while the chat is closed. */
    public static List<float[]> areas(MinecraftClient client) {
        AREAS.clear();
        if (!(client.currentScreen instanceof ChatScreen) || client.inGameHud == null) {
            return AREAS;
        }
        Window window = client.getWindow();
        float k = AquaRenderer.fromGuiScaled(1.0);
        float sw = window.getScaledWidth();
        float sh = window.getScaledHeight();
        // the input field: drawn from 2 to height - 2, 12 px tall
        AREAS.add(new float[]{0f, (sh - 16f) * k, sw * k, 16f * k});

        if (HudManager.replacesChat()) {
            float[] filled = HudManager.CHAT.filledBounds();
            if (filled[3] > 1f) {
                AREAS.add(filled);
            }
            return AREAS;
        }
        ChatHud chat = client.inGameHud.getChatHud();
        if (chat instanceof ChatHudAccessor access && !access.aquamarine$hidden()) {
            int lines = Math.min(access.aquamarine$visibleMessages().size() - access.aquamarine$scrolledLines(),
                    chat.getVisibleLineCount());
            if (lines > 0) {
                double scale = access.aquamarine$scale();
                int lineH = access.aquamarine$lineHeight();
                double bottom = Math.floor((sh - 40f) / scale);
                double top = bottom - lines * lineH;
                double width = (Math.ceil(access.aquamarine$width() / scale) + 12.0) * scale;
                float y0 = (float) (top * scale) - 2f;
                float y1 = (float) (bottom * scale);
                AREAS.add(new float[]{0f, y0 * k, (float) width * k, (y1 - y0) * k});
            }
        }
        return AREAS;
    }

    /** How far a block at (x, y, w, h) has to move up to clear every area it overlaps. */
    public static float lift(List<float[]> areas, float x, float y, float w, float h) {
        float lift = 0f;
        for (float[] a : areas) {
            float top = y - lift;
            boolean across = x < a[0] + a[2] && x + w > a[0];
            boolean down = top + h > a[1] - 4f && top < a[1] + a[3];
            if (across && down) {
                lift += top + h - (a[1] - 4f);
            }
        }
        return Math.min(lift, Math.max(0f, y - HudElement.MARGIN));
    }
}
