#!/usr/bin/env python3
"""Собирает страницу процесса «ClickGUI в живой игре» (колонки категорий).

Источник — PNG из `captures/` (их коммитит воркфлоу live-capture с
commit_captures=true). Скрипт копирует только кадры ClickGUI в `shots/`
и пишет `gallery-data.js` с подписями. Запуск из корня репозитория:

    python3 process/clickgui-live/build.py
"""
from __future__ import annotations

import json
import shutil
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
HERE = Path(__file__).resolve().parent
CAPTURES = ROOT / "captures"
SHOTS = HERE / "shots"

# (файл, заголовок, описание)
SCENES: list[tuple[str, str, str, str]] = [
    ("window", "clickgui_folders", "Колонки категорий",
     "ClickGUI на английском: вертикальные колонки «Search», Combat, Movement, Visuals, Player, Client "
     "с закруглёнными углами и шапкой-плашкой, строки модулей по 20 логических пикселей. При открытии "
     "каждую колонку накрывает лист цвета темы и выгорает шейдером (kind 23), открывая готовую колонку."),
    ("window", "clickgui_popup", "Настройки под строкой (лист вниз)",
     "Клик по Chams включил модуль и сразу разложил настройки под строкой: «бумага» растёт вниз от строки, "
     "слайдеры получили тонкий трек, булевы — свитч 28×15 на акцентной подложке, у режимов шеврон."),
    ("window", "clickgui_popup_right", "Настройки в колонке «Player» (лист вверх)",
     "Refill — строка вверху колонки, лист раскрывается вниз; в нижней части колонки лист растёт вверх "
     "и висит над строками, не сдвигая поток. Прокрутка держит модуль на виду."),
    ("menu", "clickgui_module_menu", "Меню модуля",
     "ПКМ по строке модуля: Bind key, Reset, Turn on/off, Hide from folder — одно меню с разделителем."),
    ("menu", "clickgui_folder_menu", "Меню колонки",
     "ПКМ по шапке Visuals: единственный пункт «Show hidden (2)» — включение всего сразу живёт на строке, а не в меню."),
    ("menu", "clickgui_search", "Поиск по всем колонкам",
     "Запрос «esp»: колонки фильтруются разом, панель Search собирает четыре совпадения, вверху — «4 found»."),
    ("pages", "clickgui_page_interface", "Настройки · Interface",
     "Модалка из шестерёнки в шапке Client: пилюльная рейка страниц и секции с иконкой и подписью — "
     "Material (меню и HUD, размытие, преломление, кромка, дымка), ClickGUI, Commands."),
    ("pages", "clickgui_page_themes", "Настройки · Themes",
     "Каталог тем плиткой: обложка, акцент и название; активная тема обведена акцентом."),
    ("pages", "clickgui_page_ambience", "Настройки · Ambience",
     "Новая страница атмосферы: мастер-свитч «World ambience» и десять слоёв — Sky & light, Snow & frost, "
     "Season & leaves, Blood flowers, Rain & wind, Wet ground, Lightning, Air particles, Cinema grading, "
     "Event bursts; у каждого свои свитч, счётчик настроек и раскрытие."),
    ("pages", "clickgui_page_configs", "Настройки · Configs",
     "Сохранённые конфиги клиента, поле нового имени и кнопка Create."),
    ("pages", "clickgui_page_accounts", "Настройки · Accounts",
     "Карточка текущего аккаунта, добавление по нику, поиск по списку и активный аккаунт."),
    ("pages", "clickgui_page_keys", "Настройки · Keys",
     "Все бинды на мышь и клавиатуру одним списком; пустое состояние подсказывает, как назначить бинд."),
    ("pages", "clickgui_bind_modal", "Модалка бинда",
     "Захват клавиши для Drops: левая кнопка занята, Esc отменяет, Reset очищает бинд."),
]


def main() -> int:
    SHOTS.mkdir(parents=True, exist_ok=True)
    items = []
    for group, name, title, description in SCENES:
        source = CAPTURES / f"{name}.png"
        if source.is_file():
            shutil.copy2(source, SHOTS / source.name)
        if (SHOTS / source.name).is_file():
            items.append({
                "id": name,
                "group": group,
                "title": title,
                "description": description,
                "image": f"shots/{name}.png",
            })
    payload = json.dumps(items, ensure_ascii=False, indent=2)
    (HERE / "gallery-data.js").write_text(f"window.CLICKGUI_SHOTS = {payload};\n", encoding="utf-8")
    print(f"shots: {len(items)} из {len(SCENES)}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
