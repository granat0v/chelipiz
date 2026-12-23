package zombie.client.module.impl;

import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BindSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.font.Icons;
import zombie.client.replay.ReplayClip;
import zombie.client.replay.ReplayScreen;
import zombie.client.replay.ReplayStorage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Replay: records up to 3 minutes of gameplay around you (entities, gear, poses and your own first-person
 * camera), plays it back in POV / Orbit / Free camera, and saves/loads recordings on your PC as {@code .zrep} files.
 */
public final class Replay extends Module {
    private static final EquipmentSlot[] GEAR_SLOTS = {
            EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND,
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    private final NumberSetting length = add(new NumberSetting("Length", 60, 10, 180, 5).suffix(" s")
            .describe("How many last seconds are kept (up to 3 minutes)"));
    private final ModeSetting rate = add(new ModeSetting("Record rate", "Auto", "Auto", "20 Hz", "10 Hz")
            .describe("Auto records at 20 Hz up to 60 s and switches to 10 Hz for longer clips to save RAM"));
    private final BindSetting saveKey = add(new BindSetting("Watch key", GLFW.GLFW_KEY_R)
            .describe("Freezes the recorded clip and opens the player"));
    private final MultiSetting record = add(new MultiSetting("Record", List.of("Players", "Mobs", "Projectiles"),
            "Players", "Mobs", "Projectiles"));
    public final ModeSetting camera = add(new ModeSetting("Camera", "POV", "POV", "Orbit", "Free")
            .describe("POV: first-person view. Orbit: circles the action. Free: fly with WASD and the mouse"));
    private final NumberSetting radius = add(new NumberSetting("Radius", 48, 16, 96, 4).suffix(" bl")
            .describe("Entities further than this are not recorded"));
    @SuppressWarnings("unused")
    private final ActionSetting openSaved = add(new ActionSetting("Saved replays", Icons.FOLDER, this::openLatestSaved)
            .describe("Opens your saved replays folder or latest recorded .zrep clip"));

    private final ArrayDeque<ReplayClip.Frame> frames = new ArrayDeque<>();
    private final Map<Integer, ReplayClip.ActorMeta> metaCache = new HashMap<>();
    private long tick;
    private int currentStep = 1;
    private int prevTotemCount;
    private int totemAnimTicks;
    private static int pendingTotemPopTicks;

    /** Optional hook invoked when a totem of undying activates. */
    public static void onTotemPop() {
        pendingTotemPopTicks = 40;
    }

    private void openLatestSaved() {
        var list = ReplayStorage.list();
        if (list.isEmpty()) {
            ReplayStorage.openFolder();
            return;
        }
        try {
            ReplayClip loaded = ReplayStorage.load(list.get(0).path());
            ReplayScreen screen = new ReplayScreen(loaded, camera);
            screen.openLibraryOnStart();
            mc.setScreen(screen);
        } catch (Exception ex) {
            ReplayStorage.openFolder();
        }
    }

    public Replay() {
        super("Replay", "Up to 3 min playback in first-person, orbit or free camera, with saving to PC", Category.PLAYER);
    }

    @Override
    public String getSuffix() {
        int secs = Math.round(frames.size() * currentStep / 20f);
        if (secs >= 60) {
            return (secs / 60) + "m" + (secs % 60) + "s";
        }
        return secs + "s";
    }

    @Override
    protected void onDisable() {
        frames.clear();
        metaCache.clear();
    }

    private int desiredStep() {
        if (rate.is("20 Hz")) {
            return 1;
        }
        if (rate.is("10 Hz")) {
            return 2;
        }
        return length.getInt() > 60 ? 2 : 1;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) {
            frames.clear();
            metaCache.clear();
            return;
        }
        if (mc.currentScreen instanceof ReplayScreen) {
            return;
        }
        int step = desiredStep();
        if (step != currentStep) {
            frames.clear();
            metaCache.clear();
            currentStep = step;
        }
        tick++;
        if (step > 1 && (tick % step) != 0L) {
            return;
        }
        List<ReplayClip.Actor> actors = new ArrayList<>();
        double max = radius.getFloat() * radius.getFloat();
        int maxActors = length.getInt() > 90 ? 28 : 40;
        try {
            for (Entity e : mc.world.getEntities()) {
                if (!wanted(e) || e.squaredDistanceTo(mc.player) > max) {
                    continue;
                }
                EntityRenderState s = mc.getEntityRenderDispatcher().getAndUpdateRenderState(e, 1f);
                s.displayName = e == mc.player ? null : s.displayName;
                s.outlineColor = 0;
                s.leashDatas = null;
                ReplayClip.Pose pose = null;
                if (e instanceof LivingEntity l) {
                    pose = new ReplayClip.Pose(l.bodyYaw, l.headYaw, l.getPitch(), Math.max(l.hurtTime,
                            l.deathTime > 0 ? 10 : 0), l.getHandSwingProgress(1f),
                            l.limbAnimator.getAnimationProgress(1f), l.limbAnimator.getAmplitude(1f));
                }
                ReplayClip.ActorMeta meta = captureMeta(e);
                actors.add(new ReplayClip.Actor(e.getId(), s, e.getX(), e.getY(), e.getZ(), e == mc.player, pose, meta));
                if (actors.size() >= maxActors) {
                    break;
                }
            }
        } catch (RuntimeException ignored) {
            // a renderer that fails outside of a frame: skip this tick
        }
        Vec3d eye = mc.player.getEyePos();
        ReplayClip.HandState hand = captureHandState(step);
        frames.addLast(new ReplayClip.Frame(tick, actors, eye.x, eye.y, eye.z, mc.player.getYaw(),
                mc.player.getPitch(), mc.player.getX(), mc.player.getY(), mc.player.getZ(), hand));
        int keep = (length.getInt() * 20) / step + 1;
        while (frames.size() > keep) {
            frames.pollFirst();
        }
        // Keep metadata map bounded to entities recently seen
        if (metaCache.size() > 256) {
            metaCache.clear();
        }
    }

    private ReplayClip.HandState captureHandState(int step) {
        ItemStack main = mc.player.getMainHandStack();
        ItemStack off = mc.player.getOffHandStack();
        String mainId = main.isEmpty() ? "" : Registries.ITEM.getId(main.getItem()).toString();
        String offId = off.isEmpty() ? "" : Registries.ITEM.getId(off.getItem()).toString();

        // Detect totem pop automatically when a held totem disappears right as player takes damage
        int totemsNow = (main.isOf(Items.TOTEM_OF_UNDYING) ? main.getCount() : 0)
                + (off.isOf(Items.TOTEM_OF_UNDYING) ? off.getCount() : 0);
        if (pendingTotemPopTicks > 0) {
            totemAnimTicks = Math.max(totemAnimTicks, pendingTotemPopTicks);
            pendingTotemPopTicks = 0;
        } else if (prevTotemCount > totemsNow && mc.player.hurtTime >= 6) {
            totemAnimTicks = 40;
        }
        prevTotemCount = totemsNow;
        float totemProg = totemAnimTicks > 0 ? Math.min(1f, totemAnimTicks / 40f) : 0f;
        if (totemAnimTicks > 0) {
            totemAnimTicks = Math.max(0, totemAnimTicks - step);
        }

        float swing = mc.player.getHandSwingProgress(1f);
        boolean swingOff = mc.player.preferredHand == Hand.OFF_HAND;
        boolean using = mc.player.isUsingItem();
        boolean useOff = mc.player.getActiveHand() == Hand.OFF_HAND;
        float useTicks = using ? mc.player.getItemUseTime() : 0f;
        return new ReplayClip.HandState(mainId, offId, swing, swingOff, using, useOff, useTicks,
                mc.player.hurtTime, totemProg);
    }

    private ReplayClip.ActorMeta captureMeta(Entity e) {
        String typeId = Registries.ENTITY_TYPE.getId(e.getType()).toString();
        String name = e.getName() == null ? "" : e.getName().getString();
        String uuid = e.getUuid() == null ? "" : e.getUuid().toString();
        String[] gear = null;
        if (e instanceof LivingEntity l) {
            gear = new String[GEAR_SLOTS.length];
            boolean any = false;
            for (int i = 0; i < GEAR_SLOTS.length; i++) {
                ItemStack st = l.getEquippedStack(GEAR_SLOTS[i]);
                if (!st.isEmpty()) {
                    gear[i] = Registries.ITEM.getId(st.getItem()).toString();
                    any = true;
                } else {
                    gear[i] = "";
                }
            }
            if (!any) {
                gear = null;
            }
        }
        ReplayClip.ActorMeta cached = metaCache.get(e.getId());
        if (cached != null && sameGear(cached.gear(), gear) && name.equals(cached.name())) {
            return cached;
        }
        ReplayClip.ActorMeta fresh = new ReplayClip.ActorMeta(typeId, name, uuid, gear);
        metaCache.put(e.getId(), fresh);
        return fresh;
    }

    private static boolean sameGear(String[] a, String[] b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null || a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (!java.util.Objects.equals(a[i], b[i])) {
                return false;
            }
        }
        return true;
    }

    private boolean wanted(Entity e) {
        if (e instanceof PlayerEntity p) {
            return (record.has("Players") || p == mc.player) && !p.isSpectator();
        }
        if (e instanceof ProjectileEntity) {
            return record.has("Projectiles");
        }
        if (e instanceof LivingEntity && !(e instanceof ArmorStandEntity)) {
            return record.has("Mobs") && (e instanceof Monster || e.squaredDistanceTo(mc.player) < 24 * 24);
        }
        return false;
    }

    private String currentWorldLabel() {
        if (mc.getCurrentServerEntry() != null && mc.getCurrentServerEntry().address != null) {
            return mc.getCurrentServerEntry().address;
        }
        if (mc.isIntegratedServerRunning() && mc.getServer() != null && mc.getServer().getSaveProperties() != null) {
            return mc.getServer().getSaveProperties().getLevelName();
        }
        return "";
    }

    @Override
    public void onKeyPressed(int key) {
        if (key == saveKey.key() && key != BindSetting.NONE && mc.currentScreen == null && frames.size() > 2) {
            ReplayClip clip = new ReplayClip(new ArrayList<>(frames), currentStep, currentWorldLabel(),
                    System.currentTimeMillis());
            mc.setScreen(new ReplayScreen(clip, camera));
        }
    }

    /** Whether a recorded render state is a living one (its pose fields are interpolated on playback). */
    public static boolean living(EntityRenderState s) {
        return s instanceof LivingEntityRenderState;
    }
}
