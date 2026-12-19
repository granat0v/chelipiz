package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.impl.AttackAura;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.chams.EspModelRenderer;
import aquamarine.aquamarine2.client.render.fx.FxEvents;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Breadcrumbs: a hologram of the target where it stood a moment ago (0.2..1.5 s), up to three echoes. Shows where
 * a strafing opponent came from and how the server may still see it. Snapshots are the game's own render states,
 * taken every frame, so the ghost has the real pose: arms, legs, armour.
 */
public final class Breadcrumbs extends VisualModule {
    private final ModeSetting who = add(new ModeSetting("Targets", "Target", "Target", "Players")
            .describe("Target: the one you fight (hit within a few seconds or AttackAura's). Players: up to four "
                    + "nearest players"));
    private final NumberSetting delay = add(new NumberSetting("Delay", 0.6, 0.2, 1.5, 0.05).suffix(" s")
            .describe("How long ago the ghost stood there"));
    private final NumberSetting echoes = add(new NumberSetting("Echoes", 1, 1, 3, 1)
            .describe("More ghosts between now and the delay, fading out"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 55, 10, 100, 5).suffix("%"));
    private final NumberSetting glow = add(new NumberSetting("Glow", 50, 0, 100, 5).suffix("%"));
    private final BoolSetting outline = add(new BoolSetting("Outline", true));
    private final BoolSetting path = add(new BoolSetting("Path", true)
            .describe("A thin line on the ground from the ghost to the target"));

    private static final long MAX_KEEP_MS = 1700L;
    private static Breadcrumbs instance;

    private record Snap(long at, EntityRenderState state, double x, double y, double z) {
    }

    private final Map<Integer, ArrayDeque<Snap>> history = new HashMap<>();
    private long lastFrame;

    public Breadcrumbs() {
        super("Breadcrumbs", "A ghost of the target where it was a moment ago");
        instance = this;
    }

    @Override
    public String getSuffix() {
        return String.format(java.util.Locale.ROOT, "%.1fs", delay.getFloat());
    }

    @Override
    protected void onDisable() {
        history.clear();
    }

    private List<LivingEntity> targets() {
        List<LivingEntity> out = new ArrayList<>(4);
        if (who.is("Target")) {
            Entity t = FxEvents.target(4000L);
            if (t == null) {
                t = AttackAura.currentTarget();
            }
            if (t instanceof LivingEntity l && l.isAlive() && l != mc.player) {
                out.add(l);
            }
            return out;
        }
        List<PlayerEntity> players = new ArrayList<>(mc.world.getPlayers());
        players.removeIf(p -> p == mc.player || p.isSpectator() || p.isInvisible()
                || p.squaredDistanceTo(mc.player) > 48 * 48);
        players.sort((a, b) -> Double.compare(a.squaredDistanceTo(mc.player), b.squaredDistanceTo(mc.player)));
        for (int i = 0; i < Math.min(4, players.size()); i++) {
            out.add(players.get(i));
        }
        return out;
    }

    /** Every frame (from the world pass): snapshot the targets, drop old ones, draw the ground path. */
    private final java.util.Set<Integer> aliveIds = new java.util.HashSet<>();
    private final double[] pathPts = new double[64 * 3];
    private net.minecraft.client.world.ClientWorld lastWorld;

    @Override
    public void renderFx(float tickDelta) {
        if (mc.world == null || mc.player == null) {
            history.clear();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            history.clear();
            lastWorld = mc.world;
        }
        long now = System.currentTimeMillis();
        // at most ~90 snapshots per second per target: enough for a smooth ghost, cheap on memory
        boolean take = now - lastFrame >= 11L;
        if (take) {
            lastFrame = now;
        }
        List<LivingEntity> list = targets();
        aliveIds.clear();
        for (LivingEntity e : list) {
            aliveIds.add(e.getId());
            ArrayDeque<Snap> q = history.computeIfAbsent(e.getId(), k -> new ArrayDeque<>());
            if (take) {
                try {
                    EntityRenderState s = mc.getEntityRenderDispatcher().getAndUpdateRenderState(e, tickDelta);
                    clean(s);
                    q.addLast(new Snap(now, s, ix(e, tickDelta), iy(e, tickDelta), iz(e, tickDelta)));
                } catch (RuntimeException ignored) {
                    // a renderer that cannot snapshot: no ghost for it
                }
            }
            while (!q.isEmpty() && now - q.peekFirst().at > MAX_KEEP_MS) {
                q.pollFirst();
            }
        }
        for (Iterator<Map.Entry<Integer, ArrayDeque<Snap>>> it = history.entrySet().iterator(); it.hasNext(); ) {
            Map.Entry<Integer, ArrayDeque<Snap>> e = it.next();
            if (!aliveIds.contains(e.getKey())) {
                // a lost target: its ghosts run out instead of vanishing
                ArrayDeque<Snap> q = e.getValue();
                while (!q.isEmpty() && now - q.peekFirst().at > MAX_KEEP_MS) {
                    q.pollFirst();
                }
                if (q.isEmpty()) {
                    it.remove();
                }
            }
        }
        if (path.isEnabled()) {
            long back = (long) (delay.getFloat() * 1000f);
            float a = opacity.getFloat() / 100f;
            for (ArrayDeque<Snap> q : history.values()) {
                drawPath(q, now, back, a);
            }
        }
    }

    private void drawPath(ArrayDeque<Snap> q, long now, long back, float a) {
        int n = 0;
        for (Snap s : q) {
            if (now - s.at <= back) {
                n++;
            }
        }
        if (n < 2) {
            return;
        }
        int step = (n + 63) / 64;
        int count = 0;
        int i = 0;
        for (Snap s : q) {
            if (now - s.at > back) {
                continue;
            }
            if (i++ % step != 0 || count * 3 >= pathPts.length) {
                continue;
            }
            pathPts[count * 3] = s.x;
            pathPts[count * 3 + 1] = s.y + 0.04;
            pathPts[count * 3 + 2] = s.z;
            count++;
        }
        if (count < 2) {
            return;
        }
        WorldFx.glow(0.3f);
        WorldFx.ribbon(true, WorldFx.GLOW, pathPts, count, 0.06f, t -> alpha(gradient(t * 0.5f), a * (0.15f + 0.6f * t)));
    }

    /** No name, no shadow, no fire, no red flash: just the body. */
    private static void clean(EntityRenderState s) {
        s.displayName = null;
        s.nameLabelPos = null;
        s.leashDatas = null;
        s.onFire = false;
        s.outlineColor = 0;
        if (s instanceof LivingEntityRenderState l) {
            l.hurt = false;
            l.deathTime = 0f;
            l.invisible = false;
            l.invisibleToPlayer = false;
        }
    }

    /** The ghosts this frame, from the world's entity pass (with the chams). */
    public static void afterEntities(WorldRenderState state, EntityRenderManager manager,
                                     OrderedRenderCommandQueueImpl queue, RenderDispatcher dispatcher,
                                     VertexConsumerProvider.Immediate immediate) {
        Breadcrumbs self = instance;
        if (self == null || !self.isEnabled() || self.history.isEmpty() || mc.world == null) {
            return;
        }
        long now = System.currentTimeMillis();
        long back = (long) (self.delay.getFloat() * 1000f);
        int n = self.echoes.getInt();
        float base = self.opacity.getFloat() / 100f;
        for (int k = n; k >= 1; k--) {
            long ago = back * k / n;
            float fade = n == 1 ? 1f : 0.45f + 0.55f * (k == n ? 1f : (float) k / n);
            List<EntityRenderState> ghosts = new ArrayList<>();
            for (ArrayDeque<Snap> q : self.history.values()) {
                Snap s = at(q, now - ago);
                if (s != null) {
                    s.state.x = s.x;
                    s.state.y = s.y;
                    s.state.z = s.z;
                    s.state.shadowPieces.clear();
                    ghosts.add(s.state);
                }
            }
            if (ghosts.isEmpty()) {
                continue;
            }
            int colour = k == n ? self.colorA() : self.gradient((float) k / n * 0.5f);
            float opacity = base * fade;
            EspModelRenderer.renderStates(state, manager, queue, dispatcher, immediate, ghosts,
                    new EspModelRenderer.Look() {
                        public boolean armour() {
                            return true;
                        }

                        public float opacity() {
                            return opacity;
                        }

                        public float tint() {
                            return 0.75f;
                        }

                        public float glow() {
                            return self.glow.getFloat() / 100f * fade;
                        }

                        public float outline() {
                            return self.outline.isEnabled() ? 1.5f : 0f;
                        }

                        public int colour() {
                            return colour;
                        }

                        public int mode() {
                            return 1;
                        }
                    });
        }
    }

    /** The snapshot closest to the time {@code t}, or null when there is none old enough. */
    private static Snap at(ArrayDeque<Snap> q, long t) {
        Snap best = null;
        for (Snap s : q) {
            if (s.at <= t) {
                best = s;
            } else {
                break;
            }
        }
        // only when the history really reaches back that far (a new target has no past yet)
        return best != null && t - best.at < 120L ? best : null;
    }
}
