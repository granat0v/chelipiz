package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

/**
 * A soft glow around the entities you choose, with the brightness falling off by distance so a far mob is a faint
 * shimmer and a near one a clear halo. The shape can be a steady orb, a pulsing ring or a floating halo that
 * always faces the camera.
 */
public final class EntityGlow extends VisualModule {
    private final ModeSetting shape = add(new ModeSetting("Shape", "Orb", "Orb", "Ring", "Halo")
            .describe("Orb: a solid glow. Ring: a soft ring. Halo: a flat disc that faces you"));
    private final ModeSetting target = add(new ModeSetting("Show", "Players", "Players", "Mobs", "Animals", "All")
            .describe("Which entities get the glow"));
    private final BoolSetting friends = add(new BoolSetting("Friends distinct", true)
            .describe("Friends get the friend colour instead of the module colour"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));
    private final NumberSetting radius = add(new NumberSetting("Radius", 1.1, 0.3, 3.0, 0.1).suffix("б"));
    private final NumberSetting range = add(new NumberSetting("Range", 60, 8, 200, 4).suffix("м"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 70, 10, 100, 5).suffix("%"));

    public EntityGlow() {
        super("EntityGlow", "A soft glow around the entities you pick, fading with distance");
    }

    @Override
    public String getSuffix() {
        return shape.get();
    }

    @Override
    public boolean fxActive() {
        return isEnabled() && mc.world != null && mc.player != null;
    }

    private boolean wanted(Entity e) {
        if (e == mc.player || e.isRemoved()) {
            return false;
        }
        if (e instanceof PlayerEntity) {
            return target.is("Players") || target.is("All");
        }
        if (isHostile(e)) {
            return target.is("Mobs") || target.is("All");
        }
        return target.is("Animals") || target.is("All");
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
        WorldFx.glow(glow.isEnabled() ? 1.1f : 0f);
        double range2 = range.getFloat() * range.getFloat();
        float a = opacity.getFloat() / 100f;
        for (Entity e : mc.world.getEntities()) {
            if (!wanted(e)) {
                continue;
            }
            double dx = e.getX() - mc.player.getX();
            double dz = e.getZ() - mc.player.getZ();
            double dy = e.getY() - (mc.player.getY() + mc.player.getStandingEyeHeight());
            double dist2 = dx * dx + dz * dz;
            if (dist2 > range2) {
                continue;
            }
            double dist = Math.sqrt(dist2 + dy * dy);
            final float falloff = (float) Math.pow(1f - Math.min(1f, dist / range.getFloat()), 2f);
            double y = e.getY() + e.getHeight() * 0.5;
            int c;
            if (friends.isEnabled() && aquamarine.aquamarine2.client.module.impl.Friends.protects(e)) {
                friendTint = aquamarine.aquamarine2.client.module.impl.Friends.colour();
                c = alpha(colorA(), a * falloff);
                friendTint = 0;
            } else {
                c = alpha(colorA(), a * falloff);
            }
            switch (shape.get()) {
                case "Ring" -> WorldFx.band(true, WorldFx.LENS_RING, e.getX(), y, e.getZ(),
                        (float) (radius.getFloat() * 0.7f), y, radius.getFloat(), 24,
                        t -> c, t -> alpha(colorB(), a * falloff * 0.5f));
                case "Halo" -> WorldFx.ground(true, WorldFx.DISC, e.getX(), y + 0.02, e.getZ(),
                        radius.getFloat() * 2f, (float) WorldFx.time(), c);
                default -> WorldFx.sphere3D(true, WorldFx.ORB, e.getX(), y, e.getZ(),
                        radius.getFloat(), 12, 8, new float[]{0.4f, 0.7f, 0.5f}, c);
            }
        }
    }
}
