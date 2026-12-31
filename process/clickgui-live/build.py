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
     "ClickGUI из живого прогона: шесть колонок с шапкой-плашкой — Поиск, Бой, Движение, Визуал, "
     "Игрок, Клиент; строки модулей по 20 логических пикселей, включённые помечены акцентной "
     "чертой слева, рядом с именем — бинд."),
    ("window", "clickgui_folders", "Лист настроек под строкой",
     "Клик по Halo включил модуль и разложил лист настроек прямо под строкой: «бумага» растёт вниз "
     "от строки, слайдеры с тонким треком, у режимов шеврон, набор — чипы."),
    ("window", "clickgui_popup", "Настройки ESP: чипы и слайдеры",
     "Тот же лист у ESP: чипы «Types» и «Targets», размер, свечение — всё в одной бумажной карточке "
     "под строкой, без отдельного окна."),
    ("window", "clickgui_popup_right", "Настройки в колонке Player",
     "Колонка Игрок: Refill, Replay, Sounds, AutoEat, Friends и AutoTool — лист раскрывается в своей "
     "колонке; у нижней строки он растёт вверх, не толкая список."),
    ("menu", "clickgui_module_menu", "Меню модуля",
     "ПКМ по строке модуля: назначить бинд, сбросить настройки, выключить, скрыть из папки."),
    ("menu", "clickgui_folder_menu", "Меню колонки",
     "ПКМ по шапке колонки: включить всё, выключить всё, показать скрытые."),
    ("menu", "clickgui_search", "Поиск по всем колонкам",
     "Запрос «esp»: колонки фильтруются разом, панель Поиск собирает четыре совпадения, вверху — «найдено 4»."),
    ("pages", "clickgui_page_interface", "Настройки · Интерфейс",
     "Модалка из шестерёнки в шапке Клиент: пилюльная рейка страниц и секции с иконкой и подписью — "
     "Материал (меню и HUD, размытие, преломление, кромка, дымка), ClickGUI, Команды."),
    ("pages", "clickgui_themes", "Настройки · Темы",
     "Каталог тем в четыре колонки: обложка, акцент и название; активная тема обведена акцентом."),
    ("pages", "clickgui_page_ambience", "Настройки · Атмосфера",
     "Страница атмосферы: мастер-свитч «Атмосфера мира» и десять слоёв — Небо и свет, Снег и мороз, "
     "Сезон и листва, Кровавые цветы, Дождь и ветер, Мокрая земля, Молния, Воздушные частицы, "
     "Кино-градация, Вспышки событий; у каждого свои свитч, счётчик настроек и раскрытие."),
    ("pages", "clickgui_page_configs", "Настройки · Конфиги",
     "Сохранённые конфиги клиента, поле нового имени и кнопка Создать."),
    ("pages", "clickgui_page_accounts", "Настройки · Аккаунты",
     "Карточка текущего аккаунта, добавление по нику, поиск по списку и активный аккаунт; пустой "
     "список — одна строка-подсказка."),
    ("pages", "clickgui_page_keys", "Настройки · Клавиши",
     "Все бинды на мышь и клавиатуру одним списком; пустое состояние подсказывает, как назначить бинд."),
    ("pages", "clickgui_bind_modal", "Модалка бинда",
     "Захват клавиши: «Кнопка мыши для Chams», левая кнопка занята, Esc отменяет, «Снять бинд» очищает."),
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
