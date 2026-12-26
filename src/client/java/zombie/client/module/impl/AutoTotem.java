package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.MultiSetting;
import zombie.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import java.util.List;

/**
 * Smart off hand. A totem when it is needed (low health, a deadly fall, crystals or explosives nearby, flying on
 * elytra while hurt), otherwise what you choose: a golden apple, a shield or a totem. With a sword in the main hand
 * the right mouse button can bring the apple (sword-gap).
 * <p>
 * How the item gets there depends on the server ("Обход"):
 * <ul>
 *   <li>Ванилла: one swap click into the off-hand slot.</li>
 *   <li>FunTime: sprint is dropped for the click, the inventory is "closed" right after, at most one swap in 3
 *   ticks.</li>
 *   <li>HolyWorld: like a player pressing F: the item is first put into a hotbar slot, then selected, swapped with
 *   the F action and the old slot selected back.</li>
 *   <li>ReallyWorld: a mouse sequence: pick up, put into the off-hand slot, put back what was there, with a small
 *   random delay.</li>
 *   <li>GrimNew: no inventory clicks while moving; the swap uses the F action from the hotbar (not an inventory
 *   click at all), the slot change and the swap in the same tick and the slot restored on the next.</li>
 * </ul>
 */
public final class AutoTotem extends Module {
    private static final int OFFHAND_BUTTON = 40;
    private static final int OFFHAND_SLOT = 45;

    private final ModeSetting usual = add(new ModeSetting("Обычно в руке", "Тотем", "Тотем", "Яблоко", "Щит", "Не трогать")
            .describe("Что держать во второй руке, пока опасности нет"));
    private final NumberSetting health = add(new NumberSetting("Тотем при HP ниже", 8, 1, 20, 0.5, " HP")
            .describe("Здоровье вместе с поглощением"));
    private final MultiSetting dangers = add(new MultiSetting("Опасность", List.of("Падение", "Кристаллы", "Взрывы", "Элитры"),
            "Падение", "Кристаллы", "Взрывы", "Элитры")
            .describe("Когда тотем берётся сразу, даже при полном здоровье"));
    private final NumberSetting crystalRange = add(new NumberSetting("Радиус кристаллов", 6, 3, 12, 0.5, " бл.")
            .visibleWhen(() -> dangers.has("Кристаллы")));
    private final BoolSetting swordGap = add(new BoolSetting("Яблоко по ПКМ с мечом", true)
            .describe("С мечом в руке зажатая ПКМ берёт золотое яблоко во вторую руку (если нет опасности)"));
    private final ModeSetting bypass = add(new ModeSetting("Обход", "Ванилла", "Ванилла", "FunTime", "HolyWorld",
            "ReallyWorld", "GrimNew").describe("Способ перекладывания под античит сервера"));
    private final NumberSetting delay = add(new NumberSetting("Задержка", 1, 0, 10, 1, " т.")
            .describe("Тиков между перекладываниями"));
    private final BoolSetting popEat = add(new BoolSetting("Яблоко после сноса", true)
            .describe("После сноса тотема сразу берётся золотое яблоко"));
    private final BoolSetting instantAfterPop = add(new BoolSetting("Мгновенно после сноса", true)
            .describe("Переложить новый тотем без задержки сразу после сноса"));
    private final NumberSetting popDelay = add(new NumberSetting("Задержка после сноса", 0, 0, 10, 1, " т.")
            .visibleWhen(instantAfterPop::enabled).describe("Дополнительные тики после сноса"));
    private final BoolSetting preferEnchanted = add(new BoolSetting("Приоритет Ч. яблока", true)
            .describe("Выбирать зачарованное золотое яблоко, если оно есть"));

    private int wait;
    private long popEatUntil;
    // multi-tick sequences
    private int restoreSlot = -1;
    private int pendingHotbar = -1;
    private boolean resumeSprint;
    private int cursorReturn = -1;

    public AutoTotem() {
        super("AutoTotem", "Умная вторая рука: тотем в опасности, иначе яблоко или щит", Category.COMBAT);
        // a pop is the most dangerous moment: react instantly, then hold the gapple for a few seconds
        zombie.client.combat.TotemPops.listen(this::onTotemPop);
    }

    private void onTotemPop(Entity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || entity != client.player || !isEnabled()) {
            return;
        }
        if (popEat.enabled()) {
            popEatUntil = System.currentTimeMillis() + 3000L;
        }
        if (instantAfterPop.enabled()) {
            wait = popDelay.getInt();
        }
    }

    @Override
    public String suffix() {
        return bypass.get();
    }

    @Override
    protected void onDisable() {
        finish(MinecraftClient.getInstance());
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null || client.interactionManager == null || player.isCreative() || player.isSpectator()
                || client.getNetworkHandler() == null) {
            return;
        }
        // finish what the previous tick started
        if (finish(client)) {
            return;
        }
        if (wait > 0) {
            wait--;
            return;
        }
        // the inventory handler is only in sync while no container screen is open
        if (client.currentScreen != null && !(client.currentScreen instanceof InventoryScreen)
                && !(client.currentScreen instanceof zombie.client.ui.clickgui.ClickGuiScreen)) {
            return;
        }
        if (!player.playerScreenHandler.getCursorStack().isEmpty()) {
            return;
        }
        Item want = desired(client, player);
        if (want == null || player.getOffHandStack().isOf(want)) {
            return;
        }
        int slot = find(player, want);
        if (slot < 0) {
            return;
        }
        if (swap(client, player, slot)) {
            wait = Math.max(delay.getInt(), bypass.is("FunTime") ? 3 : 0)
                    + (bypass.is("ReallyWorld") ? (int) (Math.random() * 3) : 0);
        }
    }

    // ------------------------------------------------------------------ what

    private Item desired(MinecraftClient client, ClientPlayerEntity player) {
        if (danger(client, player)) {
            return Items.TOTEM_OF_UNDYING;
        }
        // right after a pop: hold the gapple while the regeneration runs
        if (popEat.enabled() && System.currentTimeMillis() < popEatUntil) {
            return preferredApple(player);
        }
        if (swordGap.enabled() && player.getMainHandStack().isIn(ItemTags.SWORDS) && client.options.useKey.isPressed()
                && client.currentScreen == null) {
            return preferredApple(player);
        }
        // don't pull an apple away while eating it
        if (player.isUsingItem() && player.getActiveHand() == net.minecraft.util.Hand.OFF_HAND) {
            return null;
        }
        return switch (usual.get()) {
            case "Яблоко" -> preferredApple(player);
            case "Щит" -> Items.SHIELD;
            case "Не трогать" -> null;
            default -> Items.TOTEM_OF_UNDYING;
        };
    }

    /** Golden apple choice: enchanted first when preferred and available. */
    private Item preferredApple(ClientPlayerEntity player) {
        boolean enchantedAvailable = find(player, Items.ENCHANTED_GOLDEN_APPLE) >= 0
                || player.getOffHandStack().isOf(Items.ENCHANTED_GOLDEN_APPLE);
        boolean goldenAvailable = find(player, Items.GOLDEN_APPLE) >= 0
                || player.getOffHandStack().isOf(Items.GOLDEN_APPLE);
        if (preferEnchanted.enabled() && enchantedAvailable) {
            return Items.ENCHANTED_GOLDEN_APPLE;
        }
        if (goldenAvailable) {
            return Items.GOLDEN_APPLE;
        }
        return enchantedAvailable ? Items.ENCHANTED_GOLDEN_APPLE : Items.GOLDEN_APPLE;
    }

    private boolean danger(MinecraftClient client, ClientPlayerEntity player) {
        float hp = player.getHealth() + player.getAbsorptionAmount();
        if (hp <= health.get()) {
            return true;
        }
        if (dangers.has("Падение") && fallDamage(client, player) >= hp - 1f) {
            return true;
        }
        if (dangers.has("Элитры") && player.isGliding() && hp <= health.get() + 6f) {
            return true;
        }
        if (dangers.has("Кристаллы") || dangers.has("Взрывы")) {
            double r = Math.max(crystalRange.get(), 7.0);
            Box area = player.getBoundingBox().expand(r);
            for (Entity e : client.world.getOtherEntities(player, area)) {
                double d = e.distanceTo(player);
                if (dangers.has("Кристаллы") && e instanceof EndCrystalEntity && d <= crystalRange.get()) {
                    return true;
                }
                if (dangers.has("Взрывы") && d <= 7.0 && (e instanceof TntEntity tnt && tnt.getFuse() < 30
                        || e instanceof TntMinecartEntity || e instanceof CreeperEntity c && c.getFuseSpeed() > 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Fall damage if we land now: already fallen plus the distance to the ground below (up to 64 blocks). */
    private static float fallDamage(MinecraftClient client, ClientPlayerEntity player) {
        if (player.isOnGround() || player.isGliding() || player.isTouchingWater() || player.getAbilities().flying
                || player.getVelocity().y > -0.1) {
            return 0f;
        }
        Vec3d from = player.getEntityPos();
        Vec3d to = from.add(0, -64, 0);
        var hit = client.world.raycast(new RaycastContext(from, to, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.ANY, player));
        double below = hit.getType() == HitResult.Type.MISS ? 64.0 : from.y - hit.getPos().y;
        if (hit.getType() != HitResult.Type.MISS) {
            BlockPos pos = BlockPos.ofFloored(hit.getPos().add(0, -0.01, 0));
            if (!client.world.getFluidState(pos).isEmpty()
                    || client.world.getBlockState(pos).isOf(net.minecraft.block.Blocks.SLIME_BLOCK)
                    || client.world.getBlockState(pos).isIn(net.minecraft.registry.tag.BlockTags.BEDS)
                    || client.world.getBlockState(pos.up()).isOf(net.minecraft.block.Blocks.COBWEB)) {
                return 0f;
            }
        }
        return (float) Math.max(0.0, player.fallDistance + below - 3.0);
    }

    /** Inventory index (0..35) of the item, totems and apples preferring the fullest stack in the hotbar. */
    private static int find(ClientPlayerEntity player, Item item) {
        int best = -1;
        for (int i = 0; i < 36; i++) {
            ItemStack s = player.getInventory().getStack(i);
            if (s.isOf(item)) {
                if (best < 0 || i < 9 && best >= 9) {
                    best = i;
                }
            }
        }
        return best;
    }

    // ------------------------------------------------------------------ how

    private static int handlerSlot(int inventoryIndex) {
        return inventoryIndex < 9 ? 36 + inventoryIndex : inventoryIndex;
    }

    private static boolean moving(ClientPlayerEntity player) {
        Vec3d v = player.getVelocity();
        return v.x * v.x + v.z * v.z > 1.0e-4 || player.input.getMovementInput().lengthSquared() > 0f;
    }

    /** Starts the swap; returns true when something was sent this tick. */
    private boolean swap(MinecraftClient client, ClientPlayerEntity player, int slot) {
        int sync = player.playerScreenHandler.syncId;
        switch (bypass.get()) {
            case "FunTime" -> {
                if (player.isSprinting()) {
                    client.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(player,
                            ClientCommandC2SPacket.Mode.STOP_SPRINTING));
                    resumeSprint = true;
                }
                client.interactionManager.clickSlot(sync, handlerSlot(slot), OFFHAND_BUTTON, SlotActionType.SWAP, player);
                client.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(sync));
                return true;
            }
            case "HolyWorld", "GrimNew" -> {
                boolean grim = bypass.is("GrimNew");
                if (slot >= 9) {
                    // first into the hotbar (an empty slot if there is one), the F swap next tick
                    if (grim && moving(player)) {
                        return false;
                    }
                    int hotbar = emptyHotbar(player);
                    client.interactionManager.clickSlot(sync, slot, hotbar, SlotActionType.SWAP, player);
                    client.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(sync));
                    pendingHotbar = hotbar;
                    return true;
                }
                fSwap(client, player, slot);
                return true;
            }
            case "ReallyWorld" -> {
                boolean hadOffhand = !player.getOffHandStack().isEmpty();
                client.interactionManager.clickSlot(sync, handlerSlot(slot), 0, SlotActionType.PICKUP, player);
                client.interactionManager.clickSlot(sync, OFFHAND_SLOT, 0, SlotActionType.PICKUP, player);
                if (hadOffhand) {
                    cursorReturn = handlerSlot(slot);
                } else {
                    client.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(sync));
                }
                return true;
            }
            default -> {
                client.interactionManager.clickSlot(sync, handlerSlot(slot), OFFHAND_BUTTON, SlotActionType.SWAP, player);
                return true;
            }
        }
    }

    /** The F key: select the hotbar slot, swap hands, select the old slot back (now or next tick). */
    private void fSwap(MinecraftClient client, ClientPlayerEntity player, int hotbar) {
        int old = player.getInventory().getSelectedSlot();
        if (hotbar != old) {
            client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(hotbar));
        }
        client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                BlockPos.ORIGIN, Direction.DOWN));
        // mirror it on the client so the hands show the result right away
        ItemStack off = player.getOffHandStack();
        player.setStackInHand(net.minecraft.util.Hand.OFF_HAND, player.getInventory().getStack(hotbar));
        player.getInventory().setStack(hotbar, off);
        if (hotbar != old) {
            if (bypass.is("GrimNew")) {
                restoreSlot = old;
            } else {
                client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(old));
            }
        }
    }

    private static int emptyHotbar(ClientPlayerEntity player) {
        int selected = player.getInventory().getSelectedSlot();
        for (int i = 8; i >= 0; i--) {
            if (i != selected && player.getInventory().getStack(i).isEmpty()) {
                return i;
            }
        }
        // none empty: the slot right of the selected one, so the weapon in hand stays
        return (selected + 1) % 9;
    }

    /** Continues a multi-tick sequence; true while one was in progress this tick. */
    private boolean finish(MinecraftClient client) {
        ClientPlayerEntity player = client.player;
        if (player == null || client.getNetworkHandler() == null) {
            restoreSlot = -1;
            pendingHotbar = -1;
            resumeSprint = false;
            cursorReturn = -1;
            return false;
        }
        boolean busy = false;
        if (resumeSprint) {
            resumeSprint = false;
            if (player.isSprinting()) {
                client.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(player,
                        ClientCommandC2SPacket.Mode.START_SPRINTING));
            }
        }
        if (restoreSlot >= 0) {
            client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(restoreSlot));
            restoreSlot = -1;
            busy = true;
        }
        if (cursorReturn >= 0) {
            int sync = player.playerScreenHandler.syncId;
            if (!player.playerScreenHandler.getCursorStack().isEmpty()) {
                client.interactionManager.clickSlot(sync, cursorReturn, 0, SlotActionType.PICKUP, player);
            }
            client.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(sync));
            cursorReturn = -1;
            busy = true;
        }
        if (pendingHotbar >= 0) {
            int hotbar = pendingHotbar;
            pendingHotbar = -1;
            if (!player.getInventory().getStack(hotbar).isEmpty()) {
                fSwap(client, player, hotbar);
            }
            busy = true;
        }
        return busy;
    }
}
