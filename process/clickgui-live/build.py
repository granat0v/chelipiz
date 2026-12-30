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

# (group, file, title, description)
SCENES: list[tuple[str, str, str, str]] = [
    ("window", "clickgui_main", "Колонки категорий",
     "ClickGUI на английском из живого прогона: шесть колонок со шапкой-плашкой — Search, Combat, "
     "Movement, Visuals, Player, Client; строки модулей по 20 логических пикселей, включённые "
     "помечены акцентной чертой слева, рядом с именем — бинд."),
    ("window", "clickgui_folders", "Лист настроек под строкой",
     "Клик по Halo включил модуль и разложил лист настроек прямо под строкой: «бумага» растёт вниз "
     "от строки, слайдеры с тонким треком, у режимов шеврон, набор — чипы."),
    ("window", "clickgui_popup", "Настройки ESP: чипы и слайдеры",
     "Тот же лист у ESP: чипы «Types» и «Targets», размер, свечение — всё в одной бумажной карточке "
     "под строкой, без отдельного окна."),
    ("window", "clickgui_popup_right", "Настройки в колонке Player",
     "Колонка Player: Refill, Replay, Sounds, AutoEat, Friends и AutoTool — лист раскрывается в своей "
     "колонке; у нижней строки он растёт вверх, не толкая список."),
    ("menu", "clickgui_module_menu", "Меню модуля",
     "ПКМ по строке модуля: назначить клавишу, сбросить настройки, включить/выключить, скрыть из колонки."),
    ("menu", "clickgui_folder_menu", "Меню колонки",
     "ПКМ по шапке колонки: включить всё, выключить всё, показать скрытые."),
    ("menu", "clickgui_search", "Поиск по всем колонкам",
     "Запрос «esp»: колонки фильтруются разом, панель Search собирает четыре совпадения, вверху — «4 found»."),
    ("pages", "clickgui_page_interface", "Настройки · Interface",
     "Модалка из шестерёнки в шапке Client: пилюльная рейка страниц и секции с иконкой и подписью — "
     "Material (меню и HUD, размытие, преломление, кромка, дымка), ClickGUI, Commands."),
    ("pages", "clickgui_themes", "Настройки · Themes",
     "Каталог тем в четыре колонки: обложка, акцент и название; активная тема обведена акцентом."),
    ("pages", "clickgui_page_ambience", "Настройки · Ambience",
     "Страница атмосферы: мастер-свитч «World ambience» и десять слоёв — Sky & light, Snow & frost, "
     "Season & leaves, Blood flowers, Rain & wind, Wet ground, Lightning, Air particles, Cinema grading, "
     "Event bursts; у каждого свои свитч, счётчик настроек и раскрытие."),
    ("pages", "clickgui_page_configs", "Настройки · Configs",
     "Сохранённые конфиги клиента, поле нового имени и кнопка Create."),
    ("pages", "clickgui_page_accounts", "Настройки · Accounts",
     "Карточка текущего аккаунта, добавление по нику, поиск по списку и активный аккаунт; пустой "
     "список — одна строка-подсказка."),
    ("pages", "clickgui_page_keys", "Настройки · Keys",
     "Все бинды на мышь и клавиатуру одним списком; пустое состояние подсказывает, как назначить бинд."),
    ("pages", "clickgui_bind_modal", "Модалка бинда",
     "Захват клавиши: «Mouse button — Chams», левая кнопка занята, Esc отменяет, Reset очищает бинд."),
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
