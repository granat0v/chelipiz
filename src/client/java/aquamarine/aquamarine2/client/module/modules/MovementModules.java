package aquamarine.aquamarine2.client.module.modules;

import aquamarine.aquamarine2.client.gui.ClickGuiScreen;
import aquamarine.aquamarine2.client.hud.HudEditorScreen;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.setting.BooleanSetting;
import aquamarine.aquamarine2.client.setting.ModeSetting;
import aquamarine.aquamarine2.client.setting.NumberSetting;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public final class MovementModules {
    private MovementModules() {
    }

    // ==================== 1. AUTO SPRINT ====================
    public static final class SprintModule extends Module {
        public final ModeSetting mode = addSetting(new ModeSetting("mode", "Режим", "Mode", 0,
                new ModeSetting.Option("legit", "Обычный", "Legit"),
                new ModeSetting.Option("omni", "Все стороны", "Directional")
        ));

        public SprintModule() {
            super("sprint", "Авто-спринт", "Sprint",
                    "Автоматически поддерживает бег при движении",
                    "Automatically engages sprint while moving",
                    Category.MOVEMENT);
            setEnabledSilent(true, false);
        }

        @Override
        public String hudSuffix() {
            return mode.current().label();
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.world == null) {
                return;
            }
            if (mc.player.isSneaking()
                    || mc.player.horizontalCollision
                    || mc.player.getHungerManager().getFoodLevel() <= 6
                    || mc.player.hasStatusEffect(StatusEffects.BLINDNESS)) {
                return;
            }
            boolean moving = mode.is("omni")
                    ? (mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed()
                       || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed())
                    : mc.options.forwardKey.isPressed();
            if (moving && !mc.player.isUsingItem()) {
                mc.player.setSprinting(true);
            }
        }
    }

    // ==================== 2. GUI MOVE ====================
    public static final class GuiMoveModule extends Module {
        public final BooleanSetting allowJump = addSetting(new BooleanSetting("jump", "Разрешить прыжок", "Allow Jump", true));
        public final BooleanSetting allowSneak = addSetting(new BooleanSetting("sneak", "Разрешить присед", "Allow Sneak", false));
        public final BooleanSetting arrowLook = addSetting(new BooleanSetting("arrow_look", "Поворот стрелками", "Arrow Key Look", true));
        public final NumberSetting lookSpeed = addSetting(new NumberSetting("look_speed", "Скорость поворота", "Look Speed", 110, 40, 240, 10, "°/s")
                .visibleWhen(arrowLook::get));

        public GuiMoveModule() {
            super("gui_move", "Движение в меню", "GuiMove",
                    "Позволяет управлять персонажем в инвентаре и ClickGUI",
                    "Allows movement and camera control inside menus and ClickGUI",
                    Category.MOVEMENT);
            setEnabledSilent(true, false);
        }

        private boolean shouldCaptureMovement() {
            if (mc.currentScreen == null) return false;
            if (mc.currentScreen instanceof ChatScreen
                    || mc.currentScreen instanceof AbstractSignEditScreen
                    || mc.currentScreen instanceof AnvilScreen) {
                return false;
            }
            if (mc.currentScreen instanceof ClickGuiScreen gui && gui.isTypingText()) {
                return false;
            }
            return true;
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.getWindow() == null || !shouldCaptureMovement()) {
                return;
            }
            updateKey(mc.options.forwardKey);
            updateKey(mc.options.backKey);
            updateKey(mc.options.leftKey);
            updateKey(mc.options.rightKey);
            if (allowJump.get()) {
                updateKey(mc.options.jumpKey);
            }
            if (allowSneak.get()) {
                updateKey(mc.options.sneakKey);
            }
        }

        @Override
        public void onRenderFrame(float dt) {
            if (mc.player == null || mc.getWindow() == null || !arrowLook.get() || !shouldCaptureMovement()) {
                return;
            }
            if (!(mc.currentScreen instanceof ClickGuiScreen) && !(mc.currentScreen instanceof HudEditorScreen)) {
                return;
            }
            float step = lookSpeed.floatValue() * dt;
            if (InputUtil.isKeyPressed(mc.getWindow(), GLFW.GLFW_KEY_LEFT)) {
                mc.player.setYaw(mc.player.getYaw() - step);
            }
            if (InputUtil.isKeyPressed(mc.getWindow(), GLFW.GLFW_KEY_RIGHT)) {
                mc.player.setYaw(mc.player.getYaw() + step);
            }
            if (InputUtil.isKeyPressed(mc.getWindow(), GLFW.GLFW_KEY_UP)) {
                mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() - step * 0.75f, -90.0f, 90.0f));
            }
            if (InputUtil.isKeyPressed(mc.getWindow(), GLFW.GLFW_KEY_DOWN)) {
                mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() + step * 0.75f, -90.0f, 90.0f));
            }
        }

        private void updateKey(KeyBinding binding) {
            int code = net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.getBoundKeyOf(binding).getCode();
            if (code > 0) {
                binding.setPressed(InputUtil.isKeyPressed(mc.getWindow(), code));
            }
        }
    }

    // ==================== 3. SAFE BRIDGE (EAGLE) ====================
    public static final class SafeBridgeModule extends Module {
        public final BooleanSetting blocksOnly = addSetting(new BooleanSetting("blocks_only", "Только с блоками", "Blocks Only", true));
        public final NumberSetting minPitch = addSetting(new NumberSetting("min_pitch", "Мин. наклон вниз", "Min Pitch", 65, 30, 85, 1, "°"));

        private boolean forcedSneak = false;

        public SafeBridgeModule() {
            super("safe_bridge", "Помощь строительства", "SafeBridge",
                    "Автоматически приседает на краю блока при строительстве мостов",
                    "Automatically sneaks at block edges while bridging",
                    Category.MOVEMENT);
        }

        @Override
        protected void onDisable() {
            if (forcedSneak && mc.options != null) {
                mc.options.sneakKey.setPressed(false);
                forcedSneak = false;
            }
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.world == null || mc.currentScreen != null) {
                return;
            }
            if (blocksOnly.get() && !(mc.player.getMainHandStack().getItem() instanceof BlockItem)) {
                releaseIfNeeded();
                return;
            }
            if (!mc.player.isOnGround() || mc.player.getPitch() < minPitch.floatValue()) {
                releaseIfNeeded();
                return;
            }

            BlockPos below = BlockPos.ofFloored(mc.player.getX(), mc.player.getY() - 0.5, mc.player.getZ());
            boolean airBelow = mc.world.getBlockState(below).isAir();
            if (airBelow) {
                mc.options.sneakKey.setPressed(true);
                forcedSneak = true;
            } else {
                releaseIfNeeded();
            }
        }

        private void releaseIfNeeded() {
            if (forcedSneak) {
                int code = net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.getBoundKeyOf(mc.options.sneakKey).getCode();
                boolean physicallyHeld = code > 0 && InputUtil.isKeyPressed(mc.getWindow(), code);
                mc.options.sneakKey.setPressed(physicallyHeld);
                forcedSneak = false;
            }
        }
    }

    // ==================== 4. AUTO WALK ====================
    public static final class AutoWalkModule extends Module {
        public final BooleanSetting autoJump = addSetting(new BooleanSetting("auto_jump", "Прыжок у препятствия", "Obstacle Jump", false));

        public AutoWalkModule() {
            super("auto_walk", "Авто-ходьба", "AutoWalk",
                    "Непрерывное движение вперёд без удержания клавиши",
                    "Continuous forward movement without holding W",
                    Category.MOVEMENT);
        }

        @Override
        protected void onDisable() {
            if (mc.options != null) {
                mc.options.forwardKey.setPressed(false);
            }
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.currentScreen != null) {
                return;
            }
            mc.options.forwardKey.setPressed(true);
            if (autoJump.get() && mc.player.horizontalCollision && mc.player.isOnGround()) {
                mc.player.jump();
            }
        }
    }

    // ==================== 5. FAST STOP ====================
    public static final class FastStopModule extends Module {
        public final NumberSetting damping = addSetting(new NumberSetting("damping", "Сила остановки", "Stop Factor", 75, 25, 100, 5, "%"));
        public final BooleanSetting groundOnly = addSetting(new BooleanSetting("ground_only", "Только на земле", "Ground Only", true));

        public FastStopModule() {
            super("fast_stop", "Точная остановка", "FastStop",
                    "Гасит инерцию скольжения при отпускании клавиш движения",
                    "Dampens horizontal drift immediately upon releasing movement keys",
                    Category.MOVEMENT);
        }

        @Override
        public void onTick() {
            if (mc.player == null || (groundOnly.get() && !mc.player.isOnGround())) {
                return;
            }
            if (mc.player.hurtTime > 0) {
                return;
            }
            boolean anyInput = mc.options.forwardKey.isPressed()
                    || mc.options.backKey.isPressed()
                    || mc.options.leftKey.isPressed()
                    || mc.options.rightKey.isPressed();
            if (!anyInput) {
                Vec3d v = mc.player.getVelocity();
                double keep = 1.0 - (damping.get() / 100.0);
                mc.player.setVelocity(v.x * keep, v.y, v.z * keep);
            }
        }
    }
}
