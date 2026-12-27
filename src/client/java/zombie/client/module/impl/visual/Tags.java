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
 * Clean, minimalist name and item tags with zero visual clutter (no dots, lines or health bars):
 * <ul>
 *     <li><b>Zombie</b> - softly rounded smoked plate matching the client HUD, optional face, spacing-only
 *     layout ({@code Nick  20  3m}), and one clean translucent gear strip above;</li>
 *     <li><b>Nursultan</b> - razor-sharp flat rectangle ({@code r = 0}), pure text ({@code Nick  20  3m}),
 *     and floating gear icons above with no background boxes or borders.</li>
 * </ul>
 * External callers ({@code Trajectories}, {@code TagsLabelMixin}) share the static look helpers.
 */
public final class Tags extends VisualModule {
    private static final String ZOMBIE = "Zombie";
    private static final String NURS = "Nursultan";
    private static final String STEALTH = "Stealth";
    private static final String GLASS = "Liquid Glass";
    private static final String BLUR = "Blur";

    private int friendTint;

    private final ModeSetting style = add(new ModeSetting("Style", ZOMBIE, ZOMBIE, NURS)
            .describe("Zombie: softly rounded client plate. Nursultan: sharp flat minimalist rectangle"));
    private final ModeSetting material = add(new ModeSetting("Material", STEALTH, STEALTH, GLASS, BLUR)
            .describe("Stealth keeps tags quiet and flat; Liquid Glass refracts; Blur frosts"));
    private final MultiSetting targets = add(new MultiSetting("Targets",
            List.of("Players", "Self", "Mobs", "Items"), "Players", "Items")
            .describe("Who gets a tag. Self shows in third person (F5)"));
    private final MultiSetting shows = add(new MultiSetting("Shows",
            List.of("Prefix", "Head", "Health", "Armor", "Hands", "Offhand", "Totem pops", "Durability", "Distance", "Ping"),
            "Prefix", "Head", "Health", "Armor", "Hands", "Offhand", "Totem pops", "Durability")
            .describe("Elements displayed on player/mob tags"));
    private final NumberSetting heightOffset = add(new NumberSetting("Height", 0.22, -0.30, 1.50, 0.02).suffix(" bl")
            .describe("Vertical offset above players' heads (useful with hats, halos or tall skins)"));
    private final NumberSetting armorGap = add(new NumberSetting("Armor gap", 2.4, 0.5, 8.0, 0.5).suffix(" px")
            .describe("Spacing between the name tag and the armor/item row"));
    private final NumberSetting scale = add(new NumberSetting("Scale", 1.0, 0.5, 2.0, 0.05).suffix("x"));
    private final NumberSetting opacity = add(new NumberSetting("Background", 58, 0, 100, 1).suffix("%")
            .describe("Darkness of the tag plate"));
    private final NumberSetting range = add(new NumberSetting("Range", 128, 8, 256, 4).suffix(" m"));
    private final BoolSetting walls = add(new BoolSetting("Through walls", true)
            .describe("Off: hides tags blocked by terrain"));
    private final BoolSetting shadow = add(new BoolSetting("Shadow", false)
            .describe("Soft drop shadow under Zombie plates (always off for Nursultan)")
            .visibleWhen(() -> style.is(ZOMBIE)));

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
        long seen;
        long occludedAt;
        boolean occluded;
    }

    private record Entry(Entity entity, float x, float y, float depth, float k) {
    }

    public Tags() {
        super("Tags", "Minimalist player, mob and item tags", false);
        instance = this;
    }

    // ------------------------------------------------------------------ shared look API

    private static Tags look() {
        if (instance == null) {
            instance = ModuleManager.get(Tags.class);
        }
        return instance;
    }

    /** True when the rounded Zombie layout is active (false for sharp Nursultan). */
    public static boolean rounded() {
        Tags t = look();
        return t == null || t.style.is(ZOMBIE);
    }

    /** Corner radius matching the active style (strictly 0 for Nursultan). */
    public static float radius(float h, float k) {
        return rounded() ? Math.min(h * 0.34f, 4.8f * k) : 0f;
    }

    public static int textColor() {
        return Theme.DARK ? 0xFFF2F5F8 : 0xFF141820;
    }

    public static int dimColor() {
        return Theme.DARK ? 0xB8C2CFD9 : 0xB03C4654;
    }

    /** Shared minimalist tag plate drawn in the active style and material. */
    public static void plate(Canvas c, float x, float y, float w, float h, float k, int accent, float alpha) {
        Tags t = look();
        plateWithRadius(c, x, y, w, h, radius(h, k), k, accent, alpha, t, rounded());
    }

    private static void plateWithRadius(Canvas c, float x, float y, float w, float h, float r, float k,
                                        int accent, float alpha, Tags t, boolean isZombie) {
        Shape shape = Shape.rect(x, y, w, h, r);
        String mat = t == null ? STEALTH : t.material.get();
        float dark = t == null ? 0.58f : t.opacity.getFloat() / 100f;
        boolean darkTheme = Theme.DARK;
        c.pushAlpha(alpha);
        if (isZombie && t != null && t.shadow.isEnabled()) {
            c.shadow(shape, 5.5f * k,
                    Colors.withAlpha(0xFF000000, Math.round((darkTheme ? 52f : 24f) * Math.min(1f, 0.35f + dark))), true);
        }
        int baseRgb = darkTheme ? (isZombie ? 0x090C12 : 0x000000) : 0xF5F7FB;
        if (accent != 0) {
            baseRgb = Colors.lerp(baseRgb, accent & 0xFFFFFF, isZombie ? 0.16f : 0.24f);
        }
        if (GLASS.equals(mat)) {
            int tint = Colors.withAlpha(baseRgb, Math.round(255 * dark * (isZombie ? 0.62f : 0.72f)));
            float bevel = Math.min(h * 0.38f, Material.bevel() * 0.36f);
            c.glass(shape, tint, bevel, Material.refraction() * 0.42f,
                    Colors.withAlpha(Material.highlight(), Math.round(((Material.highlight() >>> 24) & 0xFF) * (isZombie ? 0.42f : 0.20f))));
        } else if (BLUR.equals(mat)) {
            c.backdrop(shape, Colors.withAlpha(baseRgb, Math.round(255 * dark)));
        } else if (isZombie) {
            c.backdrop(shape, Colors.withAlpha(baseRgb, Math.round(255 * Math.min(0.88f, dark * 0.92f))));
        } else {
            // Nursultan default: ultra-clean flat dark rectangle, no blur, no gradient, no border
            c.rect(x, y, w, h, 0f, Colors.withAlpha(baseRgb, Math.round(255 * Math.min(0.92f, dark * 0.96f))));
        }
        if (isZombie && accent != 0) {
            c.stroke(shape, 0.6f * Math.max(0.75f, k), Colors.withAlpha(accent | 0xFF000000, darkTheme ? 82 : 110));
        }
        c.popAlpha();
    }

    /** Calm, eye-friendly health colour (muted coral -> warm amber -> soft mint). */
    public static int healthColor(float f) {
        f = MathHelper.clamp(f, 0f, 1f);
        return f < 0.5f
                ? Colors.lerp(0xFFE56B6F, 0xFFE8BE68, f * 2f)
                : Colors.lerp(0xFFE8BE68, 0xFF72D69B, (f - 0.5f) * 2f);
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
        // Precompute plate boxes so deferred Render2D.item() icons never bleed over nearer tags
        occluders.clear();
        for (int i = 0; i < entries.size(); i++) {
            occluders.add(null);
        }
        for (int i = entries.size() - 1; i >= 0; i--) {
            Entry entry = entries.get(i);
            if (entry.entity instanceof ItemEntity item) {
                if (!item.getStack().isEmpty()) {
                    occluders.set(i, itemRect(item, entry));
                }
            } else if (entry.entity instanceof LivingEntity living) {
                occluders.set(i, nameRect(living, entry));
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
                    drawNameTag(c, living, entry, st, i);
                } finally {
                    friendTint = 0;
                }
            }
        }
        if (states.size() > 64) {
            states.values().removeIf(s -> now - s.seen > 3000L);
        }
    }

    /** True if the icon significantly overlaps any nearer tag plate (index > myIdx). */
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

    private static String fmtHp(float hp) {
        return hp >= 100f || Math.abs(hp - Math.round(hp)) < 0.05f
                ? String.valueOf(Math.round(hp))
                : String.format(Locale.ROOT, "%.1f", hp);
    }

    // ------------------------------------------------------------------ name tags

    private float[] nameRect(LivingEntity e, Entry at) {
        boolean isZombie = style.is(ZOMBIE);
        float k = at.k;
        float fs = (isZombie ? 7.9f : 7.5f) * k;
        float small = (isZombie ? 6.4f : 6.3f) * k;
        float h = (isZombie ? 14.5f : 12.6f) * k;
        float padX = (isZombie ? 5.2f : 4.4f) * k;
        float gap = (isZombie ? 4.8f : 4.4f) * k;
        float headS = 10.2f * k;
        boolean showHead = isZombie && shows.isEnabled("Head") && e instanceof PlayerEntity;
        boolean showHp = shows.isEnabled("Health");
        int pops = shows.isEnabled("Totem pops") && e instanceof PlayerEntity ? TotemPops.count(e) : 0;
        String dist = showDist(e) ? String.format(Locale.ROOT, "%.0fm", Math.sqrt(mc.player.squaredDistanceTo(e))) : null;
        String pingStr = pingText(e, pingOf(e));
        float totalHp = Math.max(0f, e.getHealth()) + Math.max(0f, e.getAbsorptionAmount());

        float w = padX * 2f + nameOf(e).width(fs);
        if (showHead) {
            w += headS + 4.0f * k - 1.4f * k;
        }
        if (showHp) {
            w += gap + Fonts.TEXT_BOLD.width(fmtHp(totalHp), fs);
        }
        if (pops > 0) {
            w += gap + (isZombie ? 9.0f * k + Fonts.TEXT_BOLD.width(String.valueOf(pops), small)
                    : Fonts.TEXT_BOLD.width("-" + pops, small));
        }
        if (dist != null) {
            w += gap + Fonts.TEXT.width(dist, small);
        }
        if (pingStr != null) {
            w += gap + Fonts.TEXT.width(pingStr, small);
        }
        return new float[]{at.x - w * 0.5f, at.y - h, w, h};
    }

    private void drawNameTag(Canvas c, LivingEntity e, Entry at, State st, int entryIdx) {
        boolean isZombie = style.is(ZOMBIE);
        float k = at.k;
        float a = st.alpha;
        StyledText name = nameOf(e);
        float rawHp = Math.max(0f, e.getHealth());
        float totalHp = rawHp + Math.max(0f, e.getAbsorptionAmount());
        float max = Math.max(1f, e.getMaxHealth());
        int hpCol = healthColor(rawHp / max);

        boolean showHead = isZombie && shows.isEnabled("Head") && e instanceof PlayerEntity;
        boolean showHp = shows.isEnabled("Health");
        int pops = shows.isEnabled("Totem pops") && e instanceof PlayerEntity ? TotemPops.count(e) : 0;
        String dist = showDist(e) ? String.format(Locale.ROOT, "%.0fm", Math.sqrt(mc.player.squaredDistanceTo(e))) : null;
        int ping = pingOf(e);
        String pingStr = pingText(e, ping);
        int accent = friendTint != 0 ? friendTint | 0xFF000000 : 0;

        float fs = (isZombie ? 7.9f : 7.5f) * k;
        float small = (isZombie ? 6.4f : 6.3f) * k;
        float h = (isZombie ? 14.5f : 12.6f) * k;
        float padX = (isZombie ? 5.2f : 4.4f) * k;
        float gap = (isZombie ? 4.8f : 4.4f) * k;
        float headS = 10.2f * k;
        String hpText = fmtHp(totalHp);
        float nameW = name.width(fs);

        float[] rect = occluders.get(entryIdx);
        float x = rect[0];
        float y = rect[1];
        float w = rect[2];
        boolean hasGear = hasGear(e);
        float upGuard = hasGear ? (16f + armorGap.getFloat()) * k : 0f;
        VanillaText.mute(HudManager.covers(x, y - upGuard, w, h + upGuard));

        // 1) Pure plate — no dots, no vertical lines, no HP bar
        plateWithRadius(c, x, y, w, h, radius(h, k), k, accent, a, this, isZombie);
        c.pushAlpha(a);
        float mid = y + h * 0.5f;
        float pen = x + padX;
        if (showHead) {
            pen -= 1.4f * k;
            drawFace(c, (PlayerEntity) e, pen, mid - headS * 0.5f, headS, 2.4f * k);
            pen += headS + 4.0f * k;
        }
        name.draw(c, pen, mid + 0.05f, fs, textColor(), false);
        pen += nameW;
        if (showHp) {
            pen += gap;
            c.text(Fonts.TEXT_BOLD, hpText, pen, mid + 0.05f, fs, hpCol);
            pen += Fonts.TEXT_BOLD.width(hpText, fs);
        }
        if (pops > 0) {
            pen += gap;
            if (isZombie) {
                if (!itemOccluded(entryIdx, pen, mid - 3.9f * k, 7.8f * k)) {
                    Render2D.item(TOTEM, pen, mid - 3.9f * k, 7.8f * k);
                }
                pen += 9.0f * k;
                String ps = String.valueOf(pops);
                c.text(Fonts.TEXT_BOLD, ps, pen, mid + 0.05f, small, 0xFFE6C57A);
                pen += Fonts.TEXT_BOLD.width(ps, small);
            } else {
                String ps = "-" + pops;
                c.text(Fonts.TEXT_BOLD, ps, pen, mid + 0.05f, small, 0xFFE6C57A);
                pen += Fonts.TEXT_BOLD.width(ps, small);
            }
        }
        if (dist != null) {
            pen += gap;
            c.text(Fonts.TEXT, dist, pen, mid + 0.05f, small, Colors.alpha(dimColor(), 0.85f));
            pen += Fonts.TEXT.width(dist, small);
        }
        if (pingStr != null) {
            pen += gap;
            int pCol = ping < 75 ? 0xFF72D69B : ping < 150 ? 0xFFE8BE68 : 0xFFE56B6F;
            c.text(Fonts.TEXT, pingStr, pen, mid + 0.05f, small, Colors.alpha(pCol, 0.88f));
        }
        c.popAlpha();

        // 2) Armor & hands above — clean icons with no boxes, no dots, no dividers
        if (hasGear) {
            drawGear(c, e, at.x, y - armorGap.getFloat() * k, k, isZombie, a, entryIdx);
        }
        VanillaText.mute(false);
    }

    private void drawGear(Canvas c, LivingEntity e, float cx, float bottom, float k, boolean isZombie, float a, int entryIdx) {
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
        float is = (isZombie ? 10.6f : 11.2f) * k;
        float step = is + (isZombie ? 2.0f : 1.8f) * k;
        float groupGap = (isZombie ? 3.5f : 3.2f) * k;
        float itemsW = totalItems * step - (isZombie ? 2.0f : 1.8f) * k + Math.max(0, groups - 1) * groupGap;
        float iy = bottom - is - (showDur ? 2.0f * k : 0f);
        float pen;

        if (isZombie) {
            float padX = 4.2f * k;
            float padY = 2.0f * k;
            float h = is + padY * 2f + (showDur ? 1.8f * k : 0f);
            float w = itemsW + padX * 2f;
            float gx = cx - w * 0.5f;
            float gy = bottom - h;
            plateWithRadius(c, gx, gy, w, h, Math.min(h * 0.34f, 4.4f * k), k * 0.8f, 0, a * 0.82f, this, true);
            iy = gy + padY;
            pen = gx + padX;
        } else {
            // Nursultan: pure floating items, zero background, zero borders, zero dots
            pen = cx - itemsW * 0.5f;
        }

        c.pushAlpha(a);
        boolean firstGroup = true;
        for (List<ItemStack> g : gearGroups) {
            if (g.isEmpty()) {
                continue;
            }
            if (!firstGroup) {
                pen += groupGap;
            }
            firstGroup = false;
            for (int i = 0; i < g.size(); i++) {
                drawItem(c, g.get(i), pen, iy, is, k, a, showDur, entryIdx);
                pen += step;
            }
        }
        c.popAlpha();
    }

    private void drawItem(Canvas c, ItemStack stack, float ix, float iy, float is,
                          float k, float a, boolean showDur, int entryIdx) {
        if (a > 0.45f && !itemOccluded(entryIdx, ix, iy, is)) {
            Render2D.item(stack, ix, iy, is);
        }
        if (stack.getCount() > 1) {
            String n = String.valueOf(stack.getCount());
            float cfs = 5.3f * k;
            float tx = ix + is + 0.5f * k;
            float ty = iy + is - 0.6f * k;
            c.textRight(Fonts.TEXT_BOLD, n, tx + 0.4f * k, ty + 0.4f * k, cfs, 0xCC000000);
            c.textRight(Fonts.TEXT_BOLD, n, tx, ty, cfs, 0xFFFFFFFF);
        }
        if (showDur && stack.isDamageable() && stack.getMaxDamage() > 0 && stack.getDamage() > 0) {
            float f = MathHelper.clamp(1f - (float) stack.getDamage() / stack.getMaxDamage(), 0f, 1f);
            float bw = is * 0.86f;
            float bx = ix + (is - bw) * 0.5f;
            float by = iy + is + 0.8f * k;
            float bh = 1.0f * k;
            c.rect(bx, by, bw, bh, 0f, 0x80000000);
            c.rect(bx, by, Math.max(bh, bw * f), bh, 0f, healthColor(f));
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
            c.rect(x, y, s, s, r, 0x35FFFFFF);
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
            PlayerListEntry entry = mc.getNetworkHandler() == null ? null : mc.getNetworkHandler().getPlayerListEntry(player.getUuid());
            SkinTextures skin = entry != null ? entry.getSkinTextures() : DefaultSkinHelper.getSkinTextures(player.getUuid());
            return mc.getTextureManager().getTexture(skin.body().texturePath()).getGlTextureView();
        } catch (RuntimeException e) {
            return null;
        }
    }

    // ------------------------------------------------------------------ item tags

    private float[] itemRect(ItemEntity item, Entry at) {
        boolean isZombie = style.is(ZOMBIE);
        ItemStack stack = item.getStack();
        float k = at.k * 0.9f;
        StyledText name = StyledText.of(stack.getFormattedName());
        String count = stack.getCount() > 1 ? "x" + stack.getCount() : null;
        float fs = (isZombie ? 7.4f : 7.0f) * k;
        float h = (isZombie ? 13.0f : 11.2f) * k;
        float pad = (isZombie ? 4.4f : 3.6f) * k;
        float is = isZombie ? 9.0f * k : 0f;
        float countW = count != null ? Fonts.TEXT_BOLD.width(count, 6.2f * k) + 3.5f * k : 0f;
        float w = pad * 2f + (isZombie ? is + 3.2f * k : 0f) + name.width(fs) + countW;
        return new float[]{at.x - w * 0.5f, at.y - h, w, h};
    }

    private void drawItemTag(Canvas c, ItemEntity item, Entry at, float a, int entryIdx) {
        boolean isZombie = style.is(ZOMBIE);
        ItemStack stack = item.getStack();
        if (stack.isEmpty()) {
            return;
        }
        float k = at.k * 0.9f;
        StyledText name = StyledText.of(stack.getFormattedName());
        String count = stack.getCount() > 1 ? "x" + stack.getCount() : null;
        float fs = (isZombie ? 7.4f : 7.0f) * k;
        float pad = (isZombie ? 4.4f : 3.6f) * k;
        float is = isZombie ? 9.0f * k : 0f;
        float[] rect = occluders.get(entryIdx);
        float x = rect[0];
        float y = rect[1];
        float w = rect[2];
        float h = rect[3];
        VanillaText.mute(HudManager.covers(x, y, w, h));
        plateWithRadius(c, x, y, w, h, radius(h, k), k, 0, a, this, isZombie);
        c.pushAlpha(a);
        float mid = y + h * 0.5f;
        float pen = x + pad;
        if (isZombie) {
            if (a > 0.5f && !itemOccluded(entryIdx, pen - 0.6f * k, mid - is * 0.5f, is)) {
                Render2D.item(stack, pen - 0.6f * k, mid - is * 0.5f, is);
            }
            pen += is + 3.2f * k - 0.6f * k;
        }
        name.draw(c, pen, mid + 0.05f, fs, textColor(), false);
        pen += name.width(fs);
        if (count != null) {
            c.text(Fonts.TEXT_BOLD, count, pen + 3.5f * k, mid + 0.05f, 6.2f * k, dimColor());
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
