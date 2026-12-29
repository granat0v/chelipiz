#!/usr/bin/env python3
"""Собирает страницу процесса «ClickGUI «Папки» в живой игре».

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
    ("window", "clickgui_folders", "Окно «Папки»", "Топ-бар с поиском и шестерёнкой, язычки-папки по категориям, карточки модулей в три колонки."),
    ("window", "clickgui_popup", "Панель настроек слева", "Клик по левой карточке: окно уезжает вправо и отдаёт левую сторону панели настроек TargetESP со шкалами."),
    ("window", "clickgui_popup_right", "Панель настроек справа", "Клик по правой колонке: окно уезжает влево, панель ESP встаёт справа — с чипами «Типы» и «Цели»."),
    ("menu", "clickgui_module_menu", "Меню модуля", "ПКМ по карточке: назначить клавишу, сброс, включить и скрыть модуль из папки."),
    ("menu", "clickgui_folder_menu", "Меню папки", "ПКМ по язычку «Визуал»: включить/выключить всё и вернуть скрытые модули — «Показать скрытые (2)»."),
    ("menu", "clickgui_search", "Поиск по всем папкам", "Запрос «esp» находит четыре карточки и сам открывает нужную папку; справа кнопка сброса."),
    ("pages", "clickgui_page_interface", "Настройки · Интерфейс", "Модалка из шестерёнки: материал меню и HUD, размытие, преломление, кромка и дымка."),
    ("pages", "clickgui_page_themes", "Настройки · Темы", "Каталог тем плиткой: обложка, акцент и название; активная тема «Зомби» обведена акцентом."),
    ("pages", "clickgui_page_configs", "Настройки · Конфиги", "Сохранённые конфиги клиента (PvP, Хайп), поле нового имени и кнопка «Создать»."),
    ("pages", "clickgui_page_accounts", "Настройки · Аккаунты", "Карточка текущего аккаунта, добавление по нику, поиск по списку и активный аккаунт."),
    ("pages", "clickgui_page_keys", "Настройки · Клавиши", "Все бинды на мышь и клавиатуру одним списком; пустое состояние подсказывает, как назначить бинд."),
    ("pages", "clickgui_bind_modal", "Модалка бинда", "Захват клавиши для «Хлебные крошки»: левая кнопка занята, Esc отменяет, «Сброс» очищает бинд."),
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
