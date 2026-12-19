package aquamarine.aquamarine2.client.module.impl.visual;

import aquamarine.aquamarine2.client.combat.TotemPops;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.render.text.VanillaText;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.Friends;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.render.fx.FxOverlay;
import aquamarine.aquamarine2.client.render.fx.Render2D;
import aquamarine.aquamarine2.client.render.world.WorldProjection;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Material;
import aquamarine.aquamarine2.client.ui.StyledText;
import aquamarine.aquamarine2.client.ui.Theme;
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Name and item tags drawn by the client renderer, in two looks:
 * <ul>
 *     <li><b>Aquamarine</b> - rounded capsules: the face, the name with its prefix, health, totem pops, a capsule
 *     of the gear above and a slim health line below;</li>
 *     <li><b>Nursultan</b> - the classic rectangular plate: name, health in brackets, gear above and a health strip
 *     along the bottom edge.</li>
 * </ul>
 * Both come in liquid glass or blur. Tags are anchored to the interpolated position of the entity and sized from
 * the real projection (the zoom FOV included), so they stay glued to the body while zooming instead of drifting.
 * Names keep every colour, decoration, symbol and resource-pack glyph a server sends (see {@link StyledText}).
 * <p>
 * The static part ({@link #plate}, {@link #textColor()}...) is the shared tag look: every marker of the client
 * (Trajectories landing tags...) uses it, so all tags look alike.
 */
public final class Tags extends VisualModule {
    private static final String AQUA = "Aquamarine";
    private static final String NURS = "Nursultan";
    private static final String GLASS = "Liquid Glass";
    private static final String BLUR = "Blur";

    private final ModeSetting style = add(new ModeSetting("Style", AQUA, AQUA, NURS)
            .describe("Aquamarine: rounded capsules. Nursultan: classic rectangular plates"));
    private final ModeSetting material = add(new ModeSetting("Material", GLASS, GLASS, BLUR)
            .describe("Liquid glass refracts what is behind the tag, blur frosts it"));
    private final MultiSetting targets = add(new MultiSetting("Targets",
            List.of("Players", "Self", "Mobs", "Items"), "Players", "Items")
            .describe("Who gets a tag. Self shows only in third person"));
    private final MultiSetting shows = add(new MultiSetting("Shows",
            List.of("Prefix", "Head", "Health", "Health bar", "Armor", "Hands", "Offhand", "Totem pops", "Durability", "Distance"),
            "Prefix", "Head", "Health", "Health bar", "Armor", "Hands", "Offhand", "Totem pops", "Durability")
            .describe("What a name tag holds"));
    private final NumberSetting scale = add(new NumberSetting("Scale", 1.0, 0.5, 2.0, 0.05).suffix("x"));
    private final NumberSetting opacity = add(new NumberSetting("Background", 62, 0, 100, 1).suffix("%")
            .describe("Darkness of the tag background"));
    private final NumberSetting range = add(new NumberSetting("Range", 128, 8, 256, 4).suffix(" m"));
    private final BoolSetting walls = add(new BoolSetting("Through walls", true)
            .describe("Off: tags behind blocks are hidden"));
    private final BoolSetting shadow = add(new BoolSetting("Shadow", true));
    private final BoolSetting accentEdge = add(new BoolSetting("Accent edge", false)
            .describe("A thin line of the client colours along the tag")
            .visibleWhen(() -> style.is(AQUA)));

    private static Tags instance;
    private static final ItemStack TOTEM = new ItemStack(Items.TOTEM_OF_UNDYING);
    private static final EquipmentSlot[] ARMOR = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    private final float[] screen = new float[3];
    private final List<Entry> entries = new ArrayList<>();
    private final Map<Integer, State> states = new HashMap<>();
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
        super("Tags", "Name and item tags in the client style", false);
        instance = this;
    }

    // ------------------------------------------------------------------ shared look

    /** The tag module, or null before the modules are built. */
    private static Tags look() {
        if (instance == null) {
            instance = ModuleManager.get(Tags.class);
        }
        return instance;
    }

    /** Whether tags use the rounded Aquamarine look (the default when the module is missing). */
    public static boolean rounded() {
        Tags t = look();
        return t == null || t.style.is(AQUA);
    }

    /** Corner radius of a tag of height {@code h}. */
    public static float radius(float h, float k) {
        return rounded() ? Math.min(h * 0.5f, 9f * k) : 1.5f * k;
    }

    public static int textColor() {
        return 0xFFF2F4F8;
    }

    public static int dimColor() {
        return 0xFFA9B0BC;
    }

    /**
     * The tag background in the selected look and material: a soft shadow, the glass or frosted surface, a hairline
     * rim. {@code accent} (0 for none) tints the shadow.
     */
    public static void plate(Canvas c, float x, float y, float w, float h, float k, int accent, float alpha) {
        Tags t = look();
        Shape shape = Shape.rect(x, y, w, h, radius(h, k));
        boolean glass = t == null || t.material.is(GLASS);
        float dark = t == null ? 0.62f : t.opacity.getFloat() / 100f;
        c.pushAlpha(alpha);
        if (t == null || t.shadow.isEnabled()) {
            int sc = accent != 0 ? Colors.lerp(0xFF000000, accent | 0xFF000000, 0.25f) : 0xFF000000;
            c.shadow(shape, 9f * k, Colors.withAlpha(sc, Math.round(90 * Math.min(1f, 0.35f + dark))), true);
        }
        if (glass) {
            int tint = Colors.withAlpha(0x0A0D13, Math.round(255 * dark * 0.7f));
            float bevel = Math.min(h * 0.42f, Material.bevel() * 0.45f);
            c.glass(shape, tint, bevel, Material.refraction() * 0.5f, Colors.withAlpha(Material.highlight(), 
                    Math.round(((Material.highlight() >>> 24) & 0xFF) * 0.8f)));
        } else {
            c.backdrop(shape, Colors.withAlpha(0x0A0D13, Math.round(255 * dark)));
        }
        c.stroke(shape, 0.6f * Math.max(0.8f, k), rounded() ? 0x1EFFFFFF : 0x14FFFFFF);
        c.popAlpha();
    }

    /** Health colour: red, through amber, to green. */
    public static int healthColor(float f) {
        f = MathHelper.clamp(f, 0f, 1f);
        return f < 0.5f ? Colors.lerp(0xFFFF5D5D, 0xFFFFC14D, f * 2f) : Colors.lerp(0xFFFFC14D, 0xFF62E08A, (f - 0.5f) * 2f);
    }

    /** True when this entity gets our tag (its vanilla name label is hidden then). */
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
        // pixels per block at depth 1: from the projection actually used this frame, so the zoom FOV is included
        float focal = Math.abs(WorldProjection.projection().m11()) * height * 0.5f;
        double cx = WorldProjection.cameraX();
        double cy = WorldProjection.cameraY();
        double cz = WorldProjection.cameraZ();
        double maxSq = range.getFloat() * range.getFloat();
        float userScale = scale.getFloat();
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
            double y = iy(e, tickDelta) + (e instanceof ItemEntity ? 0.62 : e.getHeight() + (e.isSneaking() ? 0.05 : 0.18));
            if (!(e instanceof ItemEntity)) {
                // above a halo, crown or hat of the Halo module, not through it
                y += Halo.heightAbove(e);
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
            float target = st.occluded ? 0f : 1f;
            st.alpha += (target - st.alpha) * Math.min(1f, dt * 12f);
            if (st.alpha < 0.02f) {
                continue;
            }
            if (!FxOverlay.toScreen(x, y, z, screen)) {
                continue;
            }
            if (screen[0] < -200f || screen[0] > width + 200f || screen[1] < -200f || screen[1] > height + 200f) {
                continue;
            }
            // one block on screen at that depth; the tag grows and shrinks with the body, within readable limits
            float block = focal / Math.max(0.1f, screen[2]);
            float k = MathHelper.clamp(block / 40f, 0.62f, 1.12f) * userScale;
            entries.add(new Entry(e, screen[0], screen[1], screen[2], k));
        }
        // far tags first, so the near ones lie on top
        entries.sort((a, b) -> Float.compare(b.depth, a.depth));
        for (Entry entry : entries) {
            State st = states.get(entry.entity.getId());
            if (entry.entity instanceof ItemEntity item) {
                drawItemTag(c, item, entry, st.alpha);
            } else if (entry.entity instanceof LivingEntity living) {
                friendTint = Friends.colours(living, "Tags") ? Friends.colour() : 0;
                try {
                    drawNameTag(c, living, entry, st, dt);
                } finally {
                    friendTint = 0;
                }
            }
        }
        if (states.size() > 64) {
            states.values().removeIf(s -> now - s.seen > 3000L);
        }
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

    private void drawNameTag(Canvas c, LivingEntity e, Entry at, State st, float dt) {
        boolean aqua = style.is(AQUA);
        float k = at.k;
        float a = st.alpha;
        StyledText name = nameOf(e);
        float hp = e.getHealth() + e.getAbsorptionAmount();
        float max = Math.max(1f, e.getMaxHealth());
        st.health = st.health < 0f ? hp : st.health + (hp - st.health) * Math.min(1f, dt * 10f);
        float frac = MathHelper.clamp(st.health / max, 0f, 1f);
        boolean showHp = shows.isEnabled("Health");
        String hpText = hp >= 100f || Math.abs(hp - Math.round(hp)) < 0.05f
                ? String.valueOf(Math.round(hp)) : String.format(Locale.ROOT, "%.1f", hp);
        int pops = shows.isEnabled("Totem pops") && e instanceof PlayerEntity ? TotemPops.count(e) : 0;
        String dist = shows.isEnabled("Distance") ? String.format(Locale.ROOT, "%.0fm", Math.sqrt(mc.player.squaredDistanceTo(e))) : null;
        boolean head = shows.isEnabled("Head") && e instanceof PlayerEntity && aqua;
        int accent = friendTint != 0 ? friendTint | 0xFF000000 : 0;

        float fs = 8.6f * k;
        float small = 7.6f * k;
        float h = (aqua ? 17f : 15f) * k;
        float pad = (aqua ? 6f : 4f) * k;
        float gap = 5f * k;
        float headS = 11f * k;
        float nameW = name.width(fs);
        float hpW = 0f;
        String hpLabel = aqua ? hpText : "[" + hpText + "]";
        if (showHp) {
            hpW = Fonts.TEXT_BOLD.width(hpLabel, fs) + (aqua ? 8f * k : 0f);
        }
        float popsW = pops > 0 ? 9f * k + 1.5f * k + Fonts.TEXT_BOLD.width(String.valueOf(pops), small) : 0f;
        float distW = dist != null ? Fonts.TEXT.width(dist, small) : 0f;
        float w = pad * 2f + nameW;
        if (head) {
            w += headS + gap - 2.5f * k;
        }
        if (showHp) {
            w += gap + hpW;
        }
        if (pops > 0) {
            w += gap + popsW;
        }
        if (dist != null) {
            w += gap + distW;
        }
        float x = at.x - w * 0.5f;
        float y = at.y - h;
        // icons and glyphs the vanilla pass draws would lie on top of a HUD block covering the tag
        boolean gear = hasGear(e);
        float up = gear ? 24f * k : 0f;
        VanillaText.mute(HudManager.covers(x, y - up, w, h + up));

        plate(c, x, y, w, h, k, accent, a);
        c.pushAlpha(a);
        float mid = y + h * 0.5f;
        if (aqua && accentEdge.isEnabled()) {
            float r = radius(h, k);
            c.gradientH(Shape.rect(x + r, y + h - 1.1f * k, w - r * 2f, 1.1f * k, 0.55f * k), alpha(gradient(0f), 0.85f), alpha(gradient(0.5f), 0.85f));
        }
        if (accent != 0) {
            // friends: a soft dot of the friend colour in front of the name
            c.circle(x + 2.6f * k, mid, 1.3f * k, accent);
        }
        float pen = x + pad;
        if (head) {
            pen -= 2.5f * k;
            drawFace(c, (PlayerEntity) e, pen, mid - headS * 0.5f, headS, 3.2f * k);
            pen += headS + gap;
        }
        name.draw(c, pen, mid, fs, textColor(), false);
        pen += nameW;
        if (showHp) {
            pen += gap;
            int hc = healthColor(hp / max);
            if (aqua) {
                c.icon(Icons.HEART, pen + 3f * k, mid, 7f * k, alpha(hc, 0.9f));
                pen += 8f * k;
            }
            c.text(Fonts.TEXT_BOLD, hpLabel, pen, mid, fs, hc);
            pen += hpW - (aqua ? 8f * k : 0f);
        }
        if (pops > 0) {
            pen += gap;
            if (aqua) {
                c.circle(pen - gap * 0.5f, mid, 0.8f * k, 0x50FFFFFF);
            }
            Render2D.item(TOTEM, pen, mid - 4.5f * k, 9f * k);
            pen += 10.5f * k;
            c.text(Fonts.TEXT_BOLD, String.valueOf(pops), pen, mid, small, 0xFFFFD36B);
            pen += Fonts.TEXT_BOLD.width(String.valueOf(pops), small);
        }
        if (dist != null) {
            pen += gap;
            c.text(Fonts.TEXT, dist, pen, mid, small, dimColor());
        }

        // health: a slim line under the capsule, or a strip along the bottom of the plate
        if (shows.isEnabled("Health bar")) {
            int hc = healthColor(frac);
            if (aqua) {
                float bw = Math.max(18f * k, w * 0.56f);
                float bx = at.x - bw * 0.5f;
                float by = y + h + 2.6f * k;
                float bh = 2f * k;
                c.rect(bx, by, bw, bh, bh * 0.5f, 0x8C0A0D13);
                c.rect(bx, by, bw * frac, bh, bh * 0.5f, hc);
            } else {
                float bh = 1.3f * k;
                c.rect(x, y + h - bh, w, bh, 0f, 0x66000000);
                c.rect(x, y + h - bh, w * frac, bh, 0f, hc);
            }
        }
        c.popAlpha();

        drawGear(c, e, at.x, y - 2.5f * k, k, aqua, a);
        VanillaText.mute(false);
    }

    /**
     * Gear above the tag, bottom edge at {@code bottom}, centred on {@code cx}: three separate groups on one line -
     * the main hand on the left, the armor in the middle, the offhand on the right - each on its own little plate,
     * so what someone holds is never lost among their armor pieces.
     */
    private void drawGear(Canvas c, LivingEntity e, float cx, float bottom, float k, boolean aqua, float a) {
        GEAR_MAIN.clear();
        GEAR_ARMOR.clear();
        GEAR_OFF.clear();
        if (shows.isEnabled("Hands")) {
            add(GEAR_MAIN, e.getMainHandStack());
        }
        if (shows.isEnabled("Armor")) {
            for (EquipmentSlot slot : ARMOR) {
                add(GEAR_ARMOR, e.getEquippedStack(slot));
            }
        }
        if (shows.isEnabled("Offhand")) {
            add(GEAR_OFF, e.getOffHandStack());
        }
        float is = 12f * k;
        float step = is + 2.5f * k;
        float pad = 4f * k;
        float groupGap = aqua ? 3.5f * k : 7f * k;
        float h = is + pad * 1.4f;
        float y = bottom - h;
        float total = 0f;
        int groups = 0;
        for (List<ItemStack> g : GEAR_GROUPS) {
            if (!g.isEmpty()) {
                total += g.size() * step - 2.5f * k + pad * 2f;
                groups++;
            }
        }
        if (groups == 0) {
            return;
        }
        total += (groups - 1) * groupGap;
        float gx = cx - total * 0.5f;
        float iy = y + (h - is) * 0.5f - (shows.isEnabled("Durability") ? 0.6f * k : 0f);
        boolean first = true;
        for (List<ItemStack> g : GEAR_GROUPS) {
            if (g.isEmpty()) {
                continue;
            }
            float gw = g.size() * step - 2.5f * k + pad * 2f;
            if (aqua) {
                plate(c, gx, y, gw, h, k * 0.9f, 0, a * 0.92f);
            } else if (!first) {
                c.pushAlpha(a);
                c.circle(gx - groupGap * 0.5f, y + h * 0.5f, 0.9f * k, 0x66FFFFFF);
                c.popAlpha();
            }
            first = false;
            c.pushAlpha(a);
            for (int i = 0; i < g.size(); i++) {
                drawItem(c, g.get(i), gx + pad + i * step, iy, is, k, a);
            }
            c.popAlpha();
            gx += gw + groupGap;
        }
    }

    private void drawItem(Canvas c, ItemStack stack, float ix, float iy, float is, float k, float a) {
        if (a > 0.5f) {
            Render2D.item(stack, ix, iy, is);
        }
        if (stack.getCount() > 1) {
            String n = String.valueOf(stack.getCount());
            float tw = Fonts.TEXT_BOLD.width(n, 5.6f * k);
            c.text(Fonts.TEXT_BOLD, n, ix + is - tw + 0.8f * k, iy + is - 1.5f * k, 5.6f * k, 0xFFFFFFFF);
        }
        if (shows.isEnabled("Durability") && stack.isDamageable() && stack.getMaxDamage() > 0) {
            float f = 1f - (float) stack.getDamage() / stack.getMaxDamage();
            float bw = is * 0.78f;
            float bx = ix + (is - bw) * 0.5f;
            float by = iy + is + 0.9f * k;
            float bh = 1.1f * k;
            c.rect(bx, by, bw, bh, bh * 0.5f, 0x80000000);
            c.rect(bx, by, bw * f, bh, bh * 0.5f, healthColor(f));
        }
    }

    private static final List<ItemStack> GEAR_MAIN = new ArrayList<>(1);
    private static final List<ItemStack> GEAR_ARMOR = new ArrayList<>(4);
    private static final List<ItemStack> GEAR_OFF = new ArrayList<>(1);
    private static final List<List<ItemStack>> GEAR_GROUPS = List.of(GEAR_MAIN, GEAR_ARMOR, GEAR_OFF);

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

    private static void add(List<ItemStack> gear, ItemStack stack) {
        if (stack != null && !stack.isEmpty()) {
            gear.add(stack);
        }
    }

    /** The face (and hat layer) of a player skin, rounded. */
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

    private void drawItemTag(Canvas c, ItemEntity item, Entry at, float a) {
        boolean aqua = style.is(AQUA);
        ItemStack stack = item.getStack();
        if (stack.isEmpty()) {
            return;
        }
        float k = at.k * 0.9f;
        StyledText name = StyledText.of(stack.getFormattedName());
        String count = stack.getCount() > 1 ? "x" + stack.getCount() : null;
        float fs = 8f * k;
        float h = (aqua ? 15f : 13.5f) * k;
        float pad = (aqua ? 5f : 4f) * k;
        float is = aqua ? 10f * k : 0f;
        float nameW = name.width(fs);
        float countW = count != null ? Fonts.TEXT_BOLD.width(count, 7f * k) + 4f * k : 0f;
        float w = pad * 2f + (aqua ? is + 4f * k : 0f) + nameW + countW;
        float x = at.x - w * 0.5f;
        float y = at.y - h;
        VanillaText.mute(HudManager.covers(x, y, w, h));
        plate(c, x, y, w, h, k, 0, a);
        c.pushAlpha(a);
        float mid = y + h * 0.5f;
        float pen = x + pad;
        if (aqua) {
            if (a > 0.5f) {
                Render2D.item(stack, pen - 1f * k, mid - is * 0.5f, is);
            }
            pen += is + 4f * k - 1f * k;
        }
        name.draw(c, pen, mid, fs, textColor(), false);
        pen += nameW;
        if (count != null) {
            c.text(Fonts.TEXT_BOLD, count, pen + 4f * k, mid, 7f * k, dimColor());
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
