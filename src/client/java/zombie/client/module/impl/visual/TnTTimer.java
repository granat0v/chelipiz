package zombie.client.module.impl.visual;

import zombie.client.module.Category;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.font.Fonts;
import zombie.client.render.fx.FxOverlay;
import zombie.client.render.fx.Render2D;
import zombie.client.render.fx.WorldFx;
import zombie.client.ui.Colors;
import net.minecraft.entity.TntEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Box;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Live countdown timers on primed TNT: a circular progress ring tag in screen space plus an optional ground blast
 * radius ring and pulsing danger box shifting emerald -> amber -> crimson as the fuse expires.
 */
public final class TnTTimer extends VisualModule {
    private record ActiveTnt(int id, double x, double y, double z, float remainSec, float progress, int color,
                             Box box) {
    }

    private static final ItemStack TNT_ICON = new ItemStack(Items.TNT);

    private final NumberSetting range = add(new NumberSetting("Range", 48, 8, 96, 4).suffix(" bl"));
    private final BoolSetting showRing = add(new BoolSetting("Timer ring", true)
            .describe("Circular countdown arc around the TNT badge"));
    private final BoolSetting blastRadius = add(new BoolSetting("Blast radius", true)
            .describe("Expanding ring on the ground marking the TNT explosion zone"));
    private final BoolSetting fuseBox = add(new BoolSetting("Flash box", true)
            .describe("Highlight the primed TNT entity with a colour shifting from green to red"));
    private final BoolSetting fuseBar = add(new BoolSetting("Fuse bar", false)
            .describe("Compact horizontal fuse bar inside the tag"));

    private final Map<Integer, Integer> maxFuses = new HashMap<>();
    private final Set<Integer> aliveIds = new HashSet<>();
    private final List<ActiveTnt> active = new ArrayList<>();
    private final float[] screen = new float[3];
    private net.minecraft.client.world.ClientWorld lastWorld;

    public TnTTimer() {
        super("TnTTimer", "Countdown timer, ring and blast zone for primed TNT", Category.VISUALS, false);
    }

    @Override
    protected void onDisable() {
        active.clear();
        maxFuses.clear();
        aliveIds.clear();
    }

    private static int fuseColor(float remainSec) {
        if (remainSec > 2.2f) {
            return 0xFF34D399;
        }
        if (remainSec > 1.0f) {
            float t = (2.2f - remainSec) / 1.2f;
            return Colors.lerp(0xFF34D399, 0xFFFBBF24, t);
        }
        float t = Math.max(0f, Math.min(1f, (1.0f - remainSec) / 1.0f));
        return Colors.lerp(0xFFFBBF24, 0xFFFF4D5E, t);
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.world == null || mc.player == null) {
            active.clear();
            maxFuses.clear();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            maxFuses.clear();
            lastWorld = mc.world;
        }
        active.clear();
        aliveIds.clear();
        double maxDist2 = range.getFloat() * range.getFloat();
        Box area = mc.player.getBoundingBox().expand(range.getFloat());
        List<TntEntity> list = mc.world.getEntitiesByClass(TntEntity.class, area, e -> e.isAlive() && !e.isRemoved());
        for (TntEntity tnt : list) {
            if (tnt.squaredDistanceTo(mc.player) > maxDist2) {
                continue;
            }
            int id = tnt.getId();
            int fuse = Math.max(0, tnt.getFuse());
            aliveIds.add(id);
            int maxFuse = maxFuses.compute(id, (k, prev) -> {
                if (prev == null) {
                    return fuse >= 65 && fuse <= 80 ? 80 : Math.max(20, fuse);
                }
                return Math.max(prev, fuse);
            });
            float remain = Math.max(0f, (fuse - tickDelta) / 20f);
            float progress = Math.max(0f, Math.min(1f, (fuse - tickDelta) / Math.max(1f, maxFuse)));
            double x = ix(tnt, tickDelta);
            double y = iy(tnt, tickDelta);
            double z = iz(tnt, tickDelta);
            int col = fuseColor(remain);
            active.add(new ActiveTnt(id, x, y, z, remain, progress, col,
                    new Box(x - 0.5, y, z - 0.5, x + 0.5, y + 1.0, z + 0.5)));
        }
        maxFuses.keySet().retainAll(aliveIds);
        if (active.isEmpty()) {
            return;
        }

        float time = WorldFx.time();
        WorldFx.xray(false);
        WorldFx.glow(1.2f);
        for (ActiveTnt t : active) {
            float urgency = 1f - t.progress;
            float flash = 0.72f + 0.28f * (float) Math.sin(time * (5f + 16f * urgency));
            if (fuseBox.isEnabled()) {
                Box b = t.box.expand(0.02 + 0.03 * (1f - t.progress) * flash);
                WorldFx.box(b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ,
                        alpha(t.color, 0.14f + 0.20f * urgency * flash),
                        alpha(t.color, 0.92f), 0.028f, true);
            }
            if (blastRadius.isEnabled()) {
                float r = 4.0f;
                WorldFx.ground(true, WorldFx.RING, t.x, t.y + 0.04, t.z, r * 2f, time * 0.45f,
                        alpha(t.color, (0.38f + 0.42f * urgency) * flash));
                // Closing inner warning ring
                float innerR = Math.max(0.5f, r * t.progress);
                WorldFx.ground(true, WorldFx.RING, t.x, t.y + 0.05, t.z, innerR * 2f, -time * 0.9f,
                        alpha(t.color, 0.65f * flash));
            }
        }
        WorldFx.glow(0f);
    }

    @Override
    public boolean overlayActive() {
        return isEnabled() && !active.isEmpty();
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
        boolean ring = showRing.isEnabled();
        boolean bar = fuseBar.isEnabled();
        for (ActiveTnt t : active) {
            if (!FxOverlay.toScreen(t.x, t.y + 1.38, t.z, screen)) {
                continue;
            }
            float x = screen[0];
            float y = screen[1];
            float k = Math.max(0.65f, Math.min(1.15f, 10f / Math.max(1f, screen[2])));
            String label = String.format(Locale.ROOT, "%.1fs", t.remainSec);
            float fs = 10.5f * k;
            float pad = 5.5f * k;
            float ringR = 9.5f * k;
            float iconS = 13f * k;
            float tw = Render2D.textWidth(label, Fonts.TEXT_BOLD, fs);
            float lead = ring ? ringR * 2f + 5f * k : iconS + 4f * k;
            float w = pad * 2f + lead + tw;
            float h = Math.max(ring ? ringR * 2f : iconS, fs) + pad * 2f + (bar ? 5f * k : 0f);
            float bx = x - w * 0.5f;
            float by = y - h;
            Tags.plate(Render2D.canvas(), bx, by, w, h, k, t.color, 1f);
            float cy = by + (bar ? (h - 5f * k) : h) * 0.5f;
            if (ring) {
                float rcx = bx + pad + ringR;
                Render2D.circleStroke(rcx, cy, ringR, 2.0f * k, 0x38000000);
                float start = (float) (-Math.PI * 0.5);
                Render2D.arc(rcx, cy, ringR, start, start + (float) (Math.PI * 2.0 * t.progress), 2.1f * k, t.color);
                Render2D.item(TNT_ICON, rcx - iconS * 0.5f, cy - iconS * 0.5f, iconS);
                Render2D.text(label, rcx + ringR + 5f * k, cy, Fonts.TEXT_BOLD, fs, t.color, Render2D.LEFT);
            } else {
                Render2D.item(TNT_ICON, bx + pad, cy - iconS * 0.5f, iconS);
                Render2D.text(label, bx + pad + iconS + 4f * k, cy, Fonts.TEXT_BOLD, fs, t.color, Render2D.LEFT);
            }
            if (bar) {
                float barX = bx + pad;
                float barY = by + h - pad - 2.2f * k;
                float barW = w - pad * 2f;
                Render2D.roundRect(barX, barY, barW, 2.6f * k, 1.3f * k, 0x40000000);
                Render2D.roundRect(barX, barY, barW * t.progress, 2.6f * k, 1.3f * k, t.color);
            }
            Render2D.line(x, by + h, x, y + 6f * k, 1.2f * k, Colors.alpha(t.color, 0.55f));
        }
    }
}
