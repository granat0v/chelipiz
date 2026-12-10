package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.hud.HudEvents;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.social.FriendList;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Friends: the middle mouse button on a player adds or removes them, {@code .friends} in the chat manages the
 * list. AttackAura leaves friends alone; ESP, Chams and TargetESP draw them in the friend colour; the island tells
 * when a friend joins or leaves the server.
 */
public final class Friends extends Module {
    private final BoolSetting middleClick = add(new BoolSetting("Middle click", true)
            .describe("The middle mouse button on a player adds or removes a friend"));
    private final BoolSetting protect = add(new BoolSetting("Don't attack", true)
            .describe("AttackAura skips friends"));
    private final MultiSetting highlight = add(new MultiSetting("Highlight", List.of("ESP", "Chams", "TargetESP", "Tags"),
            "ESP", "Chams", "TargetESP", "Tags").describe("Where friends get the friend colour"));
    private final ColorSetting colour = add(new ColorSetting("Friend colour", 0xFF5BE38C, false));
    private final BoolSetting alerts = add(new BoolSetting("Join alerts", true)
            .describe("The island tells when a friend joins or leaves the server"));

    private static Friends instance;
    private boolean middleDown;
    private Set<String> online;
    private int listTimer;

    public Friends() {
        super("Friends", "Middle click a player to befriend; .friends in chat", Category.PLAYER);
        enabledByDefault();
        instance = this;
    }

    private static Friends on() {
        Friends f = instance;
        return f != null && f.isEnabled() ? f : null;
    }

    /** AttackAura and friends: true when this entity is a friend that must not be hit. */
    public static boolean protects(Entity e) {
        Friends f = on();
        return f != null && f.protect.isEnabled() && FriendList.is(e);
    }

    /** Whether the visual {@code where} ("ESP", "Chams", "TargetESP", "Tags") should colour this entity as a friend. */
    public static boolean colours(Entity e, String where) {
        Friends f = on();
        return f != null && f.highlight.has(where) && FriendList.is(e);
    }

    /** Same, by entity id (render states only know the id). */
    public static boolean colours(int entityId, String where) {
        Friends f = on();
        if (f == null || !f.highlight.has(where) || mc.world == null || FriendList.size() == 0) {
            return false;
        }
        return FriendList.is(mc.world.getEntityById(entityId));
    }

    public static int colour() {
        Friends f = instance != null ? instance : ModuleManager.get(Friends.class);
        return f.colour.argb() | 0xFF000000;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) {
            online = null;
            return;
        }
        boolean down = mc.currentScreen == null && mc.isWindowFocused()
                && GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_MIDDLE) == GLFW.GLFW_PRESS;
        if (down && !middleDown && middleClick.isEnabled()) {
            PlayerEntity p = aimed();
            if (p != null) {
                String name = p.getName().getString();
                boolean now = FriendList.toggle(name);
                HudEvents.event("Друзья", now ? Icons.USER : Icons.CLOSE_CIRCLE, now ? "Друг добавлен" : "Друг удалён",
                        name, now ? colour() : 0xFFE5486A);
            }
        }
        middleDown = down;
        if (alerts.isEnabled() && ++listTimer >= 10) {
            listTimer = 0;
            watchList();
        }
    }

    /** The player under the crosshair, or the one closest to it within a narrow cone (64 blocks, visible). */
    private PlayerEntity aimed() {
        if (mc.targetedEntity instanceof PlayerEntity p && p != mc.player) {
            return p;
        }
        Vec3d eye = mc.player.getCameraPosVec(1f);
        Vec3d look = mc.player.getRotationVec(1f);
        PlayerEntity best = null;
        double bestAngle = Math.toRadians(4.0);
        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player || p.isSpectator()) {
                continue;
            }
            Vec3d to = p.getBoundingBox().getCenter().subtract(eye);
            double dist = to.length();
            if (dist > 64.0 || dist < 1.0e-3) {
                continue;
            }
            double angle = Math.acos(Math.max(-1.0, Math.min(1.0, to.dotProduct(look) / dist)));
            if (angle < bestAngle && mc.player.canSee(p)) {
                bestAngle = angle;
                best = p;
            }
        }
        return best;
    }

    /** Friends appearing in or leaving the tab list. */
    private void watchList() {
        if (mc.getNetworkHandler() == null) {
            return;
        }
        Set<String> now = new HashSet<>();
        for (PlayerListEntry entry : mc.getNetworkHandler().getPlayerList()) {
            String name = entry.getProfile().name();
            if (FriendList.is(name)) {
                now.add(name.toLowerCase(Locale.ROOT) + "\u0000" + name);
            }
        }
        if (online != null) {
            for (String k : now) {
                if (!online.contains(k)) {
                    HudEvents.event("Друзья", Icons.USER, "Друг зашёл", k.substring(k.indexOf('\u0000') + 1), colour());
                }
            }
            for (String k : online) {
                if (!now.contains(k)) {
                    HudEvents.event("Друзья", Icons.USER, "Друг вышел", k.substring(k.indexOf('\u0000') + 1),
                            0xFF9AA3AD);
                }
            }
        }
        online = now;
    }

    @Override
    protected void onDisable() {
        online = null;
    }

    @Override
    public String getSuffix() {
        return String.valueOf(FriendList.size());
    }
}
