package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;

import java.util.ArrayList;
import java.util.List;

/**
 * Module registry. Apart from Sprint and ClickGui these modules only carry settings:
 * they exist to exercise the interface until real features are implemented.
 */
public final class Modules {
    private Modules() {
    }

    public static List<Module> create() {
        List<Module> list = new ArrayList<>();

        list.add(new Placeholder("KillAura", "Атакует ближайшую цель в радиусе", Category.COMBAT) {{
            ModeSetting mode = add(new ModeSetting("Режим", "Одна цель", "Одна цель", "Переключение", "Несколько"));
            add(new NumberSetting("Радиус", 3.6, 2.5, 6.0, 0.1, " бл."));
            add(new NumberSetting("Цели за раз", 2, 2, 6, 1).visibleWhen(() -> mode.is("Несколько")));
            add(new MultiSetting("Цели", List.of("Игроки", "Мобы", "Животные", "Невидимые"), "Игроки", "Мобы"));
            add(new BoolSetting("Сквозь стены", false));
            add(new ModeSetting("Сортировка", "Дистанция", "Дистанция", "Здоровье", "Угол"));
        }});
        list.add(new Placeholder("Velocity", "Уменьшает отбрасывание", Category.COMBAT) {{
            add(new NumberSetting("По горизонтали", 0, 0, 100, 1, "%"));
            add(new NumberSetting("По вертикали", 0, 0, 100, 1, "%"));
            add(new BoolSetting("Только в бою", false));
        }});
        list.add(new Placeholder("AutoTotem", "Держит тотем во второй руке", Category.COMBAT) {{
            add(new NumberSetting("Порог здоровья", 8, 1, 20, 0.5));
            add(new BoolSetting("Учитывать падение", true));
        }});
        list.add(new Placeholder("Criticals", "Наносит критические удары без прыжка", Category.COMBAT) {{
            add(new ModeSetting("Способ", "Пакеты", "Пакеты", "Прыжок", "Мини-прыжок"));
        }});

        list.add(new Sprint());
        list.add(new Placeholder("Speed", "Быстрее перемещение по земле", Category.MOVEMENT) {{
            ModeSetting mode = add(new ModeSetting("Режим", "Strafe", "Strafe", "Ground", "Vanilla"));
            add(new NumberSetting("Скорость", 1.25, 1.0, 3.0, 0.05, "x"));
            add(new BoolSetting("Автопрыжок", true).visibleWhen(() -> mode.is("Strafe")));
        }});
        list.add(new Placeholder("NoSlow", "Не замедляет при использовании предметов", Category.MOVEMENT) {{
            add(new MultiSetting("Предметы", List.of("Еда", "Щит", "Лук", "Зелья"), "Еда", "Щит"));
        }});

        list.add(new Placeholder("ESP", "Подсвечивает сущности сквозь блоки", Category.VISUALS) {{
            add(new ModeSetting("Стиль", "Контур", "Контур", "Блок", "Углы"));
            add(new ColorSetting("Цвет игроков", 0xFF62E6C4, true));
            add(new ColorSetting("Цвет мобов", 0xCCF2B04C, true));
            add(new NumberSetting("Толщина линии", 1.5, 0.5, 4, 0.25));
        }});
        list.add(new Placeholder("Fullbright", "Убирает темноту", Category.VISUALS) {{
            add(new NumberSetting("Яркость", 100, 0, 100, 1, "%"));
        }});
        list.add(new Placeholder("Nametags", "Крупные ники с бронёй и здоровьем", Category.VISUALS) {{
            add(new NumberSetting("Масштаб", 1.0, 0.5, 2.0, 0.05, "x"));
            add(new BoolSetting("Показывать броню", true));
            add(new BoolSetting("Показывать пинг", false));
        }});
        list.add(new Placeholder("Crosshair", "Свой прицел вместо ванильного", Category.VISUALS) {{
            add(new NumberSetting("Размер", 6, 2, 16, 1, " px"));
            add(new NumberSetting("Зазор", 2, 0, 8, 1, " px"));
            add(new ColorSetting("Цвет", 0xFFFFFFFF, true));
        }});

        list.add(new Placeholder("AutoTool", "Берёт подходящий инструмент", Category.PLAYER) {{
            add(new BoolSetting("Возвращать слот", true));
        }});
        list.add(new Placeholder("FastPlace", "Убирает задержку установки блоков", Category.PLAYER) {{
            add(new NumberSetting("Задержка", 0, 0, 4, 1, " т."));
        }});
        list.add(new Placeholder("NoFall", "Отменяет урон от падения", Category.PLAYER) {{
            add(new ModeSetting("Режим", "Пакет", "Пакет", "Ведро"));
        }});

        list.add(new Placeholder("Timer", "Меняет скорость игрового времени", Category.WORLD) {{
            add(new NumberSetting("Множитель", 1.0, 0.1, 5.0, 0.05, "x"));
        }});
        list.add(new Placeholder("Weather", "Локально меняет погоду и время", Category.WORLD) {{
            add(new ModeSetting("Погода", "Ясно", "Ясно", "Дождь", "Гроза"));
            add(new NumberSetting("Время", 6000, 0, 24000, 100));
        }});

        list.add(new ClickGuiModule());
        list.add(new Placeholder("Hud", "Элементы интерфейса поверх игры", Category.CLIENT) {{
            add(new MultiSetting("Элементы", List.of("Список модулей", "Координаты", "FPS", "Пинг"), "Список модулей", "FPS"));
        }});
        return list;
    }

    /** Module without behavior yet. */
    private static class Placeholder extends Module {
        Placeholder(String name, String description, Category category) {
            super(name, description, category);
        }
    }
}
