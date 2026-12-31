package zombie.client.module.impl;

import zombie.client.ui.menu.HudEditorScreen;
import zombie.client.aqua.hud.HudManager;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.ActionSetting;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ElementGroupSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;

/**
 * Client-themed frosted-glass HUD module with global scale and compact expandable per-element functional settings.
 */
public final class Hud extends Module {
    public static final Hud INSTANCE = new Hud();

    // Global HUD Scale
    public final NumberSetting hudScale;

    // 1. Dynamic Island + Borderless Side Text + BossBar
    public final BoolSetting showIsland;
    public final BoolSetting islandWatermark;
    public final BoolSetting islandClientName;
    public final BoolSetting islandFps;
    public final BoolSetting islandTime;
    public final BoolSetting islandPing;
    public final BoolSetting islandBossBar;
    public final ElementGroupSetting islandGroup;

    // 2. Real OS MediaPlayer (with Under-Island mode)
    public final BoolSetting showMedia;
    public final ModeSetting mediaPlacement;
    public final BoolSetting headerMedia;
    public final BoolSetting mediaControls;
    public final BoolSetting mediaDynamicAccent;
    public final ElementGroupSetting mediaGroup;

    // 3. Target HUD (with 3D entity model & distance toggle)
    public final BoolSetting showTarget;
    public final BoolSetting headerTarget;
    public final BoolSetting target3dModel;
    public final BoolSetting targetShowDistance;
    public final BoolSetting targetShowEquipment;
    public final ElementGroupSetting targetGroup;

    // 4. Potions (minimalist + hides vanilla top-right icons)
    public final BoolSetting showPotions;
    public final BoolSetting headerPotions;
    public final BoolSetting potionsCompact;
    public final BoolSetting potionsScarletBad;
    public final ElementGroupSetting potionsGroup;

    // 5. Cooldowns
    public final BoolSetting showCooldowns;
    public final BoolSetting headerCooldowns;
    public final BoolSetting cooldownsBar;
    public final ElementGroupSetting cooldownsGroup;

    // 6. Inventory
    public final BoolSetting showInventory;
    public final BoolSetting headerInventory;
    public final BoolSetting inventoryCellBg;
    public final ElementGroupSetting inventoryGroup;

    // 7. Keybinds
    public final BoolSetting showKeybinds;
    public final BoolSetting headerKeybinds;
    public final ElementGroupSetting keybindsGroup;

    // 8. Compact Texture-Tight Armor
    public final BoolSetting showArmor;
    public final ModeSetting armorOrientation;
    public final BoolSetting armorDurabilityBar;
    public final ElementGroupSetting armorGroup;

    // 9. ArrayList
    public final BoolSetting showArrayList;
    public final ModeSetting arraySort;
    public final BoolSetting arrayLowercase;
    public final BoolSetting arrayAccentBar;
    public final BoolSetting arrayHideRender;
    public final ElementGroupSetting arrayListGroup;

    // 10. Custom Headerless Hotbar
    public final BoolSetting showHotbar;
    public final NumberSetting hotbarAnimSpeed;
    public final BoolSetting hotbarOffhand;
    public final BoolSetting hotbarSlotCells;
    public final ElementGroupSetting hotbarGroup;

    // 11. Fixed Bottom-Corner Speed + XYZ (headerless, non-draggable, lifts on chat)
    public final BoolSetting showBottomInfo;
    public final ModeSetting bottomCorner;
    public final BoolSetting bottomShowSpeed;
    public final BoolSetting bottomShowNether;
    public final BoolSetting bottomShowDir;
    public final ElementGroupSetting bottomInfoGroup;

    // 12. Minimalist Notifications HUD Element
    public final BoolSetting showNotifications;
    public final ModeSetting notifPlacement;
    public final NumberSetting notifDuration;
    public final BoolSetting notifProgressBar;
    public final BoolSetting notifModules;
    public final BoolSetting notifTotems;
    public final BoolSetting notifLowArmor;
    public final BoolSetting notifPotions;
    public final BoolSetting notifSound;
    public final ElementGroupSetting notificationsGroup;

    // Layout Actions
    public final ActionSetting openHudEditor;
    public final ActionSetting resetHudPositions;

    private Hud() {
        super("HUD", "Информационные панели клиента с компактной настройкой", Category.VISUALS);
        enabledByDefault();

        hudScale = add(new NumberSetting("Масштаб HUD", 100.0f, 70.0f, 140.0f, 5.0f, "%"));

        // 1. Island
        showIsland = new BoolSetting("Island", true);
        islandWatermark = new BoolSetting("Логотип A", true);
        islandClientName = new BoolSetting("Название клиента", true);
        islandFps = new BoolSetting("Счетчик FPS", true);
        islandTime = new BoolSetting("Время слева", true);
        islandPing = new BoolSetting("Пинг справа", true);
        islandBossBar = new BoolSetting("Боссбар в островке", true);
        islandGroup = add(new ElementGroupSetting(
                "grp_island", "Island", "zombie_logo", showIsland,
                islandWatermark, islandClientName, islandFps, islandTime, islandPing, islandBossBar
        ));

        // 2. MediaPlayer
        showMedia = new BoolSetting("MediaPlayer", true);
        mediaPlacement = new ModeSetting("Расположение", "Под островком", "Под островком", "Свободно");
        headerMedia = (BoolSetting) new BoolSetting("Заголовок медиа", true)
                .visibleWhen(() -> mediaPlacement.is("Свободно"));
        mediaControls = new BoolSetting("Кнопки управления", true);
        mediaDynamicAccent = new BoolSetting("Оттенок обложки", true);
        mediaGroup = add(new ElementGroupSetting(
                "grp_media", "MediaPlayer", "music", showMedia,
                mediaPlacement, headerMedia, mediaControls, mediaDynamicAccent
        ));

        // 3. Target HUD
        showTarget = new BoolSetting("Target HUD", true);
        headerTarget = new BoolSetting("Заголовок цели", true);
        target3dModel = new BoolSetting("3D модель цели", true);
        targetShowDistance = new BoolSetting("Дистанция до цели", true);
        targetShowEquipment = new BoolSetting("Экипировка цели", true);
        targetGroup = add(new ElementGroupSetting(
                "grp_target", "Target HUD", "crosshair", showTarget,
                headerTarget, target3dModel, targetShowDistance, targetShowEquipment
        ));

        // 4. Potions
        showPotions = new BoolSetting("Potions", true);
        headerPotions = new BoolSetting("Заголовок зелий", true);
        potionsCompact = new BoolSetting("Минималистичный вид", true);
        potionsScarletBad = new BoolSetting("Алый для негативных", true);
        potionsGroup = add(new ElementGroupSetting(
                "grp_potions", "Potions", "flask", showPotions,
                headerPotions, potionsCompact, potionsScarletBad
        ));

        // 5. Cooldowns
        showCooldowns = new BoolSetting("Cooldowns", true);
        headerCooldowns = new BoolSetting("Заголовок кулдаунов", true);
        cooldownsBar = new BoolSetting("Полоса таймера", true);
        cooldownsGroup = add(new ElementGroupSetting(
                "grp_cooldowns", "Cooldowns", "timer", showCooldowns,
                headerCooldowns, cooldownsBar
        ));

        // 6. Inventory
        showInventory = new BoolSetting("Inventory", true);
        headerInventory = new BoolSetting("Заголовок инвентаря", true);
        inventoryCellBg = new BoolSetting("Фон ячеек", true);
        inventoryGroup = add(new ElementGroupSetting(
                "grp_inventory", "Inventory", "package_box", showInventory,
                headerInventory, inventoryCellBg
        ));

        // 7. Keybinds
        showKeybinds = new BoolSetting("Keybinds", true);
        headerKeybinds = new BoolSetting("Заголовок клавиш", true);
        keybindsGroup = add(new ElementGroupSetting(
                "grp_keybinds", "Keybinds", "keyboard", showKeybinds,
                headerKeybinds
        ));

        // 8. Armor (compact around item textures)
        showArmor = new BoolSetting("Armor", true);
        armorOrientation = new ModeSetting("Ориентация", "Горизонтально", "Горизонтально", "Вертикально");
        armorDurabilityBar = new BoolSetting("Шкала прочности", true);
        armorGroup = add(new ElementGroupSetting(
                "grp_armor", "Armor", "shield", showArmor,
                armorOrientation, armorDurabilityBar
        ));

        // 9. ArrayList
        showArrayList = new BoolSetting("ArrayList", true);
        arraySort = new ModeSetting("Сортировка", "По длине", "По длине", "По алфавиту");
        arrayLowercase = new BoolSetting("Строчный регистр", false);
        arrayAccentBar = new BoolSetting("Боковая линия", true);
        arrayHideRender = new BoolSetting("Скрыть Визуалы", false);
        arrayListGroup = add(new ElementGroupSetting(
                "grp_arraylist", "ArrayList", "list", showArrayList,
                arraySort, arrayLowercase, arrayAccentBar, arrayHideRender
        ));

        // 10. Hotbar (headerless, smooth fast slot spring)
        showHotbar = new BoolSetting("Hotbar", true);
        hotbarAnimSpeed = new NumberSetting("Скорость слота", 1.0f, 0.6f, 1.8f, 0.1f, "x");
        hotbarOffhand = new BoolSetting("Слот второй руки", true);
        hotbarSlotCells = new BoolSetting("Подложка слотов", false);
        hotbarGroup = add(new ElementGroupSetting(
                "grp_hotbar", "Hotbar", "layers", showHotbar,
                hotbarAnimSpeed, hotbarOffhand, hotbarSlotCells
        ));

        // 11. Bottom Speed + XYZ Info Bar (replaces Session & Coords, headerless & non-draggable)
        showBottomInfo = new BoolSetting("Скорость и XYZ", true);
        bottomCorner = new ModeSetting("Угол экрана", "Слева", "Слева", "Справа");
        bottomShowSpeed = new BoolSetting("Скорость движения", true);
        bottomShowNether = new BoolSetting("Коорд. Незера", true);
        bottomShowDir = new BoolSetting("Направление", true);
        bottomInfoGroup = add(new ElementGroupSetting(
                "grp_bottom_info", "Скорость и XYZ", "navigation", showBottomInfo,
                bottomCorner, bottomShowSpeed, bottomShowNether, bottomShowDir
        ));

        // 12. Minimalist Notifications
        showNotifications = new BoolSetting("Notifications", true);
        notifPlacement = new ModeSetting("Позиция", "Справа внизу",
                "Справа внизу", "Сверху справа", "Под островком", "Свободно");
        notifDuration = new NumberSetting("Длительность", 2.5f, 1.0f, 5.0f, 0.5f, " с");
        notifProgressBar = new BoolSetting("Полоска времени", true);
        notifModules = new BoolSetting("Модули и бинды", true);
        notifTotems = new BoolSetting("Потеря тотема", true);
        notifLowArmor = new BoolSetting("Поломка брони", true);
        notifPotions = new BoolSetting("Истечение зелий", false);
        notifSound = new BoolSetting("Тихий звук", false);
        notificationsGroup = add(new ElementGroupSetting(
                "grp_notifications", "Notifications", "bell", showNotifications,
                notifPlacement, notifDuration, notifProgressBar,
                notifModules, notifTotems, notifLowArmor, notifPotions, notifSound
        ));

        // Layout Editor & Reset
        openHudEditor = add(new ActionSetting("Редактор позиций HUD", 0, "move", () -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc != null) {
                mc.setScreen(new HudEditorScreen(mc.currentScreen));
            }
        }));
        resetHudPositions = add(new ActionSetting("Сбросить позиции HUD", 0, "rotate_ccw", () ->
                HudManager.INSTANCE.resetAllPositions()
        ));
    }
}
