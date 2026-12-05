package aquamarine.aquamarine2.client.manager;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.Module;
import aquamarine.aquamarine2.client.module.HudModule;
import aquamarine.aquamarine2.client.module.IslandModule;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;
import net.minecraft.client.MinecraftClient;

import java.util.EnumMap;
import java.util.Map;

/**
 * Layouts and renders all active HudElements across anchors and free-dragged positions,
 * plus interactive HUD drag-and-snap when ClickGUI is open.
 */
public class HudManager {

    private HudElement draggingElement = null;
    private float dragOffsetX = 0f, dragOffsetY = 0f;
    private boolean snappedCenterX = false, snappedCenterY = false;

    public void notifyIslandEvent(String moduleName, boolean enabled) {
        IslandModule island = Aquamarine.get().modules().get(IslandModule.class);
        if (island != null) {
            island.pushEvent(moduleName, enabled);
        }
    }

    public void render(boolean editOverlay, double mouseX, double mouseY) {
        HudModule hudMod = Aquamarine.get().modules().get(HudModule.class);
        if (hudMod != null && !hudMod.enabled) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        float sw = mc.getWindow().getScaledWidth();
        float sh = mc.getWindow().getScaledHeight();
        float margin = hudMod != null ? hudMod.margin.getFloat() : 8f;
        float gap = 5f;

        ThemeSettings ts = Aquamarine.get().themes().settings();
        float speed = ts.smoothAnimations ? ts.animSpeed : 60f;

        Map<HudElement.Anchor, Float> offsets = new EnumMap<>(HudElement.Anchor.class);
        for (HudElement.Anchor a : HudElement.Anchor.values()) offsets.put(a, margin);

        for (Module m : Aquamarine.get().modules().all()) {
            if (!(m instanceof HudElement el)) continue;
            float alpha = el.visibilityAlpha(speed);
            if (alpha <= 0.01f) continue;

            el.measure();
            if (el.width <= 0.5f || el.height <= 0.5f) continue;

            HudElement.Anchor anchor = el.anchor();
            float cur = offsets.getOrDefault(anchor, margin);

            switch (anchor) {
                case TOP_LEFT -> {
                    el.x = margin;
                    el.y = cur;
                    offsets.put(anchor, cur + el.height + gap);
                }
                case TOP_CENTER -> {
                    el.x = (sw - el.width) * 0.5f;
                    el.y = cur;
                    offsets.put(anchor, cur + el.height + gap);
                }
                case TOP_RIGHT -> {
                    el.x = sw - margin - el.width;
                    el.y = cur;
                    offsets.put(anchor, cur + el.height + gap);
                }
                case BOTTOM_LEFT -> {
                    el.x = margin;
                    el.y = sh - cur - el.height;
                    offsets.put(anchor, cur + el.height + gap);
                }
                case BOTTOM_CENTER -> {
                    el.x = (sw - el.width) * 0.5f;
                    el.y = sh - cur - el.height - 26f;
                    offsets.put(anchor, cur + el.height + gap);
                }
                case BOTTOM_RIGHT -> {
                    el.x = sw - margin - el.width;
                    el.y = sh - cur - el.height;
                    offsets.put(anchor, cur + el.height + gap);
                }
                case FREE -> {
                    if (el.freeX < 0f || el.freeY < 0f) {
                        el.freeX = 0.02f;
                        el.freeY = 0.15f;
                    }
                    if (el != draggingElement) {
                        el.x = el.freeX * Math.max(1f, sw - el.width);
                        el.y = el.freeY * Math.max(1f, sh - el.height);
                    }
                }
            }

            el.renderHud(alpha);

            if (editOverlay) {
                boolean hov = Maths.inBounds(mouseX, mouseY, el.x, el.y, el.width, el.height) || el == draggingElement;
                if (hov) {
                    int col = Color.mulAlpha(Aquamarine.get().themes().accent(), el == draggingElement ? 0.85f : 0.45f);
                    Renderer.roundRectBorder(el.x - 1.5f, el.y - 1.5f, el.width + 3f, el.height + 3f,
                                             ts.cornerRadius + 1.5f, 0, 1.2f, col);
                }
            }
        }

        if (draggingElement != null) {
            int guideCol = Color.mulAlpha(Aquamarine.get().themes().accent(), 0.45f);
            if (snappedCenterX) {
                Renderer.line(sw * 0.5f, 0f, sw * 0.5f, sh, 1f, guideCol);
            }
            if (snappedCenterY) {
                Renderer.line(0f, sh * 0.5f, sw, sh * 0.5f, 1f, guideCol);
            }
        }
    }

    public boolean mouseClicked(double mx, double my, int button) {
        if (button != 0) return false;
        HudModule hudMod = Aquamarine.get().modules().get(HudModule.class);
        if (hudMod != null && !hudMod.enabled) return false;

        for (Module m : Aquamarine.get().modules().all()) {
            if (!(m instanceof HudElement el) || !el.enabled) continue;
            if (el.width > 1f && el.height > 1f && Maths.inBounds(mx, my, el.x, el.y, el.width, el.height)) {
                draggingElement = el;
                dragOffsetX = (float) mx - el.x;
                dragOffsetY = (float) my - el.y;
                return true;
            }
        }
        return false;
    }

    public boolean mouseDragged(double mx, double my) {
        if (draggingElement == null) return false;
        MinecraftClient mc = MinecraftClient.getInstance();
        float sw = mc.getWindow().getScaledWidth();
        float sh = mc.getWindow().getScaledHeight();

        float nx = Maths.clamp((float) mx - dragOffsetX, 2f, Math.max(2f, sw - draggingElement.width - 2f));
        float ny = Maths.clamp((float) my - dragOffsetY, 2f, Math.max(2f, sh - draggingElement.height - 2f));

        // Magnetic center snap
        float centerX = (sw - draggingElement.width) * 0.5f;
        float centerY = (sh - draggingElement.height) * 0.5f;
        snappedCenterX = Math.abs(nx - centerX) < 6f;
        snappedCenterY = Math.abs(ny - centerY) < 6f;
        if (snappedCenterX) nx = centerX;
        if (snappedCenterY) ny = centerY;

        draggingElement.setFreePosition(nx, ny, sw, sh);
        return true;
    }

    public void mouseReleased() {
        draggingElement = null;
        snappedCenterX = false;
        snappedCenterY = false;
    }

    public boolean isDragging() {
        return draggingElement != null;
    }
}
