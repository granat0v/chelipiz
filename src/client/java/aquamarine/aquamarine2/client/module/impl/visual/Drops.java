package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.fxutil.ColorUtil;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.fx.FxOverlay;
import aquamarine.aquamarine2.client.render.fx.Render2D;
import aquamarine.aquamarine2.client.render.fx.WorldFx;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.Box;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Drops: valuable items on the ground stand out — a soft glow, a pillar of light visible from afar, a ring on the
 * ground and a name tag, coloured by how valuable the item is for a fight:
 * <ul>
 *   <li>Legendary (gold): netherite, elytra, totems, enchanted golden apples, nether stars, maces, tridents.</li>
 *   <li>Epic (violet): diamond gear, golden apples, shulker boxes, enchanted books and gear, end crystals.</li>
 *   <li>Rare (blue): pearls, potions, emeralds, gold, experience bottles, fireworks.</li>
 * </ul>
 */
public final class Drops extends VisualModule {
    private final ModeSetting minimum = add(new ModeSetting("From", "Rare", "Rare", "Epic", "Legendary")
            .describe("The least valuable tier that is highlighted"));
    private final ModeSetting mode = add(new ModeSetting("Effect", "Aura", "Aura", "Beacon", "Orbit", "Halo")
            .describe("Aura: a soft glow with motes rising around the item. Beacon: a pillar of light seen from "
                    + "afar. Orbit: little comets circling it. Halo: a ring on the ground throwing sparks up"));
    private final MultiSetting extras = add(new MultiSetting("Extras", List.of("Label", "Particles", "Beam far away"),
            "Label", "Particles", "Beam far away")
            .describe("Beam far away: past 24 blocks every mode turns into a thin pillar, so items stay findable"));
    private final NumberSetting pillar = add(new NumberSetting("Pillar height", 7, 2, 24, 1).suffix(" bl")
            .visibleWhen(() -> mode.is("Beacon") || extras.has("Beam far away")));
    private final NumberSetting density = add(new NumberSetting("Particles amount", 60, 10, 100, 5).suffix("%")
            .visibleWhen(() -> extras.has("Particles")));
    private final NumberSetting range = add(new NumberSetting("Range", 64, 16, 160, 8).suffix(" bl"));
    private final NumberSetting opacity = add(new NumberSetting("Opacity", 85, 20, 100, 5).suffix("%"));

    public static final int RARE = 1;
    public static final int EPIC = 2;
    public static final int LEGENDARY = 3;
    private static final int[] COLOURS = {0, 0xFF4FB2FF, 0xFFB56BFF, 0xFFFFB13B};
    private static final String[] NAMES = {"", "Rare", "Epic", "Legendary"};

    private static final Set<Item> LEGENDARY_ITEMS = Set.of(Items.ELYTRA, Items.TOTEM_OF_UNDYING,
            Items.ENCHANTED_GOLDEN_APPLE, Items.NETHER_STAR, Items.BEACON, Items.DRAGON_EGG, Items.DRAGON_HEAD,
            Items.MACE, Items.HEAVY_CORE, Items.TRIDENT, Items.CONDUIT, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE);
    private static final Set<Item> EPIC_ITEMS = Set.of(Items.GOLDEN_APPLE, Items.ENCHANTED_BOOK, Items.END_CRYSTAL,
            Items.ENDER_CHEST, Items.RESPAWN_ANCHOR, Items.ANCIENT_DEBRIS, Items.DIAMOND, Items.DIAMOND_BLOCK,
            Items.SHULKER_SHELL, Items.WIND_CHARGE, Items.BREEZE_ROD);
    private static final Set<Item> RARE_ITEMS = Set.of(Items.ENDER_PEARL, Items.POTION, Items.SPLASH_POTION,
            Items.LINGERING_POTION, Items.EMERALD, Items.EMERALD_BLOCK, Items.GOLD_INGOT, Items.GOLD_BLOCK,
            Items.EXPERIENCE_BOTTLE, Items.FIREWORK_ROCKET, Items.GOLDEN_CARROT, Items.CHORUS_FRUIT, Items.OBSIDIAN,
            Items.TIPPED_ARROW, Items.SPECTRAL_ARROW, Items.COBWEB, Items.LAPIS_BLOCK, Items.ENDER_EYE);

    private record Drop(ItemEntity entity, int tier) {
    }

    private final List<Drop> drops = new ArrayList<>();
    private final float[] screen = new float[3];

    public Drops() {
        super("Drops", "Valuable items on the ground glow by rarity", false);
    }

    /** 0 for ordinary items, else {@link #RARE}, {@link #EPIC} or {@link #LEGENDARY}. */
    public static int tier(ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        Item item = stack.getItem();
        String id = Registries.ITEM.getId(item).getPath();
        if (LEGENDARY_ITEMS.contains(item) || id.startsWith("netherite_")) {
            return LEGENDARY;
        }
        if (EPIC_ITEMS.contains(item) || id.startsWith("diamond_") || id.endsWith("shulker_box")
                || stack.hasGlint() && stack.isDamageable()) {
            return EPIC;
        }
        if (RARE_ITEMS.contains(item) || stack.hasGlint() || id.startsWith("golden_") && stack.isDamageable()) {
            return RARE;
        }
        return 0;
    }

    @Override
    public String getSuffix() {
        return mode.get();
    }

    @Override
    public void renderFx(float tickDelta) {
        drops.clear();
        int min = minimum.index() + 1;
        double r = range.getFloat();
        Box area = mc.player.getBoundingBox().expand(r);
        for (ItemEntity e : mc.world.getEntitiesByClass(ItemEntity.class, area, e -> true)) {
            int tier = tier(e.getStack());
            if (tier >= min) {
                drops.add(new Drop(e, tier));
            }
        }
        if (drops.isEmpty()) {
            return;
        }
        float a = opacity.getFloat() / 100f;
        float t = WorldFx.time();
        boolean motes = extras.has("Particles");
        float amount = density.getFloat() / 100f;
        for (Drop d : drops) {
            ItemEntity e = d.entity;
            double x = ix(e, tickDelta);
            double y = iy(e, tickDelta);
            double z = iz(e, tickDelta);
            int c = COLOURS[d.tier];
            int light = ColorUtil.lerp(c, 0xFFFFFFFF, 0.45f);
            float seed = (e.getId() * 0.618034f) % 1f;
            double dist = WorldFx.distance(x, y, z);
            // close up the chosen effect; far away (optionally) a thin beam
            float near = (float) Math.max(0.0, Math.min(1.0, 1.0 - (dist - 20.0) / 8.0));
            float far = extras.has("Beam far away") ? 1f - near : 0f;
            WorldFx.param(1f, seed, 1f);
            if (far > 0.01f || mode.is("Beacon") && near > 0.01f) {
                float h = pillar.getFloat() * (0.7f + 0.15f * d.tier);
                float k = mode.is("Beacon") ? Math.max(near, far) : far;
                float wide = mode.is("Beacon") ? 0.34f + 0.06f * d.tier : 0.3f;
                WorldFx.glow(0.6f);
                // grows wider with distance so it stays a few pixels across
                float grow = (float) Math.max(1.0, dist / 24.0);
                WorldFx.streak(true, WorldFx.PILLAR, x, y - 0.05, z, x, y + h * grow, z, wide * grow,
                        alpha(c, 0.6f * a * k), alpha(c, 0.6f * a * k));
                if (mode.is("Beacon") && near > 0.01f) {
                    WorldFx.billboard(true, WorldFx.LENS, x, y + 0.25, z, 1.1f + 0.15f * d.tier, 0f,
                            alpha(c, 0.45f * a * near));
                    WorldFx.ground(true, WorldFx.LIGHT_POOL, x, y + 0.015, z, 1.6f, t * 0.2f,
                            alpha(c, 0.3f * a * near));
                    if (motes) {
                        rising(x, y, z, 0.18f, h * 0.8f, (int) (10 * amount) + 4, 0.55f, seed, t, c, a * near);
                    }
                }
            }
            if (near <= 0.01f) {
                continue;
            }
            WorldFx.glow(0.85f);
            switch (mode.get()) {
                case "Aura" -> {
                    float breathe = 0.9f + 0.1f * (float) Math.sin(t * 2.2f + seed * 6f);
                    WorldFx.billboard(true, WorldFx.LENS, x, y + 0.3, z, (1.4f + 0.3f * d.tier) * breathe, 0f,
                            alpha(c, 0.42f * a * near));
                    WorldFx.billboard(true, WorldFx.MOTE, x, y + 0.32, z, 0.55f, t * 0.4f + seed * 6f,
                            alpha(light, 0.8f * a * near));
                    if (motes) {
                        rising(x, y, z, 0.45f, 1.5f, (int) (14 * amount) + 4, 0.35f, seed, t, c, a * near);
                    }
                }
                case "Orbit" -> {
                    WorldFx.billboard(true, WorldFx.LENS, x, y + 0.3, z, 1.1f + 0.2f * d.tier, 0f,
                            alpha(c, 0.4f * a * near));
                    int orbs = d.tier + 1;
                    for (int k = 0; k < orbs; k++) {
                        orbit(x, y + 0.3, z, k, orbs, seed, t, c, light, a * near);
                    }
                    if (motes) {
                        rising(x, y, z, 0.6f, 1.0f, (int) (8 * amount) + 2, 0.3f, seed, t, c, a * near * 0.7f);
                    }
                }
                case "Halo" -> {
                    float ring = 1.05f + 0.06f * (float) Math.sin(t * 2.6f + seed * 6f);
                    WorldFx.ground(true, WorldFx.RING, x, y + 0.02, z, ring, t * 0.3f, alpha(c, 0.85f * a * near));
                    WorldFx.ground(true, WorldFx.LIGHT_POOL, x, y + 0.015, z, 2.1f, -t * 0.2f,
                            alpha(c, 0.3f * a * near));
                    WorldFx.billboard(true, WorldFx.LENS, x, y + 0.3, z, 0.9f, 0f, alpha(light, 0.4f * a * near));
                    if (motes) {
                        // sparks leave the ring and rise straight up
                        rising(x, y, z, 0.47f * ring, 1.3f, (int) (16 * amount) + 4, 0f, seed, t, c, a * near);
                    }
                }
                default -> {
                }
            }
        }
        WorldFx.resetParam();
    }

    /**
     * Motes rising around an item: stateless, every mote's height is a looping phase from the clock, so nothing has
     * to be stored per item. {@code swirl} turns the path into a slow spiral.
     */
    private void rising(double x, double y, double z, float radius, float height, int count, float swirl,
                        float seed, float t, int c, float a) {
        for (int k = 0; k < count; k++) {
            float h1 = hash(k * 12.9898f + seed * 78.233f);
            float h2 = hash(k * 39.346f + seed * 11.135f);
            float speed = 0.28f + 0.22f * h2;
            float ph = (t * speed + h1) % 1f;
            double ang = h2 * Math.PI * 2.0 + ph * swirl * Math.PI * 2.0 + t * swirl * 0.5;
            double r = radius * (0.55 + 0.45 * h1) * (1.0 - ph * 0.35);
            float life = (float) Math.sin(Math.PI * ph);
            float alpha = life * life * a;
            if (alpha < 0.02f) {
                continue;
            }
            WorldFx.param(1f, h1, 1f);
            WorldFx.billboard(true, WorldFx.MOTE, x + Math.cos(ang) * r, y + 0.08 + ph * height,
                    z + Math.sin(ang) * r, 0.16f + 0.1f * h2, ph * 3f,
                    alpha(ColorUtil.lerp(c, 0xFFFFFFFF, h2 * 0.4f), alpha));
        }
    }

    private final double[] orbitLine = new double[16 * 3];

    /** One little comet circling the item on a tilted orbit, its tail sampled from the same orbit back in time. */
    private void orbit(double x, double y, double z, int k, int count, float seed, float t, int c, int light, float a) {
        double tilt = 0.35 + 0.25 * k;
        double base = k * Math.PI * 2.0 / count + seed * 6.0;
        int n = orbitLine.length / 3;
        for (int i = 0; i < n; i++) {
            double ang = base + (t - (n - 1 - i) * 0.035) * (2.2 + 0.3 * k);
            double cx = Math.cos(ang) * 0.55;
            double cz = Math.sin(ang) * 0.55;
            orbitLine[i * 3] = x + cx;
            orbitLine[i * 3 + 1] = y + Math.sin(ang + k) * tilt * 0.45;
            orbitLine[i * 3 + 2] = z + cz;
        }
        WorldFx.ribbon(true, WorldFx.TRAIL, orbitLine, n, 0.1f, u -> alpha(c, a * 0.9f * u));
        int h = (n - 1) * 3;
        WorldFx.billboard(true, WorldFx.LENS, orbitLine[h], orbitLine[h + 1], orbitLine[h + 2], 0.38f, 0f,
                alpha(light, a));
    }

    private static float hash(float v) {
        double s = Math.sin(v) * 43758.5453;
        return (float) (s - Math.floor(s));
    }

    @Override
    public boolean overlayActive() {
        return isEnabled() && extras.has("Label") && !drops.isEmpty();
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
        float a = opacity.getFloat() / 100f;
        for (Drop d : drops) {
            ItemEntity e = d.entity;
            if (e.isRemoved()) {
                continue;
            }
            if (!FxOverlay.toScreen(ix(e, tickDelta), iy(e, tickDelta) + 0.85, iz(e, tickDelta), screen)) {
                continue;
            }
            float dist = screen[2];
            if (dist > 32f) {
                continue;
            }
            float k = Math.max(0.65f, Math.min(1f, 10f / Math.max(1f, dist)));
            ItemStack stack = e.getStack();
            String name = stack.getName().getString() + (stack.getCount() > 1 ? " ×" + stack.getCount() : "");
            int c = COLOURS[d.tier];
            float fs = 9.5f * k;
            float small = 7.5f * k;
            float pad = 5f * k;
            float icon = 13f * k;
            float tw = Math.max(Render2D.textWidth(name, Fonts.TEXT_BOLD, fs),
                    Render2D.textWidth(aquamarine.aquamarine2.client.i18n.Lang.t(NAMES[d.tier]), Fonts.TEXT, small));
            float w = pad * 3f + icon + tw;
            float h = Math.max(icon, fs + small + 2f * k) + pad * 2f;
            float bx = screen[0] - w / 2f;
            float by = screen[1] - h;
            float fade = Math.min(1f, (32f - dist) / 6f) * a;
            float radius = Math.min(h / 2f, 8f * k);
            Render2D.shadow(bx, by, w, h, radius, 9f * k, 0f, ColorUtil.withAlpha(c, 0.22f * fade));
            Render2D.roundRect(bx, by, w, h, radius, ColorUtil.withAlpha(0xFF0C1116, 0.85f * fade));
            Render2D.roundRectStroke(bx, by, w, h, radius, 0.7f, ColorUtil.withAlpha(c, 0.45f * fade));
            Render2D.item(stack, bx + pad, by + (h - icon) / 2f, icon);
            float tx = bx + pad * 2f + icon;
            float ty = by + h / 2f;
            Render2D.text(name, tx, ty - small / 2f - 0.5f * k, Fonts.TEXT_BOLD, fs,
                    ColorUtil.withAlpha(0xFFFFFFFF, fade), Render2D.LEFT);
            Render2D.text(aquamarine.aquamarine2.client.i18n.Lang.t(NAMES[d.tier]), tx, ty + fs / 2f + 0.5f * k, Fonts.TEXT, small, ColorUtil.withAlpha(c, fade),
                    Render2D.LEFT);
        }
    }

    @Override
    protected void onDisable() {
        drops.clear();
    }
}
