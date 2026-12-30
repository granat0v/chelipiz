# ClickGUI (колонки категорий) — живые скриншоты

Реальные кадры ClickGUI Zombie Client, снятые из запущенного клиента (Minecraft 1.21.11,
Fabric) в Xvfb-сессии на GitHub Actions — без макетов и дорисовок.

## Кадры

| Кадр | Что видно |
| --- | --- |
| `clickgui_folders` | Колонки «Поиск», Бой, Движение, Визуал, Игрок, Клиент с плоскими строками |
| `clickgui_popup` | Настройки ESP раскрыты инлайн под строкой |
| `clickgui_popup_right` | Настройки AutoTool в колонке «Игрок» |
| `clickgui_module_menu` | ПКМ-меню модуля |
| `clickgui_folder_menu` | ПКМ-меню колонки, «Показать скрытые (2)» |
| `clickgui_search` | Поиск «esp» по всем колонкам, «найдено 4» |
| `clickgui_page_interface` | Настройки → Интерфейс |
| `clickgui_page_themes` | Настройки → Темы |
| `clickgui_page_configs` | Настройки → Конфиги |
| `clickgui_page_accounts` | Настройки → Аккаунты |
| `clickgui_page_keys` | Настройки → Клавиши |
| `clickgui_bind_modal` | Модалка захвата бинда |

## Что тут лежит

- `index.html` — страница-галерея: фильтры (окно и панели, меню и поиск, страницы настроек),
  поиск, лайтбокс со стрелками.
- `gallery-data.js` — список кадров (генерируется `build.py`).
- `shots/` — PNG-кадры ClickGUI из `captures/`.
- `build.py` — переносит `captures/clickgui_*.png` в `shots/` и пишет `gallery-data.js`.
- `serve.py` — статический сервер на `0.0.0.0:8093` (`PORT=…` или аргумент — свой порт).

## Как снималось

```bash
gh workflow run live-capture.yml --ref arena/56c5080f-chelipiz \
  -f only_clickgui=true -f commit_captures=true
```

`commit_captures=true` нужен, потому что скачивание артефактов Actions в этой песочнице
закрыто: воркфлоу сам коммитит `captures/clickgui_*.png` в ветку.

Сценарий в `.github/workflows/live-capture.sh` (ветка `AQUA_ONLY_CLICKGUI=1`): правый Shift →
колонка «Визуал» → настройки под строкой ESP и AutoTool → ПКМ-меню модуля → ПКМ-меню колонки →
поиск → шестерёнка в шапке «Клиент» и пять страниц настроек → модалка бинда. Окно игры 1280×720 при `guiScale:2` даёт
`uiScale` 1.25 (логическое поле 1024×576), то есть X11-координата = логическая × 1.25.
Каждая сцена закрывает свой слой одним Esc, поэтому окно дальше открывается «с чистого листа».

## Обновить кадры

```bash
python3 process/clickgui-live/build.py
python3 process/clickgui-live/serve.py
```
