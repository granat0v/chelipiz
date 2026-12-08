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
    private final MultiSetting styles = add(new MultiSetting("Style", List.of("Glow", "Pillar", "Ring", "Name"),
            "Glow", "Pillar", "Name"));
    private final NumberSetting pillar = add(new NumberSetting("Pillar height", 6, 2, 24, 1).suffix(" bl")
            .visibleWhen(() -> styles.has("Pillar")));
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
        return minimum.get();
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
        WorldFx.glow(0.8f);
        for (Drop d : drops) {
            ItemEntity e = d.entity;
            double x = ix(e, tickDelta);
            double y = iy(e, tickDelta);
            double z = iz(e, tickDelta);
            int c = COLOURS[d.tier];
            float pulse = 0.85f + 0.15f * (float) Math.sin(t * 2.4f + e.getId());
            double dist = WorldFx.distance(x, y, z);
            // nearby items glow, far ones are mostly the pillar
            float near = (float) Math.max(0.0, Math.min(1.0, 1.0 - (dist - 8.0) / 40.0));
            if (styles.has("Glow")) {
                float size = 0.9f + 0.25f * d.tier;
                WorldFx.billboard(true, WorldFx.GLOW, x, y + 0.3, z, size, 0f, alpha(c, 0.55f * a * pulse * near));
                WorldFx.billboard(true, WorldFx.SPARKLE, x, y + 0.35, z, 0.5f, t * 0.6f + e.getId(),
                        alpha(ColorUtil.lerp(c, 0xFFFFFFFF, 0.4f), 0.7f * a * near));
            }
            if (styles.has("Pillar")) {
                float h = pillar.getFloat() * (0.6f + 0.2f * d.tier);
                float far = (float) Math.min(1.0, 0.45 + dist / 40.0);
                WorldFx.streak(true, WorldFx.BEAM, x, y, z, x, y + h, z, 0.22f + 0.06f * d.tier,
                        alpha(c, 0.75f * a * far), alpha(c, 0f));
                // the wide haze fades in above the ground, so the ground does not cut it with a hard line
                WorldFx.streak(true, WorldFx.STRIP, x, y - 0.1, z, x, y + 0.7, z, 0.9f, alpha(c, 0f),
                        alpha(c, 0.12f * a * far));
                WorldFx.streak(true, WorldFx.STRIP, x, y + 0.7, z, x, y + h * 0.7, z, 0.9f,
                        alpha(c, 0.12f * a * far), alpha(c, 0f));
            }
            if (styles.has("Ring")) {
                float ring = 0.9f + 0.15f * (float) Math.sin(t * 3f + e.getId());
                WorldFx.ground(true, WorldFx.RING, x, y + 0.02, z, ring, t, alpha(c, 0.8f * a * near));
                WorldFx.ground(true, WorldFx.LIGHT_POOL, x, y + 0.015, z, 1.8f, 0f, alpha(c, 0.25f * a * near));
            }
        }
    }

    @Override
    public boolean overlayActive() {
        return isEnabled() && styles.has("Name") && !drops.isEmpty();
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
