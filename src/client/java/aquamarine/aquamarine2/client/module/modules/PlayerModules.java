package aquamarine.aquamarine2.client.module.modules;

import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.setting.BooleanSetting;
import aquamarine.aquamarine2.client.setting.KeybindSetting;
import aquamarine.aquamarine2.client.setting.NumberSetting;
import aquamarine.aquamarine2.client.util.FriendManager;
import aquamarine.aquamarine2.client.util.I18nClient;
import aquamarine.aquamarine2.mixin.client.MinecraftClientAccessor;
import net.minecraft.block.BlockState;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public final class PlayerModules {
    private PlayerModules() {
    }

    // ==================== 1. MIDDLE CLICK FRIEND ====================
    public static final class MiddleClickFriendModule extends Module {
        public MiddleClickFriendModule() {
            super("mcf", "Друзья по СКМ", "MiddleClickFriend",
                    "Добавляет или удаляет игрока из друзей нажатием колеса мыши",
                    "Adds or removes a player from friends on middle mouse click",
                    Category.PLAYER);
            setEnabledSilent(true, false);
            setShownInArrayList(false);
        }

        public void onMiddleClick() {
            if (!isEnabled() || mc.player == null || mc.currentScreen != null) {
                return;
            }
            if (mc.crosshairTarget instanceof EntityHitResult ehr && ehr.getEntity() instanceof PlayerEntity pe) {
                String playerName = pe.getName().getString();
                boolean added = FriendManager.toggleFriend(playerName);
                NotificationManager.INSTANCE.pushInfo(
                        I18nClient.tr("Список друзей", "Friends"),
                        added
                                ? I18nClient.tr("Добавлен: " + playerName, "Added " + playerName)
                                : I18nClient.tr("Удалён: " + playerName, "Removed " + playerName)
                );
            }
        }
    }

    // ==================== 2. AUTO TOOL ====================
    public static final class AutoToolModule extends Module {
        public final BooleanSetting switchBack = addSetting(new BooleanSetting("switch_back", "Возвращать слот", "Switch Back", true));

        private int previousSlot = -1;

        public AutoToolModule() {
            super("auto_tool", "Авто-инструмент", "AutoTool",
                    "Выбирает наиболее быстрый инструмент при ломании блока",
                    "Selects the fastest hotbar tool while mining a block",
                    Category.PLAYER);
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.world == null || mc.interactionManager == null) {
                return;
            }
            if (mc.interactionManager.isBreakingBlock() && mc.crosshairTarget instanceof BlockHitResult bhr) {
                BlockState state = mc.world.getBlockState(bhr.getBlockPos());
                float bestSpeed = 1.0f;
                int bestSlot = -1;
                for (int i = 0; i < 9; i++) {
                    ItemStack stack = mc.player.getInventory().getStack(i);
                    float speed = stack.getMiningSpeedMultiplier(state);
                    if (speed > bestSpeed) {
                        bestSpeed = speed;
                        bestSlot = i;
                    }
                }
                int current = mc.player.getInventory().getSelectedSlot();
                if (bestSlot != -1 && bestSlot != current) {
                    if (previousSlot == -1) {
                        previousSlot = current;
                    }
                    mc.player.getInventory().setSelectedSlot(bestSlot);
                }
            } else if (previousSlot != -1) {
                if (switchBack.get()) {
                    mc.player.getInventory().setSelectedSlot(previousSlot);
                }
                previousSlot = -1;
            }
        }
    }

    // ==================== 3. FAST PLACE ====================
    public static final class FastPlaceModule extends Module {
        public final NumberSetting delay = addSetting(new NumberSetting("delay", "Задержка ПКМ", "Place Delay", 1, 0, 3, 1, "t"));
        public final BooleanSetting blocksOnly = addSetting(new BooleanSetting("blocks_only", "Только блоки и опыт", "Blocks & XP Only", true));

        public FastPlaceModule() {
            super("fast_place", "Быстрая установка", "FastPlace",
                    "Уменьшает задержку между установкой блоков и бросками",
                    "Reduces right-click item use and block placement cooldown",
                    Category.PLAYER);
        }

        @Override
        public String hudSuffix() {
            return delay.formatValue();
        }

        @Override
        public void onTick() {
            if (mc.player == null) {
                return;
            }
            if (blocksOnly.get()) {
                ItemStack main = mc.player.getMainHandStack();
                ItemStack off = mc.player.getOffHandStack();
                boolean valid = main.getItem() instanceof BlockItem
                        || off.getItem() instanceof BlockItem
                        || main.isOf(Items.EXPERIENCE_BOTTLE)
                        || off.isOf(Items.EXPERIENCE_BOTTLE);
                if (!valid) {
                    return;
                }
            }
            MinecraftClientAccessor acc = (MinecraftClientAccessor) mc;
            if (acc.aquamarine$getItemUseCooldown() > delay.intValue()) {
                acc.aquamarine$setItemUseCooldown(delay.intValue());
            }
        }
    }

    // ==================== 4. AUTO RESPAWN & DEATH COORDS ====================
    public static final class AutoRespawnModule extends Module {
        public final BooleanSetting instantRespawn = addSetting(new BooleanSetting("auto", "Авто-возрождение", "Auto Respawn", true));
        public final BooleanSetting logCoords = addSetting(new BooleanSetting("death_coords", "Запоминать координаты", "Log Death Coords", true));

        private boolean recordedCurrentDeath = false;
        private String lastDeathLocation = "—";

        public AutoRespawnModule() {
            super("auto_respawn", "Возрождение", "AutoRespawn",
                    "Сохраняет координаты смерти и автоматически возрождает",
                    "Saves death coordinates and automatically respawns",
                    Category.PLAYER);
        }

        public String lastDeathLocation() {
            return lastDeathLocation;
        }

        @Override
        public void onTick() {
            if (mc.player == null) {
                return;
            }
            if (mc.currentScreen instanceof DeathScreen) {
                if (!recordedCurrentDeath && logCoords.get()) {
                    lastDeathLocation = String.format("%d, %d, %d",
                            mc.player.getBlockX(), mc.player.getBlockY(), mc.player.getBlockZ());
                    NotificationManager.INSTANCE.pushInfo(
                            I18nClient.tr("Точка смерти", "Death Position"),
                            lastDeathLocation
                    );
                    recordedCurrentDeath = true;
                }
                if (instantRespawn.get()) {
                    mc.player.requestRespawn();
                    mc.setScreen(null);
                }
            } else {
                recordedCurrentDeath = false;
            }
        }
    }

    // ==================== 5. FREELOOK ====================
    public static final class FreelookModule extends Module {
        public final NumberSetting sensitivity = addSetting(new NumberSetting("sensitivity", "Чувствительность", "Sensitivity", 1.0, 0.3, 2.5, 0.1, "x"));

        private float cameraYaw = 0.0f;
        private float cameraPitch = 0.0f;
        private Perspective savedPerspective = Perspective.FIRST_PERSON;

        public FreelookModule() {
            super("freelook", "Свободный обзор", "Freelook",
                    "Круговой обзор камеры от третьего лица без смены курса",
                    "360-degree third-person camera orbit without altering movement yaw",
                    Category.PLAYER, GLFW.GLFW_KEY_LEFT_ALT, KeybindSetting.BindMode.HOLD);
            setShownInArrayList(false);
        }

        @Override
        protected void onEnable() {
            if (mc.player != null && mc.options != null) {
                cameraYaw = mc.player.getYaw();
                cameraPitch = mc.player.getPitch();
                savedPerspective = mc.options.getPerspective();
                mc.options.setPerspective(Perspective.THIRD_PERSON_BACK);
            }
        }

        @Override
        protected void onDisable() {
            if (mc.options != null && savedPerspective != null) {
                mc.options.setPerspective(savedPerspective);
            }
        }

        public void consumeMouseDelta(double dx, double dy) {
            cameraYaw += (float) (dx * 0.15 * sensitivity.get());
            cameraPitch = MathHelper.clamp(cameraPitch + (float) (dy * 0.15 * sensitivity.get()), -89.5f, 89.5f);
        }

        public float cameraYaw() {
            return cameraYaw;
        }

        public float cameraPitch() {
            return cameraPitch;
        }
    }
}
