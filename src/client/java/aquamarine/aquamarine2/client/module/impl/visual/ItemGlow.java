package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;

/**
 * A gentle glow around items on the ground, so a dropped item, a chest loot or a piece of equipment catches the
 * eye from a distance without shouting. The orb bobs gently above the item and a soft disc marks where it lies.
 */
public final class ItemGlow extends VisualModule {
    private final ModeSetting style = add(new ModeSetting("Style", "Orb", "Orb", "Beam", "Disc")
            .describe("Orb: a bobbing glow. Beam: a thin column up from the item. Disc: a flat marker on the ground"));
    private final BoolSetting glow = add(new BoolSetting("Glow", true));
    private final NumberSetting range = add(new NumberSetting("Range", 32, 4, 80, 4).suffix("м"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 70, 10, 100, 5).suffix("%"));

    public ItemGlow() {
        super("ItemGlow", "A soft glow around items on the ground so they stand out");
    }

    @Override
    public String getSuffix() {
        return style.get();
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.player == null) {
            return;
        }
        WorldFx.glow(glow.isEnabled() ? 1.1f : 0f);
        double range2 = range.get() * range.get();
        float a = opacity.getFloat() / 100f;
        double px = mc.player.getX();
        double pz = mc.player.getZ();
        for (Entity e : mc.world.getEntities()) {
            if (!(e instanceof ItemEntity item) || item.isRemoved()) {
                continue;
            }
            double dx = item.getX() - px;
            double dz = item.getZ() - pz;
            if (dx * dx + dz * dz > range2) {
                continue;
            }
            double dist = Math.sqrt(dx * dx + dz * dz);
            float falloff = (float) (1f - Math.min(1f, dist / range.get()));
            falloff = falloff * falloff;
            double y = item.getY() + 0.35f + 0.12f * (float) Math.sin(WorldFx.time() * 2f + item.getId());
            switch (style.get()) {
                case "Beam" -> WorldFx.streak(false, WorldFx.BEAM, item.getX(), item.getY(), item.getZ(),
                        item.getX(), y + 0.6f, item.getZ(), 0.05f, alpha(colorA(), a * falloff),
                        alpha(colorB(), a * falloff * 0.5f));
                case "Disc" -> WorldFx.ground(true, WorldFx.DISC, item.getX(), item.getY() - 0.02, item.getZ(),
                        0.9f, (float) WorldFx.time(), alpha(colorA(), a * falloff));
                default -> {
                    WorldFx.ground(true, WorldFx.DISC, item.getX(), item.getY() - 0.02, item.getZ(),
                            0.9f, (float) WorldFx.time(), alpha(colorB(), a * falloff * 0.3f));
                    WorldFx.sphere3D(true, WorldFx.ORB, item.getX(), y, item.getZ(), 0.22f, 10, 7,
                            new float[]{0.4f, 0.7f, 0.5f}, alpha(colorA(), a * falloff));
                }
            }
        }
    }
}
