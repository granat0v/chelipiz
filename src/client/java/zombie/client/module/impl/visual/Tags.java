package zombie.client.module.impl.visual;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import zombie.client.combat.TotemPops;
import zombie.client.hud.HudManager;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.Friends;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.fx.FxOverlay;
import zombie.client.render.fx.Render2D;
import zombie.client.render.text.VanillaText;
import zombie.client.render.world.WorldProjection;
import zombie.client.ui.Colors;
import zombie.client.ui.Material;
import zombie.client.ui.StyledText;
import zombie.client.ui.Theme;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Minimalist player, mob and item tags rewritten from scratch in two client-native looks:
 * <ul>
 *     <li><b>Card</b> — Stealth Matte smoked-glass pill matching TargetHud and the HUD dock: rounded face,
 *     name with prefix, clean HP readout, optional ping/distance/totem pops, slim HP bar underneath, and
 *     crisp individual square glass tiles for hands and armor above;</li>
 *     <li><b>Compact</b> — ultra-lightweight single-strip PvP pill with hairline bottom HP bar and a single
 *     unified gear row above so fights with many players stay completely readable.</li>
 * </ul>
 * Also exposes shared static plate helpers used by other markers (e.g. {@link Trajectories}).
 */
public final class Tags extends VisualModule {
    private static final String CARD = "Card";
    private static final String COMPACT = "Compact";
    private static final String STEALTH = "Stealth";
    private static final String GLASS = "Liquid Glass";
    private static final String BLUR = "Blur";

    private final ModeSetting style = add(new ModeSetting("Style", CARD, CARD, COMPACT)
            .describe("Card: Stealth Matte pill with individual gear tiles. Compact: ultra-clean single PvP strip"));
    private final ModeSetting material = add(new ModeSetting("Material", STEALTH, STEALTH, GLASS, BLUR)
            .describe("Stealth matches the HUD panels; Liquid Glass refracts; Blur frosts"));
    private final MultiSetting targets = add(new MultiSetting("Targets",
            List.of("Players", "Self", "Mobs", "Items"), "Players", "Items")
            .describe("Who gets a tag. Self shows in third person (F5)"));
    private final MultiSetting shows = add(new MultiSetting("Shows",
            List.of("Prefix", "Head", "Health", "Health bar", "Armor", "Hands", "Offhand", "Totem pops", "Durability", "Distance", "Ping"),
            "Prefix", "Head", "Health", "Health bar", "Armor", "Hands", "Offhand", "Totem pops", "Durability")
            .describe("Elements displayed on player/mob tags"));
    private final NumberSetting heightOffset = add(new NumberSetting("Height", 0.24, -0.30, 1.50, 0.02).suffix(" bl")
            .describe("Vertical offset above players' heads (useful with hats, halos or tall skins)"));
    private final NumberSetting armorGap = add(new NumberSetting("Armor gap", 2.8, 0.5, 8.0, 0.5).suffix(" px")
            .describe("Spacing between the name plate and the armor/item row"));
    private final NumberSetting scale = add(new NumberSetting("Scale", 1.0, 0.5, 2.0, 0.05).suffix("x"));
    private final NumberSetting opacity = add(new NumberSetting("Background", 62, 0, 100, 1).suffix("%")
            .describe("Darkness of the tag plate"));
    private final NumberSetting range = add(new NumberSetting("Range", 128, 8, 256, 4).suffix(" m"));
    private final BoolSetting walls = add(new BoolSetting("Through walls", true)
            .describe("Off: hides tags blocked by terrain"));
    private final BoolSetting shadow = add(new BoolSetting("Shadow", true));
    private final BoolSetting accentEdge = add(new BoolSetting("Accent edge", false)
            .describe("Subtle client-accent fade line along the bottom of Card tags")
            .visibleWhen(() -> style.is(CARD)));

    private static Tags instance;
    private static final ItemStack TOTEM = new ItemStack(Items.TOTEM_OF_UNDYING);
    private static final EquipmentSlot[] ARMOR = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    private final float[] screen = new float[3];
    private final List<Entry> entries = new ArrayList<>();
    private final Map<Integer, State> states = new HashMap<>();
    private final List<ItemStack> gearMain = new ArrayList<>(1);
    private final List<ItemStack> gearArmor = new ArrayList<>(4);
    private final List<ItemStack> gearOff = new ArrayList<>(1);
    private final List<List<ItemStack>> gearGroups = List.of(gearMain, gearArmor, gearOff);
    private final List<float[]> occluders = new ArrayList<>();
    private net.minecraft.client.world.ClientWorld lastWorld;
    private long lastFrame;

    private static final class State {
        float alpha;
        float health = -1f;
        long seen;
        long occludedAt;
        boolean occluded;
    }

    private record Entry(Entity entity, float x, float y, float depth, float k) {
    }

    public Tags() {
        super("Tags", "Minimalist player, mob and item tags in the client style", false);
        instance = this;
    }

    // ------------------------------------------------------------------ shared look API

    private static Tags look() {
        if (instance == null) {
            instance = ModuleManager.get(Tags.class);
        }
        return instance;
    }

    /** True when the rounded Card layout is active (used by Trajectories markers too). */
    public static boolean rounded() {
        Tags t = look();
        return t == null || t.style.is(CARD);
    }

    /** Corner radius matching the active look. */
    public static float radius(float h, float k) {
        return rounded() ? Math.min(h * 0.44f, 6.2f * k) : Math.min(h * 0.34f, 3.8f * k);
    }

    public static int textColor() {
        return Theme.DARK ? 0xFFF2F5F8 : 0xFF141820;
    }

    public static int dimColor() {
        return Theme.DARK ? 0xFFA7B0BE : 0xFF5A6474;
    }

    /** Shared glass / matte tag plate drawn in the active look and material. */
    public static void plate(Canvas c, float x, float y, float w, float h, float k, int accent, float alpha) {
        Tags t = look();
        float r = radius(h, k);
        plateWithRadius(c, x, y, w, h, r, k, accent, alpha, t);
    }

    private static void plateWithRadius(Canvas c, float x, float y, float w, float h, float r, float k,
                                        int accent, float alpha, Tags t) {
        Shape shape = Shape.rect(x, y, w, h, r);
        String mat = t == null ? STEALTH : t.material.get();
        float dark = t == null ? 0.62f : t.opacity.getFloat() / 100f;
        boolean darkTheme = Theme.DARK;
        c.pushAlpha(alpha);
        if (t == null || t.shadow.isEnabled()) {
            int sc = accent != 0 ? Colors.lerp(0xFF000000, accent | 0xFF000000, 0.28f) : 0xFF000000;
            c.shadow(shape, (rounded() ? 8.5f : 6.0f) * k,
                    Colors.withAlpha(sc, Math.round((darkTheme ? 86f : 38f) * Math.min(1f, 0.35f + dark))), true);
        }
        if (GLASS.equals(mat)) {
            int tint = Colors.withAlpha(darkTheme ? 0x090C12 : 0xF4F7FC, Math.round(255 * dark * 0.68f));
            float bevel = Math.min(h * 0.42f, Material.bevel() * 0.42f);
            c.glass(shape, tint, bevel, Material.refraction() * 0.48f,
                    Colors.withAlpha(Material.highlight(), Math.round(((Material.highlight() >>> 24) & 0xFF) * 0.72f)));
        } else if (BLUR.equals(mat)) {
            c.backdrop(shape, Colors.withAlpha(darkTheme ? 0x090D14 : 0xF4F7FB, Math.round(255 * dark)));
        } else {
            // Stealth Matte: quiet smoked blur + subtle top glass sheen matching HUD cards
            c.backdrop(shape, Colors.withAlpha(darkTheme ? 0x090D14 : 0xF5F7FB, Math.round(255 * Math.min(0.92f, dark * 0.96f))));
            c.gradientV(shape, darkTheme ? 0x10FFFFFF : 0x2EFFFFFF, 0x00000000);
        }
        int rim = accent != 0
                ? Colors.withAlpha(accent | 0xFF000000, darkTheme ? 105 : 130)
                : (darkTheme ? (rounded() ? 0x1FFFFFFF : 0x17FFFFFF) : 0x18000000);
        c.stroke(shape, 0.6f * Math.max(0.75f, k), rim);
        c.popAlpha();
    }

    /** Slightly brighter, airier glass tile for Card gear slots so dark netherite armor pops clearly. */
    private static void tilePlate(Canvas c, float x, float y, float w, float h, float r, float k, float alpha, Tags t) {
        Shape shape = Shape.rect(x, y, w, h, r);
        String mat = t == null ? STEALTH : t.material.get();
        float dark = t == null ? 0.62f : t.opacity.getFloat() / 100f;
        boolean darkTheme = Theme.DARK;
        c.pushAlpha(alpha);
        if (t == null || t.shadow.isEnabled()) {
            c.shadow(shape, 5.0f * k, Colors.withAlpha(0xFF000000, Math.round((darkTheme ? 58f : 26f) * Math.min(1f, 0.35f + dark))), true);
        }
        if (GLASS.equals(mat)) {
            int tint = Colors.withAlpha(darkTheme ? 0x161D28 : 0xF7F9FD, Math.round(255 * dark * 0.56f));
            float bevel = Math.min(h * 0.42f, Material.bevel() * 0.38f);
            c.glass(shape, tint, bevel, Material.refraction() * 0.42f,
                    Colors.withAlpha(Material.highlight(), Math.round(((Material.highlight() >>> 24) & 0xFF) * 0.78f)));
        } else if (BLUR.equals(mat)) {
            c.backdrop(shape, Colors.withAlpha(darkTheme ? 0x131924 : 0xF5F8FC, Math.round(255 * dark * 0.74f)));
        } else {
            c.backdrop(shape, Colors.withAlpha(darkTheme ? 0x141B26 : 0xF7F9FC, Math.round(255 * Math.min(0.76f, dark * 0.66f))));
            c.gradientV(shape, darkTheme ? 0x1CFFFFFF : 0x38FFFFFF, darkTheme ? 0x04FFFFFF : 0x00000000);
        }
        c.stroke(shape, 0.6f * Math.max(0.75f, k), darkTheme ? 0x2CFFFFFF : 0x22000000);
        c.popAlpha();
    }

    /** Crisp restrained health gradient: warm red -> amber -> calm client mint-green. */
    public static int healthColor(float f) {
        f = MathHelper.clamp(f, 0f, 1f);
        return f < 0.5f
                ? Colors.lerp(0xFFFF5E62, 0xFFFFC15A, f * 2f)
                : Colors.lerp(0xFFFFC15A, 0xFF5EE096, (f - 0.5f) * 2f);
    }

    /** True when this entity gets our custom tag (suppresses the vanilla label). */
    public static boolean handles(Entity e) {
        Tags t = instance;
        return t != null && t.isEnabled() && t.wants(e);
    }

    private boolean wants(Entity e) {
        if (e == null || e.isRemoved()) {
            return false;
        }
        if (e instanceof PlayerEntity p) {
            if (p == mc.player) {
                return targets.isEnabled("Self");
            }
            return targets.isEnabled("Players") && !p.isSpectator();
        }
        if (e instanceof ItemEntity) {
            return targets.isEnabled("Items");
        }
        return e instanceof LivingEntity && !(e instanceof ArmorStandEntity) && targets.isEnabled("Mobs");
    }

    // ------------------------------------------------------------------ frame

    @Override
    public boolean fxActive() {
        return false;
    }

    @Override
    public boolean overlayActive() {
        return isEnabled() && mc.world != null && mc.player != null;
    }

    @Override
    public void renderOverlay(float width, float height, float tickDelta) {
        if (mc.world == null || mc.player == null) {
            states.clear();
            entries.clear();
            lastWorld = null;
            return;
        }
        if (mc.world != lastWorld) {
            states.clear();
            lastWorld = mc.world;
        }
        long now = System.currentTimeMillis();
        float dt = lastFrame == 0L ? 0f : Math.min(0.1f, (now - lastFrame) / 1000f);
        lastFrame = now;
        Canvas c = Render2D.canvas();
        if (c == null) {
            return;
        }
        float focal = Math.abs(WorldProjection.projection().m11()) * height * 0.5f;
        double cx = WorldProjection.cameraX();
        double cy = WorldProjection.cameraY();
        double cz = WorldProjection.cameraZ();
        double maxSq = range.getFloat() * range.getFloat();
        float userScale = scale.getFloat();
        double userLift = heightOffset.get();

        entries.clear();
        for (Entity e : mc.world.getEntities()) {
            if (!wants(e)) {
                continue;
            }
            if (e == mc.player && mc.options.getPerspective().isFirstPerson()) {
                continue;
            }
            if (e.isInvisibleTo(mc.player) && !(e instanceof ItemEntity)) {
                continue;
            }
            double x = ix(e, tickDelta);
            double z = iz(e, tickDelta);
            double y;
            if (e instanceof ItemEntity) {
                y = iy(e, tickDelta) + 0.56;
            } else if (e instanceof PlayerEntity) {
                // Respect the user's Height slider (relative to player head + sneak + any halo/hat)
                y = iy(e, tickDelta) + e.getHeight() + (e.isSneaking() ? -0.10 : 0.0) + userLift + Halo.heightAbove(e);
            } else {
                y = iy(e, tickDelta) + e.getHeight() + 0.18 + Halo.heightAbove(e);
            }
            double dx = x - cx;
            double dy = y - cy;
            double dz = z - cz;
            double distSq = dx * dx + dy * dy + dz * dz;
            if (distSq > maxSq || (e instanceof ItemEntity && distSq > 48 * 48)) {
                continue;
            }
            State st = states.computeIfAbsent(e.getId(), id -> new State());
            st.seen = now;
            if (!walls.isEnabled()) {
                if (now - st.occludedAt > 100L) {
                    st.occludedAt = now;
                    HitResult hit = mc.world.raycast(new RaycastContext(new Vec3d(cx, cy, cz), new Vec3d(x, y, z),
                            RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, mc.player));
                    st.occluded = hit.getType() == HitResult.Type.BLOCK;
                }
            } else {
                st.occluded = false;
            }
            st.alpha += ((st.occluded ? 0f : 1f) - st.alpha) * Math.min(1f, dt * 12f);
            if (st.alpha < 0.02f) {
                continue;
            }
            if (!FxOverlay.toScreen(x, y, z, screen)) {
                continue;
            }
            if (screen[0] < -200f || screen[0] > width + 200f || screen[1] < -200f || screen[1] > height + 200f) {
                continue;
            }
            float block = focal / Math.max(0.1f, screen[2]);
            float k = MathHelper.clamp(block / 42f, 0.60f, 1.08f) * userScale;
            entries.add(new Entry(e, screen[0], screen[1], screen[2], k));
        }

        entries.sort((a, b) -> Float.compare(b.depth, a.depth));
        // Build closer-tag occlusion list so deferred Render2D.item() icons never bleed over nearer tags
        occluders.clear();
        for (int i = 0; i < entries.size(); i++) {
            occluders.add(null);
        }
        for (int i = entries.size() - 1; i >= 0; i--) {
            Entry entry = entries.get(i);
            State st = states.get(entry.entity.getId());
            if (entry.entity instanceof ItemEntity item) {
                ItemStack stack = item.getStack();
                if (!stack.isEmpty()) {
                    occluders.set(i, itemRect(item, entry));
                }
            } else if (entry.entity instanceof LivingEntity living) {
                occluders.set(i, nameRect(living, entry, st));
            }
        }
        for (int i = 0; i < entries.size(); i++) {
            Entry entry = entries.get(i);
            State st = states.get(entry.entity.getId());
            if (entry.entity instanceof ItemEntity item) {
                drawItemTag(c, item, entry, st.alpha, i);
            } else if (entry.entity instanceof LivingEntity living) {
                friendTint = Friends.colours(living, "Tags") ? Friends.colour() : 0;
                try {
                    drawNameTag(c, living, entry, st, dt, i);
                } finally {
                    friendTint = 0;
                }
            }
        }
        if (states.size() > 64) {
            states.values().removeIf(s -> now - s.seen > 3000L);
        }
    }

    /** True if the icon center or box significantly overlaps any nearer tag plate (index > myIdx). */
    private boolean itemOccluded(int myIdx, float ix, float iy, float is) {
        float cx = ix + is * 0.5f;
        float cy = iy + is * 0.5f;
        float pad = is * 0.28f;
        for (int j = myIdx + 1; j < occluders.size(); j++) {
            float[] r = occluders.get(j);
            if (r == null) {
                continue;
            }
            if (cx >= r[0] - pad && cx <= r[0] + r[2] + pad && cy >= r[1] - pad && cy <= r[1] + r[3] + pad) {
                return true;
            }
        }
        return false;
    }

    private float[] itemRect(ItemEntity item, Entry at) {
        boolean card = style.is(CARD);
        ItemStack stack = item.getStack();
        float k = at.k * 0.9f;
        StyledText name = StyledText.of(stack.getFormattedName());
        String count = stack.getCount() > 1 ? "x" + stack.getCount() : null;
        float fs = (card ? 7.6f : 7.2f) * k;
        float h = (card ? 14.5f : 12.5f) * k;
        float pad = (card ? 5.0f : 4.2f) * k;
        float is = card ? 9.5f * k : 0f;
        float countW = count != null ? Fonts.TEXT_BOLD.width(count, 6.4f * k) + 3.5f * k : 0f;
        float w = pad * 2f + (card ? is + 3.5f * k : 0f) + name.width(fs) + countW;
        return new float[]{at.x - w * 0.5f, at.y - h, w, h};
    }

    private boolean showDist(LivingEntity e) {
        return e != mc.player && shows.isEnabled("Distance");
    }

    private String pingText(LivingEntity e, int ping) {
        if (!shows.isEnabled("Ping") || e == mc.player) {
            return null;
        }
        if (ping > 0 || (ping == 0 && !mc.isInSingleplayer())) {
            return ping + "ms";
        }
        return null;
    }

    private float[] nameRect(LivingEntity e, Entry at, State st) {
        boolean card = style.is(CARD);
        float k = at.k;
        StyledText name = nameOf(e);
        float totalHp = Math.max(0f, e.getHealth()) + Math.max(0f, e.getAbsorptionAmount());
        boolean showHp = shows.isEnabled("Health");
        boolean showBar = shows.isEnabled("Health bar");
        boolean showHead = shows.isEnabled("Head") && e instanceof PlayerEntity && card;
        int pops = shows.isEnabled("Totem pops") && e instanceof PlayerEntity ? TotemPops.count(e) : 0;
        String dist = showDist(e) ? String.format(Locale.ROOT, "%.0fm", Math.sqrt(mc.player.squaredDistanceTo(e))) : null;
        String pingStr = pingText(e, pingOf(e));
        int accent = Friends.colours(e, "Tags") ? Friends.colour() : 0;

        float fs = (card ? 8.2f : 7.6f) * k;
        float small = (card ? 6.6f : 6.4f) * k;
        float h = (card ? 17.5f : 13.5f) * k;
        float padX = (card ? 6.5f : 5.0f) * k;
        float gap = (card ? 5.0f : 4.2f) * k;
        float headS = 11.5f * k;
        float hpW = showHp ? Fonts.TEXT_BOLD.width(fmtHp(totalHp), fs) + (card ? Fonts.TEXT.width(" HP", 5.4f * k) : 0f) : 0f;
        float sepW = card ? 1f * k : 2.5f * k;
        float popsW = pops > 0 ? (card ? 9.8f * k + Fonts.TEXT_BOLD.width(String.valueOf(pops), small)
                : Fonts.TEXT_BOLD.width("x" + pops, small)) : 0f;
        float w = padX * 2f + name.width(fs);
        if (accent != 0 && !card) {
            w += 4.5f * k;
        }
        if (showHead) {
            w += headS + gap - 2.0f * k;
        }
        if (showHp) {
            w += gap + sepW + gap * 0.65f + hpW;
        }
        if (pops > 0) {
            w += gap + popsW;
        }
        if (dist != null) {
            w += gap + Fonts.TEXT.width(dist, small);
        }
        if (pingStr != null) {
            w += gap + Fonts.TEXT.width(pingStr, small);
        }
        float extraBottom = card && showBar ? 3.5f * k : 0f;
        return new float[]{at.x - w * 0.5f, at.y - h, w, h + extraBottom};
    }

    // ------------------------------------------------------------------ name tags

    private StyledText nameOf(LivingEntity e) {
        if (shows.isEnabled("Prefix")) {
            return StyledText.of(e.getDisplayName());
        }
        Text name = e.getName();
        Team team = e.getScoreboardTeam();
        if (team != null && team.getColor() != null && team.getColor() != Formatting.RESET) {
            name = name.copy().formatted(team.getColor());
        }
        return StyledText.of(name);
    }

    private static int pingOf(LivingEntity e) {
        if (!(e instanceof PlayerEntity p) || mc.getNetworkHandler() == null) {
            return -1;
        }
        PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(p.getUuid());
        return entry == null ? -1 : entry.getLatency();
    }

    private static String fmtHp(float hp) {
        return hp >= 100f || Math.abs(hp - Math.round(hp)) < 0.05f
                ? String.valueOf(Math.round(hp))
                : String.format(Locale.ROOT, "%.1f", hp);
    }

    private void drawNameTag(Canvas c, LivingEntity e, Entry at, State st, float dt, int entryIdx) {
        boolean card = style.is(CARD);
        float k = at.k;
        float a = st.alpha;
        StyledText name = nameOf(e);
        float rawHp = Math.max(0f, e.getHealth());
        float abs = Math.max(0f, e.getAbsorptionAmount());
        float totalHp = rawHp + abs;
        float max = Math.max(1f, e.getMaxHealth());
        st.health = st.health < 0f ? totalHp : st.health + (totalHp - st.health) * Math.min(1f, dt * 11f);
        float frac = MathHelper.clamp(st.health / max, 0f, 1f);
        int hpCol = healthColor(rawHp / max);

        boolean showHp = shows.isEnabled("Health");
        boolean showBar = shows.isEnabled("Health bar");
        boolean showHead = shows.isEnabled("Head") && e instanceof PlayerEntity && card;
        int pops = shows.isEnabled("Totem pops") && e instanceof PlayerEntity ? TotemPops.count(e) : 0;
        String dist = showDist(e) ? String.format(Locale.ROOT, "%.0fm", Math.sqrt(mc.player.squaredDistanceTo(e))) : null;
        int ping = pingOf(e);
        String pingStr = pingText(e, ping);
        int accent = friendTint != 0 ? friendTint | 0xFF000000 : 0;

        float fs = (card ? 8.2f : 7.6f) * k;
        float small = (card ? 6.6f : 6.4f) * k;
        float h = (card ? 17.5f : 13.5f) * k;
        float padX = (card ? 6.5f : 5.0f) * k;
        float gap = (card ? 5.0f : 4.2f) * k;
        float headS = 11.5f * k;

        String hpText = fmtHp(totalHp);
        String unitTxt = " HP";
        float nameW = name.width(fs);
        float hpW = showHp ? Fonts.TEXT_BOLD.width(hpText, fs) + (card ? Fonts.TEXT.width(unitTxt, 5.4f * k) : 0f) : 0f;
        float absW = showHp && abs > 0.05f && !card ? 0f : 0f;
        float sepW = card ? 1f * k : 2.5f * k;
        float popsNumW = pops > 0 ? Fonts.TEXT_BOLD.width(String.valueOf(pops), small) : 0f;
        float popsW = pops > 0 ? (card ? 8.5f * k + 1.5f * k + popsNumW : Fonts.TEXT_BOLD.width("x" + pops, small)) : 0f;
        float distW = dist != null ? Fonts.TEXT.width(dist, small) : 0f;
        float pingW = pingStr != null ? Fonts.TEXT.width(pingStr, small) : 0f;

        float w = padX * 2f + nameW;
        if (accent != 0 && !card) {
            w += 4.5f * k;
        }
        if (showHead) {
            w += headS + gap - 2.0f * k;
        }
        if (showHp) {
            w += gap + sepW + gap * 0.65f + hpW + absW;
        }
        if (pops > 0) {
            w += gap + popsW;
        }
        if (dist != null) {
            w += gap + distW;
        }
        if (pingStr != null) {
            w += gap + pingW;
        }

        float x = at.x - w * 0.5f;
        float y = at.y - h;
        boolean hasGear = hasGear(e);
        float upGuard = hasGear ? (22f + armorGap.getFloat()) * k : 0f;
        VanillaText.mute(HudManager.covers(x, y - upGuard, w, h + upGuard));

        // 1) Main plate
        plate(c, x, y, w, h, k, accent, a);
        c.pushAlpha(a);
        float mid = y + h * 0.5f;

        if (card) {
            if (accentEdge.isEnabled()) {
                float r = radius(h, k);
                c.fadeLine(Shape.rect(x + r, y + h - 1.05f * k, Math.max(4f, w - r * 2f), 0.95f * k, 0.45f * k),
                        Colors.alpha(accent != 0 ? accent : Theme.accent, 0.72f));
            }
            float pen = x + padX;
            if (showHead) {
                pen -= 2.2f * k;
                drawFace(c, (PlayerEntity) e, pen, mid - headS * 0.5f, headS, 3.0f * k);
                if (accent != 0) {
                    c.stroke(Shape.rect(pen, mid - headS * 0.5f, headS, headS, 3.0f * k), 0.75f * k, accent);
                }
                pen += headS + gap;
            } else if (accent != 0) {
                c.circle(x + 3.0f * k, mid, 1.3f * k, accent);
            }
            name.draw(c, pen, mid + 0.05f, fs, textColor(), false);
            pen += nameW;
            if (showHp) {
                pen += gap;
                c.rect(pen, mid - 3.6f * k, 0.65f * k, 7.2f * k, 0.3f * k, Theme.DARK ? 0x26FFFFFF : 0x22000000);
                pen += sepW + gap * 0.65f;
                c.text(Fonts.TEXT_BOLD, hpText, pen, mid + 0.05f, fs, hpCol);
                float nw = Fonts.TEXT_BOLD.width(hpText, fs);
                pen += nw;
                c.text(Fonts.TEXT, unitTxt, pen, mid + 0.75f * k, 5.4f * k, Colors.alpha(dimColor(), 0.78f));
                pen += Fonts.TEXT.width(unitTxt, 5.4f * k);
            }
            if (pops > 0) {
                pen += gap;
                if (!itemOccluded(entryIdx, pen, mid - 4.2f * k, 8.4f * k)) {
                    Render2D.item(TOTEM, pen, mid - 4.2f * k, 8.4f * k);
                }
                pen += 9.8f * k;
                c.text(Fonts.TEXT_BOLD, String.valueOf(pops), pen, mid + 0.05f, small, 0xFFFFD36B);
                pen += popsNumW;
            }
            if (dist != null) {
                pen += gap;
                c.text(Fonts.TEXT, dist, pen, mid + 0.05f, small, Colors.alpha(dimColor(), 0.88f));
                pen += distW;
            }
            if (pingStr != null) {
                pen += gap;
                int pCol = ping < 75 ? 0xFF62E08A : ping < 150 ? 0xFFFFC15A : 0xFFFF5E62;
                c.text(Fonts.TEXT, pingStr, pen, mid + 0.05f, small, Colors.alpha(pCol, 0.90f));
            }
            if (showBar) {
                float bw = Math.max(20f * k, w - 12f * k);
                float bx = at.x - bw * 0.5f;
                float by = y + h + 1.5f * k;
                float bh = 1.6f * k;
                c.rect(bx, by, bw, bh, bh * 0.5f, Theme.DARK ? 0x7A090D14 : 0x26000000);
                if (frac > 0.005f) {
                    c.rect(bx, by, Math.max(bh, bw * frac), bh, bh * 0.5f, hpCol);
                }
            }
        } else {
            // Compact: ultra-clean single-row PvP strip
            float pen = x + padX;
            if (accent != 0) {
                c.circle(pen + 1.2f * k, mid, 1.3f * k, accent);
                pen += 4.5f * k;
            }
            name.draw(c, pen, mid + 0.05f, fs, textColor(), false);
            pen += nameW;
            if (showHp) {
                pen += gap;
                c.circle(pen + 0.6f * k, mid, 0.75f * k, Theme.DARK ? 0x38FFFFFF : 0x2E000000);
                pen += sepW + gap * 0.65f;
                c.text(Fonts.TEXT_BOLD, hpText, pen, mid + 0.05f, fs, hpCol);
                pen += hpW;
            }
            if (pops > 0) {
                pen += gap;
                c.text(Fonts.TEXT_BOLD, "x" + pops, pen, mid + 0.05f, small, 0xFFFFD36B);
                pen += popsW;
            }
            if (dist != null) {
                pen += gap;
                c.text(Fonts.TEXT, dist, pen, mid + 0.05f, small, Colors.alpha(dimColor(), 0.85f));
                pen += distW;
            }
            if (pingStr != null) {
                pen += gap;
                int pCol = ping < 75 ? 0xFF62E08A : ping < 150 ? 0xFFFFC15A : 0xFFFF5E62;
                c.text(Fonts.TEXT, pingStr, pen, mid + 0.05f, small, Colors.alpha(pCol, 0.90f));
            }
            if (showBar) {
                float r = radius(h, k);
                float bw = Math.max(8f, w - r * 1.4f);
                float bx = at.x - bw * 0.5f;
                float bh = 1.25f * k;
                float by = y + h - bh;
                c.rect(bx, by, bw, bh, bh * 0.5f, 0x50000000);
                if (frac > 0.005f) {
                    c.rect(bx, by, Math.max(bh, bw * frac), bh, bh * 0.5f, hpCol);
                }
            }
        }
        c.popAlpha();

        // 2) Armor & held items above the tag
        if (hasGear) {
            drawGear(c, e, at.x, y - armorGap.getFloat() * k, k, card, a, entryIdx);
        }
        VanillaText.mute(false);
    }

    /**
     * Renders main hand · armor · offhand cleanly above the plate:
     * Card uses discrete square Stealth Matte glass tiles (mirroring TargetHud), Compact uses one unified slim bar.
     */
    private void drawGear(Canvas c, LivingEntity e, float cx, float bottom, float k, boolean card, float a, int entryIdx) {
        gearMain.clear();
        gearArmor.clear();
        gearOff.clear();
        if (shows.isEnabled("Hands")) {
            addNonEmpty(gearMain, e.getMainHandStack());
        }
        if (shows.isEnabled("Armor")) {
            for (EquipmentSlot slot : ARMOR) {
                addNonEmpty(gearArmor, e.getEquippedStack(slot));
            }
        }
        if (shows.isEnabled("Offhand")) {
            addNonEmpty(gearOff, e.getOffHandStack());
        }

        int totalItems = 0;
        int groups = 0;
        for (List<ItemStack> g : gearGroups) {
            if (!g.isEmpty()) {
                totalItems += g.size();
                groups++;
            }
        }
        if (totalItems == 0) {
            return;
        }
        boolean showDur = shows.isEnabled("Durability");
        if (card) {
            float tile = 14.2f * k;
            float is = 10.6f * k;
            float innerGap = 1.6f * k;
            float groupGap = 4.2f * k;
            float tileR = Math.min(4.2f * k, tile * 0.30f);
            float totalW = totalItems * tile + Math.max(0, totalItems - groups) * innerGap
                    + Math.max(0, groups - 1) * groupGap;
            float gx = cx - totalW * 0.5f;
            float ty = bottom - tile;
            boolean firstGroup = true;
            for (List<ItemStack> g : gearGroups) {
                if (g.isEmpty()) {
                    continue;
                }
                if (!firstGroup) {
                    gx += groupGap;
                }
                firstGroup = false;
                for (int i = 0; i < g.size(); i++) {
                    ItemStack stack = g.get(i);
                    tilePlate(c, gx, ty, tile, tile, tileR, k * 0.72f, a * 0.96f, look());
                    c.pushAlpha(a);
                    float iy = ty + (tile - is) * 0.5f - (showDur && stack.isDamageable() ? 0.55f * k : 0f);
                    drawItem(c, stack, gx + (tile - is) * 0.5f, iy, is, tile, gx, ty, k, a, showDur, entryIdx);
                    c.popAlpha();
                    gx += tile + (i + 1 < g.size() ? innerGap : 0f);
                }
            }
        } else {
            // Compact: single clean floating glass strip with faint dot separators between groups
            float is = 11.0f * k;
            float step = is + 2.0f * k;
            float padX = 4.5f * k;
            float h = is + (showDur ? 4.4f : 3.2f) * k;
            float groupGap = 6.0f * k;
            float totalW = padX * 2f + totalItems * step - 2.0f * k + Math.max(0, groups - 1) * groupGap;
            float gx = cx - totalW * 0.5f;
            float ty = bottom - h;
            plateWithRadius(c, gx, ty, totalW, h, Math.min(4.0f * k, h * 0.35f), k * 0.78f, 0, a * 0.90f, look());
            float pen = gx + padX;
            float iy = ty + (h - is) * 0.5f - (showDur ? 0.5f * k : 0f);
            boolean firstGroup = true;
            c.pushAlpha(a);
            for (List<ItemStack> g : gearGroups) {
                if (g.isEmpty()) {
                    continue;
                }
                if (!firstGroup) {
                    c.circle(pen + groupGap * 0.5f - 1.0f * k, ty + h * 0.5f, 0.75f * k, Theme.DARK ? 0x3DFFFFFF : 0x33000000);
                    pen += groupGap;
                }
                firstGroup = false;
                for (int i = 0; i < g.size(); i++) {
                    ItemStack stack = g.get(i);
                    drawItem(c, stack, pen, iy, is, is + 1.4f * k, pen - 0.7f * k, ty, k, a, showDur, entryIdx);
                    pen += step;
                }
            }
            c.popAlpha();
        }
    }

    private void drawItem(Canvas c, ItemStack stack, float ix, float iy, float is, float cellW,
                          float cellX, float cellY, float k, float a, boolean showDur, int entryIdx) {
        if (a > 0.45f && !itemOccluded(entryIdx, ix, iy, is)) {
            Render2D.item(stack, ix, iy, is);
        }
        if (stack.getCount() > 1) {
            String n = String.valueOf(stack.getCount());
            float cfs = 5.4f * k;
            float tx = ix + is + 0.6f * k;
            float ty = iy + is - 0.7f * k;
            c.textRight(Fonts.TEXT_BOLD, n, tx + 0.45f * k, ty + 0.45f * k, cfs, 0xD8000000);
            c.textRight(Fonts.TEXT_BOLD, n, tx, ty, cfs, 0xFFFFFFFF);
        }
        if (showDur && stack.isDamageable() && stack.getMaxDamage() > 0 && stack.getDamage() > 0) {
            float f = MathHelper.clamp(1f - (float) stack.getDamage() / stack.getMaxDamage(), 0f, 1f);
            float bw = Math.max(4f * k, cellW * 0.68f);
            float bx = cellX + (cellW - bw) * 0.5f;
            float by = iy + is + 0.7f * k;
            float bh = 1.05f * k;
            c.rect(bx, by, bw, bh, bh * 0.5f, 0x80000000);
            c.rect(bx, by, Math.max(bh, bw * f), bh, bh * 0.5f, healthColor(f));
        }
    }

    private boolean hasGear(LivingEntity e) {
        if (shows.isEnabled("Hands") && !e.getMainHandStack().isEmpty()) {
            return true;
        }
        if (shows.isEnabled("Offhand") && !e.getOffHandStack().isEmpty()) {
            return true;
        }
        if (shows.isEnabled("Armor")) {
            for (EquipmentSlot slot : ARMOR) {
                if (!e.getEquippedStack(slot).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void addNonEmpty(List<ItemStack> gear, ItemStack stack) {
        if (stack != null && !stack.isEmpty()) {
            gear.add(stack);
        }
    }

    private static void drawFace(Canvas c, PlayerEntity player, float x, float y, float s, float r) {
        GpuTextureView view = skinView(player);
        if (view == null) {
            c.rect(x, y, s, s, r, 0x40FFFFFF);
            return;
        }
        Shape shape = Shape.rect(x, y, s, s, r);
        c.image(shape, view, 8f / 64f, 8f / 64f, 16f / 64f, 16f / 64f, 0xFFFFFFFF, true);
        c.image(shape, view, 40f / 64f, 8f / 64f, 48f / 64f, 16f / 64f, 0xFFFFFFFF, true);
        if (player.hurtTime > 0) {
            c.rect(x, y, s, s, r, Colors.withAlpha(0xFF3030, Math.round(110f * player.hurtTime / Math.max(1, player.maxHurtTime))));
        }
    }

    private static GpuTextureView skinView(PlayerEntity player) {
        try {
            SkinTextures skin;
            PlayerListEntry entry = mc.getNetworkHandler() == null ? null : mc.getNetworkHandler().getPlayerListEntry(player.getUuid());
            skin = entry != null ? entry.getSkinTextures() : DefaultSkinHelper.getSkinTextures(player.getUuid());
            return mc.getTextureManager().getTexture(skin.body().texturePath()).getGlTextureView();
        } catch (RuntimeException e) {
            return null;
        }
    }

    // ------------------------------------------------------------------ item tags

    private void drawItemTag(Canvas c, ItemEntity item, Entry at, float a, int entryIdx) {
        boolean card = style.is(CARD);
        ItemStack stack = item.getStack();
        if (stack.isEmpty()) {
            return;
        }
        float k = at.k * 0.9f;
        StyledText name = StyledText.of(stack.getFormattedName());
        String count = stack.getCount() > 1 ? "x" + stack.getCount() : null;
        float fs = (card ? 7.6f : 7.2f) * k;
        float h = (card ? 14.5f : 12.5f) * k;
        float pad = (card ? 5.0f : 4.2f) * k;
        float is = card ? 9.5f * k : 0f;
        float nameW = name.width(fs);
        float countW = count != null ? Fonts.TEXT_BOLD.width(count, 6.4f * k) + 3.5f * k : 0f;
        float w = pad * 2f + (card ? is + 3.5f * k : 0f) + nameW + countW;
        float x = at.x - w * 0.5f;
        float y = at.y - h;
        VanillaText.mute(HudManager.covers(x, y, w, h));
        plate(c, x, y, w, h, k, 0, a);
        c.pushAlpha(a);
        float mid = y + h * 0.5f;
        float pen = x + pad;
        if (card) {
            if (a > 0.5f && !itemOccluded(entryIdx, pen - 0.8f * k, mid - is * 0.5f, is)) {
                Render2D.item(stack, pen - 0.8f * k, mid - is * 0.5f, is);
            }
            pen += is + 3.5f * k - 0.8f * k;
        }
        name.draw(c, pen, mid + 0.05f, fs, textColor(), false);
        pen += nameW;
        if (count != null) {
            c.text(Fonts.TEXT_BOLD, count, pen + 3.5f * k, mid + 0.05f, 6.4f * k, dimColor());
        }
        c.popAlpha();
        VanillaText.mute(false);
    }

    @Override
    protected void onDisable() {
        states.clear();
        entries.clear();
    }
}
