package zombie.client.aqua.hud;

import zombie.client.aqua.render.MathUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Tracks live client item cooldown groups, representative ItemStacks, total duration, and animated bar state.
 */
public final class CooldownTracker {
    public static final class ActiveCooldown {
        public final Identifier groupId;
        public ItemStack stack;
        public int totalTicks;
        public float progress;
        public float smoothProgress;
        public float remainingSeconds;
        public float presenceAnim;
        public final boolean preview;

        ActiveCooldown(Identifier groupId, ItemStack stack, int totalTicks, float progress, float remainingSeconds, boolean preview) {
            this.groupId = groupId;
            this.stack = stack;
            this.totalTicks = Math.max(1, totalTicks);
            this.progress = progress;
            this.smoothProgress = progress;
            this.remainingSeconds = remainingSeconds;
            this.presenceAnim = preview ? 1.0f : 0.0f;
            this.preview = preview;
        }
    }

    private static final Map<Identifier, ActiveCooldown> TRACKED = new LinkedHashMap<>();
    private static List<ActiveCooldown> previewSamples = null;

    private CooldownTracker() {
    }

    public static void onCooldownSet(ItemCooldownManager manager, Identifier groupId, int durationTicks) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || manager != client.player.getItemCooldownManager()) {
            return;
        }
        if (durationTicks <= 0) {
            TRACKED.remove(groupId);
            return;
        }
        ItemStack stack = resolveRepresentativeStack(client, manager, groupId);
        ActiveCooldown existing = TRACKED.get(groupId);
        if (existing != null) {
            existing.stack = stack;
            existing.totalTicks = Math.max(1, durationTicks);
            existing.progress = 1.0f;
            existing.remainingSeconds = durationTicks / 20.0f;
        } else {
            TRACKED.put(groupId, new ActiveCooldown(groupId, stack, durationTicks, 1.0f, durationTicks / 20.0f, false));
        }
    }

    public static void onCooldownRemoved(ItemCooldownManager manager, Identifier groupId) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || manager != client.player.getItemCooldownManager()) {
            return;
        }
        ActiveCooldown cd = TRACKED.get(groupId);
        if (cd != null) {
            cd.progress = 0.0f;
            cd.remainingSeconds = 0.0f;
        }
    }

    private static ItemStack resolveRepresentativeStack(MinecraftClient client, ItemCooldownManager manager, Identifier groupId) {
        if (client.player != null) {
            PlayerInventory inv = client.player.getInventory();
            for (int i = 0; i < inv.size(); i++) {
                ItemStack s = inv.getStack(i);
                if (!s.isEmpty() && groupId.equals(manager.getGroup(s))) {
                    return s.copyWithCount(1);
                }
            }
            ItemStack off = client.player.getOffHandStack();
            if (!off.isEmpty() && groupId.equals(manager.getGroup(off))) {
                return off.copyWithCount(1);
            }
        }
        Optional<Item> regItem = Registries.ITEM.getOptionalValue(groupId);
        return regItem.map(ItemStack::new).orElseGet(() -> new ItemStack(Items.ENDER_PEARL));
    }

    public static List<ActiveCooldown> updateAndCollect(MinecraftClient client, float tickDelta, float dt, boolean smooth, boolean showPreviewIfEmpty) {
        if (client.player == null) {
            TRACKED.clear();
            return List.of();
        }
        ItemCooldownManager manager = client.player.getItemCooldownManager();

        // Also discover any already-active cooldowns in player's inventory not yet in TRACKED
        PlayerInventory inv = client.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            ItemStack s = inv.getStack(i);
            if (!s.isEmpty() && manager.isCoolingDown(s)) {
                Identifier gid = manager.getGroup(s);
                if (!TRACKED.containsKey(gid)) {
                    float prog = manager.getCooldownProgress(s, tickDelta);
                    int estTotal = Math.max(20, Math.round(200.0f / Math.max(0.1f, prog)));
                    TRACKED.put(gid, new ActiveCooldown(gid, s.copyWithCount(1), estTotal, prog, (estTotal * prog) / 20.0f, false));
                }
            }
        }

        List<ActiveCooldown> out = new ArrayList<>();
        Iterator<Map.Entry<Identifier, ActiveCooldown>> it = TRACKED.entrySet().iterator();
        while (it.hasNext()) {
            ActiveCooldown cd = it.next().getValue();
            float liveProg = manager.getCooldownProgress(cd.stack, tickDelta);
            cd.progress = MathUtil.clamp(liveProg, 0.0f, 1.0f);
            cd.remainingSeconds = Math.max(0.0f, (cd.progress * cd.totalTicks) / 20.0f);
            cd.smoothProgress = smooth ? MathUtil.approach(cd.smoothProgress, cd.progress, 14.0f, dt) : cd.progress;

            boolean alive = cd.progress > 0.002f;
            float targetPresence = alive ? 1.0f : 0.0f;
            cd.presenceAnim = smooth ? MathUtil.approach(cd.presenceAnim, targetPresence, 14.0f, dt) : targetPresence;

            if (!alive && cd.presenceAnim <= 0.02f) {
                it.remove();
            } else {
                out.add(cd);
            }
        }

        if (out.isEmpty() && showPreviewIfEmpty) {
            if (previewSamples == null) {
                previewSamples = List.of(
                        new ActiveCooldown(Identifier.ofVanilla("ender_pearl"), new ItemStack(Items.ENDER_PEARL), 300, 0.62f, 9.3f, true),
                        new ActiveCooldown(Identifier.ofVanilla("golden_apple"), new ItemStack(Items.GOLDEN_APPLE), 120, 0.44f, 2.6f, true)
                );
            }
            return previewSamples;
        }

        return out;
    }
}
