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
     "Новая форма ClickGUI: вертикальные колонки «Поиск», Бой, Движение, Визуал, Игрок, Клиент с плоскими строками модулей; включённые подсвечены фисташкой, колонки перетаскиваются за шапку."),
    ("window", "clickgui_popup", "Настройки под строкой",
     "Клик по модулю ESP: он включился, а настройки раскрылись инлайн под его строкой — чипы «Типы» и «Цели», дальность, заливка, свечение."),
    ("window", "clickgui_popup_right", "Настройки в колонке «Игрок»",
     "AutoTool включён, его настройки раскрыты под строкой в той же колонке; прокрутка держит модуль на виду."),
    ("menu", "clickgui_module_menu", "Меню модуля",
     "ПКМ по строке модуля: назначить клавишу, сброс, включить/выключить и скрыть из папки."),
    ("menu", "clickgui_folder_menu", "Меню колонки",
     "ПКМ по шапке «Визуал»: включить всё, выключить всё, показать скрытые (2)."),
    ("menu", "clickgui_search", "Поиск по всем колонкам",
     "Запрос «esp»: колонки фильтруются разом, панель «Поиск» собирает четыре совпадения из всех категорий, вверху — «найдено 4»."),
    ("pages", "clickgui_page_interface", "Настройки · Интерфейс",
     "Модалка из шестерёнки в шапке «Клиент»: материал меню и HUD, размытие, преломление, кромка и дымка."),
    ("pages", "clickgui_page_themes", "Настройки · Темы",
     "Каталог тем плиткой: обложка, акцент и название; активная тема «Зомби» обведена акцентом."),
    ("pages", "clickgui_page_configs", "Настройки · Конфиги",
     "Сохранённые конфиги клиента (PvP, Хайп), поле нового имени и кнопка «Создать»."),
    ("pages", "clickgui_page_accounts", "Настройки · Аккаунты",
     "Карточка текущего аккаунта, добавление по нику, поиск по списку и активный аккаунт."),
    ("pages", "clickgui_page_keys", "Настройки · Клавиши",
     "Все бинды на мышь и клавиатуру одним списком; пустое состояние подсказывает, как назначить бинд."),
    ("pages", "clickgui_bind_modal", "Модалка бинда",
     "Захват клавиши для «Хлебные крошки»: левая кнопка занята, Esc отменяет, «Сброс» очищает бинд."),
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
