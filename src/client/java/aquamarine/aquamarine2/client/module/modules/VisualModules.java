package aquamarine.aquamarine2.client.module.modules;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.setting.BooleanSetting;
import aquamarine.aquamarine2.client.setting.ColorSetting;
import aquamarine.aquamarine2.client.setting.KeybindSetting;
import aquamarine.aquamarine2.client.setting.ModeSetting;
import aquamarine.aquamarine2.client.setting.NumberSetting;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.ColorUtil;
import aquamarine.aquamarine2.client.util.FriendManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import org.lwjgl.glfw.GLFW;

public final class VisualModules {
    private VisualModules() {
    }

    // ==================== 1. FULLBRIGHT ====================
    public static final class FullbrightModule extends Module {
        public final ModeSetting mode = addSetting(new ModeSetting("mode", "Способ", "Method", 0,
                new ModeSetting.Option("gamma", "Гамма", "Gamma"),
                new ModeSetting.Option("night_vision", "Ночное зрение", "Night Vision")
        ));

        private boolean appliedPotion = false;

        public FullbrightModule() {
            super("fullbright", "Полная яркость", "Fullbright",
                    "Равномерно освещает тёмные участки и пещеры",
                    "Illuminates caves and dark environments uniformly",
                    Category.VISUALS);
        }

        public boolean isGammaBoostActive() {
            return isEnabled() && mode.is("gamma");
        }

        @Override
        protected void onDisable() {
            if (appliedPotion && mc.player != null) {
                mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
                appliedPotion = false;
            }
        }

        @Override
        public void onTick() {
            if (mc.player == null) {
                return;
            }
            if (mode.is("night_vision")) {
                mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 420, 0, false, false, false));
                appliedPotion = true;
            } else if (appliedPotion) {
                mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
                appliedPotion = false;
            }
        }

        @Override
        public String hudSuffix() {
            return mode.current().label();
        }
    }

    // ==================== 2. ZOOM ====================
    public static final class ZoomModule extends Module {
        public final NumberSetting baseZoom = addSetting(new NumberSetting("magnification", "Кратность", "Magnification", 4.0, 1.5, 14.0, 0.5, "x"));
        public final BooleanSetting scrollAdjust = addSetting(new BooleanSetting("scroll", "Колесо мыши", "Scroll Adjust", true));
        public final BooleanSetting smoothTransition = addSetting(new BooleanSetting("smooth", "Плавный переход", "Smooth Transition", true));

        private float currentFactor = 1.0f;
        private float scrollMultiplier = 1.0f;

        public ZoomModule() {
            super("zoom", "Приближение", "Zoom",
                    "Плавное приближение камеры с регулировкой колесом мыши",
                    "Smooth optical camera zoom with scroll-wheel adjustment",
                    Category.VISUALS, GLFW.GLFW_KEY_C, KeybindSetting.BindMode.HOLD);
            setShownInArrayList(false);
        }

        @Override
        protected void onEnable() {
            scrollMultiplier = 1.0f;
        }

        public boolean onScroll(double vertical) {
            if (!isEnabled() || !scrollAdjust.get() || mc.currentScreen != null) {
                return false;
            }
            if (vertical > 0) {
                scrollMultiplier = Math.min(4.0f, scrollMultiplier * 1.15f);
            } else if (vertical < 0) {
                scrollMultiplier = Math.max(0.35f, scrollMultiplier / 1.15f);
            }
            return true;
        }

        public void updateAnimation(float dt) {
            float target = isEnabled() ? Math.max(1.1f, baseZoom.floatValue() * scrollMultiplier) : 1.0f;
            if (smoothTransition.get()) {
                currentFactor = Anim.damp(currentFactor, target, 14.0f, dt);
            } else {
                currentFactor = target;
            }
        }

        public float applyFov(float vanillaFov) {
            if (currentFactor <= 1.005f) {
                return vanillaFov;
            }
            return Math.max(8.0f, vanillaFov / currentFactor);
        }

        public float currentFactor() {
            return currentFactor;
        }
    }

    // ==================== 3. VIEW MODEL ====================
    public static final class ViewModelModule extends Module {
        public final NumberSetting mainX = addSetting(new NumberSetting("main_x", "Правая рука X", "Main Hand X", 0.12, -1.0, 1.0, 0.02, ""));
        public final NumberSetting mainY = addSetting(new NumberSetting("main_y", "Правая рука Y", "Main Hand Y", -0.08, -1.0, 1.0, 0.02, ""));
        public final NumberSetting mainZ = addSetting(new NumberSetting("main_z", "Правая рука Z", "Main Hand Z", -0.14, -1.2, 0.8, 0.02, ""));
        public final NumberSetting scale = addSetting(new NumberSetting("scale", "Масштаб предмета", "Item Scale", 0.88, 0.4, 1.5, 0.02, "x"));
        public final NumberSetting offY = addSetting(new NumberSetting("off_y", "Левая рука Y", "Offhand Y", -0.06, -1.0, 1.0, 0.02, ""));

        public ViewModelModule() {
            super("view_model", "Позиция рук", "ViewModel",
                    "Настройка положения и масштаба предметов от первого лица",
                    "Customizes first-person held item position and scale",
                    Category.VISUALS);
        }
    }

    // ==================== 4. NO HURT CAM ====================
    public static final class NoHurtCamModule extends Module {
        public final NumberSetting factor = addSetting(new NumberSetting("factor", "Сила покачивания", "Shake Intensity", 0, 0, 100, 5, "%"));

        public NoHurtCamModule() {
            super("no_hurt_cam", "Без тряски урона", "NoHurtCam",
                    "Убирает или ослабляет наклон экрана при получении урона",
                    "Removes or reduces camera tilt when taking damage",
                    Category.VISUALS);
        }

        @Override
        public String hudSuffix() {
            return factor.formatValue();
        }
    }

    // ==================== 5. CLEAN OVERLAY ====================
    public static final class CleanOverlayModule extends Module {
        public final BooleanSetting hideFire = addSetting(new BooleanSetting("no_fire", "Скрыть огонь на экране", "Hide Fire Overlay", false));
        public final NumberSetting fireOffset = addSetting(new NumberSetting("fire_offset", "Опустить огонь", "Lower Fire Y", -0.28, -0.6, 0.0, 0.02, "")
                .visibleWhen(() -> !hideFire.get()));
        public final BooleanSetting hideUnderwater = addSetting(new BooleanSetting("no_water", "Скрыть текстуру воды", "Clean Underwater", true));
        public final BooleanSetting noNausea = addSetting(new BooleanSetting("no_nausea", "Убрать тошноту", "Remove Nausea", true));

        public CleanOverlayModule() {
            super("clean_overlay", "Чистый экран", "CleanOverlay",
                    "Убирает помехи обзора от огня, воды и эффектов искажения",
                    "Removes intrusive fire, underwater, and distortion overlays",
                    Category.VISUALS);
        }

        @Override
        public void onTick() {
            if (noNausea.get() && mc.player != null && mc.player.hasStatusEffect(StatusEffects.NAUSEA)) {
                mc.player.removeStatusEffect(StatusEffects.NAUSEA);
            }
        }
    }

    // ==================== 6. TIME CHANGER ====================
    public static final class TimeChangerModule extends Module {
        public final ModeSetting preset = addSetting(new ModeSetting("preset", "Время суток", "Time Preset", 2,
                new ModeSetting.Option("dawn", "Рассвет", "Dawn"),
                new ModeSetting.Option("noon", "Полдень", "Noon"),
                new ModeSetting.Option("sunset", "Закат", "Sunset"),
                new ModeSetting.Option("midnight", "Полночь", "Midnight"),
                new ModeSetting.Option("custom", "Своё", "Custom")
        ));
        public final NumberSetting customTime = addSetting(new NumberSetting("custom_time", "Тики суток", "World Time", 13000, 0, 24000, 250, "")
                .visibleWhen(() -> preset.is("custom")));

        public TimeChangerModule() {
            super("time_changer", "Смена времени", "TimeChanger",
                    "Локально меняет время суток и освещение неба",
                    "Overrides client-side time of day and sky lighting",
                    Category.VISUALS);
        }

        public long targetTime() {
            return switch (preset.current().id()) {
                case "dawn" -> 23200L;
                case "noon" -> 6000L;
                case "sunset" -> 12750L;
                case "midnight" -> 18000L;
                default -> customTime.intValue();
            };
        }
    }

    // ==================== 7. CUSTOM CROSSHAIR ====================
    public static final class CrosshairModule extends Module {
        public final NumberSetting size = addSetting(new NumberSetting("size", "Длина штриха", "Line Length", 4.5, 1.5, 12.0, 0.5, "px"));
        public final NumberSetting gap = addSetting(new NumberSetting("gap", "Зазор", "Center Gap", 2.5, 0.0, 10.0, 0.5, "px"));
        public final NumberSetting thickness = addSetting(new NumberSetting("thickness", "Толщина", "Thickness", 1.5, 1.0, 4.0, 0.25, "px"));
        public final BooleanSetting centerDot = addSetting(new BooleanSetting("dot", "Точка в центре", "Center Dot", true));
        public final BooleanSetting dynamicGap = addSetting(new BooleanSetting("dynamic", "Динамика отката", "Cooldown Expand", true));
        public final BooleanSetting useThemeColor = addSetting(new BooleanSetting("theme_color", "Цвет темы", "Use Theme Accent", true));
        public final ColorSetting customColor = addSetting(new ColorSetting("color", "Свой цвет", "Custom Color", ColorUtil.rgb(240, 248, 255), true)
                .visibleWhen(() -> !useThemeColor.get()));

        public CrosshairModule() {
            super("crosshair", "Кастомный прицел", "Crosshair",
                    "Чёткий векторный прицел на шейдере с индикацией отката",
                    "Crisp SDF vector crosshair with dynamic cooldown feedback",
                    Category.VISUALS);
        }
    }

    // ==================== 8. ENTITY ESP (SHADER OUTLINE) ====================
    public static final class EntityEspModule extends Module {
        public final BooleanSetting players = addSetting(new BooleanSetting("players", "Игроки", "Players", true));
        public final BooleanSetting hostiles = addSetting(new BooleanSetting("hostiles", "Враждебные мобы", "Hostile Mobs", false));
        public final BooleanSetting passives = addSetting(new BooleanSetting("passives", "Мирные мобы", "Passive Mobs", false));
        public final BooleanSetting useThemeAccent = addSetting(new BooleanSetting("theme_color", "Цвет темы", "Theme Accent", true));
        public final ColorSetting playerColor = addSetting(new ColorSetting("player_col", "Цвет игроков", "Player Color", ColorUtil.rgb(62, 214, 196), false)
                .visibleWhen(() -> !useThemeAccent.get()));

        public EntityEspModule() {
            super("entity_esp", "Контуры сущностей", "EntityESP",
                    "Шейдерная подсветка контуров игроков, друзей и мобов",
                    "GPU silhouette outline highlighting for players, friends, and mobs",
                    Category.VISUALS);
        }

        public boolean shouldHighlight(Entity entity) {
            if (!isEnabled() || entity == null || entity == mc.player || !entity.isAlive()) {
                return false;
            }
            if (entity instanceof PlayerEntity) return players.get();
            if (entity instanceof Monster) return hostiles.get();
            if (entity instanceof AnimalEntity) return passives.get();
            return false;
        }

        public int resolveColor(Entity entity, ClientTheme theme) {
            if (entity instanceof PlayerEntity pe) {
                if (FriendManager.isFriend(pe.getName().getString())) {
                    return 0x3EE8A5;
                }
                return (useThemeAccent.get() ? theme.accent1() : playerColor.get()) & 0xFFFFFF;
            }
            if (entity instanceof Monster) {
                return 0xF06A6A;
            }
            return 0x7AD9B8;
        }
    }
}
