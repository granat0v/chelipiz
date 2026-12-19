package aquamarine.aquamarine2.client.module.impl.visual;
import aquamarine.aquamarine2.client.module.Category;

import aquamarine.aquamarine2.client.render.fx.WorldFx;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.fxutil.ColorUtil;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;

import java.util.List;

/**
 * Seeing players, mobs, animals and items through walls. Two looks that can run together:
 * <ul>
 *     <li><b>Box</b> — a 3D box with clean edges, a soft fill and real bloom (no seams at the corners).</li>
 *     <li><b>Model</b> — the entity's own model drawn through the blocks, lightly tinted, with an outline and a
 *     bloom halo; armour can be left out so only the body shows.</li>
 * </ul>
 */
public final class Esp extends VisualModule {
    private static Esp instance;

    private final MultiSetting types = add(new MultiSetting("Types", List.of("Box", "Model"), "Box")
            .describe("Any mix at once. Box: a glowing 3D box. Model: the entity's own model seen through the blocks"));
    private final MultiSetting targets = add(new MultiSetting("Targets", List.of("Players", "Mobs", "Animals", "Items"),
            "Players"));
    private final NumberSetting range = add(new NumberSetting("Range", 64, 8, 256, 4).suffix(" bl"));
    private final NumberSetting fill = add(new NumberSetting("Fill", 15, 0, 60, 1).suffix("%")
            .visibleWhen(() -> types.isEnabled("Box")));
    private final NumberSetting lineWidth = add(new NumberSetting("Line width", 2.5, 0.5, 8.0, 0.25).suffix("px")
            .visibleWhen(() -> types.isEnabled("Box")));
    private final NumberSetting glowAmount = add(new NumberSetting("Glow", 50, 0, 100, 1).suffix("%")
            .describe("Soft light around the box edges and the model"));
    private final ModeSetting boxStyle = add(new ModeSetting("Box style", "Plain", "Plain", "Hologram", "Aurora", "Space")
            .describe("Plain: edges and a soft fill. Hologram, Aurora, Space: animated shader faces")
            .visibleWhen(() -> types.isEnabled("Box")));
    private final BoolSetting armour = add(new BoolSetting("Armour", true)
            .describe("Draw armour on models seen through blocks; off shows only the body")
            .visibleWhen(() -> types.isEnabled("Model")));
    private final NumberSetting modelOpacity = add(new NumberSetting("Model opacity", 85, 10, 100, 1).suffix("%")
            .visibleWhen(() -> types.isEnabled("Model")));
    private final NumberSetting modelTint = add(new NumberSetting("Model tint", 30, 0, 100, 1).suffix("%")
            .describe("How much the hidden model takes the ESP colour; 0% keeps the skin as it is")
            .visibleWhen(() -> types.isEnabled("Model")));
    private final NumberSetting modelOutline = add(new NumberSetting("Model outline", 1.5, 0.0, 4.0, 0.5).suffix("px")
            .visibleWhen(() -> types.isEnabled("Model")));
    private final BoolSetting hurt = add(new BoolSetting("Hurt colour", true)
            .describe("Flash red when the entity takes damage"));

    public Esp() {
        super("ESP", "Players, mobs and items through walls: glowing boxes or their own models", Category.VISUALS);
        instance = this;
    }

    /** The module when the model look is on, otherwise null. */
    public static Esp models() {
        Esp self = instance;
        return self != null && self.isEnabled() && self.types.isEnabled("Model") ? self : null;
    }

    @Override
    public String getSuffix() {
        return types.get().size() == 1 ? types.get().iterator().next() : types.get().size() + "";
    }

    /** Whether the model look draws this entity through walls (BetterFPS must not hide it then). */
    public static boolean seesThrough(Entity e) {
        Esp self = models();
        return self != null && self.wanted(e);
    }

    private boolean wanted(Entity e) {
        if (e == mc.player || e.isRemoved() || e instanceof ArmorStandEntity || KillEffect.hides(e)) {
            return false;
        }
        if (e instanceof PlayerEntity player) {
            return targets.isEnabled("Players") && !player.isSpectator();
        }
        if (e instanceof ItemEntity) {
            return targets.isEnabled("Items");
        }
        if (e instanceof LivingEntity living) {
            if (!living.isAlive()) {
                return false;
            }
            return e instanceof Monster ? targets.isEnabled("Mobs") : targets.isEnabled("Animals");
        }
        return false;
    }

    /** For the model pass, which only sees render states. */
    public boolean wantsModel(EntityRenderState s) {
        if (s.invisible || s.entityType == null) {
            return false;
        }
        double max = range.getFloat() * range.getFloat();
        if (s.squaredDistanceToCamera > max) {
            return false;
        }
        if (s instanceof PlayerEntityRenderState p) {
            return targets.isEnabled("Players") && (mc.player == null || p.id != mc.player.getId());
        }
        if (s.entityType == EntityType.ITEM) {
            return targets.isEnabled("Items");
        }
        if (s.entityType == EntityType.ARMOR_STAND || s.entityType == EntityType.PLAYER) {
            return false;
        }
        SpawnGroup group = s.entityType.getSpawnGroup();
        if (group == SpawnGroup.MISC) {
            return false;
        }
        return group == SpawnGroup.MONSTER ? targets.isEnabled("Mobs") : targets.isEnabled("Animals");
    }

    public boolean modelArmour() {
        return armour.isEnabled();
    }

    public float modelOpacity() {
        return modelOpacity.getFloat() / 100f;
    }

    public float modelTint() {
        return modelTint.getFloat() / 100f;
    }

    public float modelOutline() {
        return modelOutline.getFloat();
    }

    public float modelGlow() {
        return glowAmount.getFloat() / 100f;
    }

    public int modelColour() {
        return colorA();
    }

    private int color(Entity e) {
        int c = aquamarine.aquamarine2.client.module.impl.Friends.colours(e, "ESP")
                ? aquamarine.aquamarine2.client.module.impl.Friends.colour()
                : e instanceof PlayerEntity ? colorA() : e instanceof ItemEntity ? 0xFFFFD45A
                : e instanceof Monster ? 0xFFFF6B5B : 0xFF7BE07A;
        if (hurt.isEnabled() && e instanceof LivingEntity living && living.hurtTime > 0) {
            c = ColorUtil.lerp(c, 0xFFFF2E43, living.hurtTime / 10f);
        }
        return c;
    }

    @Override
    public boolean fxActive() {
        return super.fxActive() && types.isEnabled("Box");
    }

    @Override
    public void renderFx(float tickDelta) {
        if (mc.world == null || mc.player == null) {
            return;
        }
        double max = range.getFloat() * range.getFloat();
        float f = fill.getFloat() / 100f;
        float g = glowAmount.getFloat() / 100f;
        WorldFx.xray(true);
        for (Entity e : mc.world.getEntities()) {
            if (!wanted(e) || e.squaredDistanceTo(mc.player) > max) {
                continue;
            }
            double x = ix(e, tickDelta);
            double y = iy(e, tickDelta);
            double z = iz(e, tickDelta);
            double hw = e.getWidth() * 0.5 + 0.05;
            double h = e.getHeight() + 0.08;
            int c = color(e);
            double dist = Math.max(1.0, WorldFx.distance(x, y + h * 0.5, z));
            float line = (float) Math.min(0.2, lineWidth.getFloat() * 0.0016 * dist);
            int style = switch (boxStyle.get()) {
                case "Hologram" -> WorldFx.EDGE_HOLO;
                case "Aurora" -> WorldFx.EDGE_AURORA;
                case "Space" -> WorldFx.EDGE_SPACE;
                default -> WorldFx.EDGE;
            };
            // the bloom pass blurs the whole box at once, so the corners never show overlapping glow seams
            WorldFx.glow(g * 1.6f);
            if (style == WorldFx.EDGE) {
                WorldFx.box(x - hw, y - 0.02, z - hw, x + hw, y + h, z + hw, alpha(c, f), alpha(c, 0.95f), line, true);
            } else {
                WorldFx.edgeBox(x - hw, y - 0.02, z - hw, x + hw, y + h, z + hw, alpha(c, 0.9f), line, style, false);
            }
            WorldFx.glow(0f);
        }
    }
}
