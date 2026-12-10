package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

/**
 * A danger aura around hostile mobs: a stack of soft rings that breathe around the mob and pulse with its health,
 * so you can feel a threat nearby without reading the name. The rings rotate their colour and fade with distance.
 */
public final class MobAura extends VisualModule {
    private final ModeSetting style = add(new ModeSetting("Style", "Rings", "Rings", "Orbit", "Pulse")
            .describe("Rings: stacked rings around the mob. Orbit: two rings that circle it. Pulse: a single ring "
                    + "that breathes with the mob's health"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));
    private final NumberSetting range = add(new NumberSetting("Range", 40, 6, 120, 4).suffix("м"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 70, 10, 100, 5).suffix("%"));

    public MobAura() {
        super("MobAura", "A breathing danger aura around hostile mobs");
    }

    @Override
    public String getSuffix() {
        return style.get();
    }

    /** Cached tag of the hostile entity types. */
    private static final TagKey<net.minecraft.entity.EntityType<?>> HOSTILE =
            TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.ofVanilla("hostile"));

    private static boolean isHostile(Entity e) {
        if (!(e instanceof LivingEntity)) {
            return false;
        }
        return e.getType().isIn(HOSTILE);
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.player == null) {
            return;
        }
        WorldFx.glow(glow.isEnabled() ? 1.2f : 0f);
        double range2 = range.get() * range.get();
        float a = opacity.getFloat() / 100f;
        double px = mc.player.getX();
        double pz = mc.player.getZ();
        for (Entity e : mc.world.getEntities()) {
            if (e.isRemoved() || !isHostile(e) || e == mc.player) {
                continue;
            }
            double dx = e.getX() - px;
            double dz = e.getZ() - pz;
            if (dx * dx + dz * dz > range2) {
                continue;
            }
            double dist = Math.sqrt(dx * dx + dz * dz);
            final float falloff = (float) Math.pow(1f - Math.min(1f, dist / range.get()), 2f);
            double y = e.getY();
            double h = e.getHeight();
            float healthK = e instanceof net.minecraft.entity.LivingEntity le && le.getHealth() > 0f
                    ? (float) Math.min(1f, le.getHealth() / le.getMaxHealth()) : 1f;
            int c = alpha(colorA(), a * falloff);
            int cb = alpha(colorB(), a * falloff * 0.5f);
            switch (style.get()) {
                case "Orbit" -> {
                    float t = (float) WorldFx.time() * 1.4f;
                    for (int i = 0; i < 2; i++) {
                        float ang = t + i * (float) Math.PI;
                        double ox = e.getX() + Math.cos(ang) * h * 0.8;
                        double oz = e.getZ() + Math.sin(ang) * h * 0.8;
                        WorldFx.sphere3D(true, WorldFx.ORB, ox, y + h * 0.5, oz, 0.2f, 10, 7,
                                new float[]{0.4f, 0.7f, 0.5f}, c);
                    }
                }
                case "Pulse" -> {
                    float pulse = 1f + 0.18f * (float) Math.sin(WorldFx.time() * (2.4f + healthK * 2f));
                    WorldFx.band(true, WorldFx.LENS_RING, e.getX(), y + h * 0.5, e.getZ(),
                            (float) (h * 0.5 * pulse), y + h * 0.5, (float) (h * 0.7 * pulse), 28,
                            t -> c, t -> cb);
                }
                default -> {
                    // stacked rings at a few heights, breathing together
                    for (int i = 0; i < 3; i++) {
                        final int k = i;
                        double ry = y + h * (0.25 + i * 0.25);
                        float pulse = 1f + 0.1f * (float) Math.sin(WorldFx.time() * 2f + i);
                        float rr = (float) (h * (0.5 + i * 0.12) * pulse);
                        WorldFx.band(true, WorldFx.LENS_RING, e.getX(), ry, e.getZ(), rr * 0.8f, ry, rr, 24,
                                t -> alpha(gradient(t + k * 0.3f), a * falloff), t -> cb);
                    }
                }
            }
        }
    }
}
