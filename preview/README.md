# Превью Zombie Client

## Что где лежит

- `index.html` — основная галерея **реальных скриншотов игры**: ClickGui, HUD, небо,
  погода, туман, сезонные эффекты и особые режимы. Это архив кадров, а не живая трансляция.
- `manifest.json` — список кадров, которые нужно показывать в основной галерее.
- `gallery-data.js` и `real/` — файлы, создаваемые сборщиком галереи.

## Обновление галереи

Добавьте новый реальный PNG в `captures/`, затем добавьте его в `manifest.json`:

```json
{
  "id": "my-new-shot",
  "source": "captures/my-new-shot.png",
  "title": "Название кадра",
  "category": "sky",
  "description": "Короткое описание того, что видно на снимке."
}
```

Доступные категории: `interface`, `sky`, `world`, `special`.

После изменений запустите из корня репозитория:

```bash
python3 scripts/build_preview.py
```

Скрипт проверяет наличие всех исходников и создаёт `preview/gallery-data.js`.
Если установлен ImageMagick (`convert` или `magick`), он также создаёт уменьшенные
JPG в `preview/real/`. Без ImageMagick страница просто использует исходные PNG —
сборка не ломается.

Проверить манифест без изменения файлов можно так:

```bash
python3 scripts/build_preview.py --check
```

## Как снять новые кадры

Захват уже настроен в `.github/workflows/live-capture.sh`: Fabric client запускается
в Xvfb с программным OpenGL, а изображения сохраняются в `captures/`.

Локально нужны JDK, Gradle и X11-инструменты (`xvfb-run`, `xdotool`, `wmctrl`,
`import`, `openbox`). Пример запуска атмосферных кадров:

```bash
AQUA_ONLY_ATMO=1 xvfb-run -a -s "-screen 0 1280x720x24 -ac +extension GLX +render -noreset" \
  bash .github/workflows/live-capture.sh
```

Для интерфейса и HUD используется обычный запуск того же скрипта. После захвата
вручную выберите подходящие чистые кадры и внесите их в `manifest.json`: не все
файлы из `captures/` подходят для публикации (например, часть старых `atmo_*`
снята с открытой панелью ClickGui).

В GitHub Actions захват запускается вручную через workflow **Live Minecraft capture**
(кнопка **Run workflow**, вариант `only_atmo` или другой нужный режим). Workflow
использует Temurin JDK 25 и Gradle 9.8.0; перед запуском проверьте, что в нём
указаны нужные версии и ветка.

Для нового sidebar используйте отдельный вариант `clickgui_redesign`. Он снимает
открытое меню, вход карточек, поиск `bright`, обратную анимацию, пустое состояние
`:p` и страницы Atmosphere, Configs, Themes и Combat в одной сессии игры.
`clickgui-redesign.html` показывает GIF из этих реальных кадров и ссылки на PNG.
Если artifact storage недоступен, включите `commit_captures`; временные PNG и логи
затем нужно удалить, оставив только выбранные реальные кадры для `manifest.json`.
