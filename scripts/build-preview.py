#!/usr/bin/env python3
"""Build preview/index.html — ONLY the fresh ClickGui sidebar captures.

Process (CONTEXT.md): the live-capture bot commits PNGs into captures/.
After a capture run, regenerate the preview page:

    python3 scripts/build-preview.py [--run <capture-run-id>]

The page shows only the new sidebar frames (copied from captures/ into
preview/sidebar/). Old preview photos are deleted on purpose: anything
else inside preview/sidebar/, plus the retired preview/atmosphere/ set
and preview/hud.png, is removed so the page never shows stale shots.
captures/ itself is the bot's raw archive and is left untouched.

Serve for a live look:  python3 -m http.server 8765 --bind 0.0.0.0
then open /preview/ .
"""

from __future__ import annotations

import argparse
import datetime
import html
import pathlib
import shutil

ROOT = pathlib.Path(__file__).resolve().parent.parent
CAPTURES = ROOT / "captures"
PREVIEW = ROOT / "preview"
SIDEBAR_DIR = PREVIEW / "sidebar"

# The fresh frames of one sidebar capture sequence (live-capture.sh, only_atmo
# + layout "Боковой бар"): title, spec point it proves, caption.
FRAMES = [
    ("clickgui_modules.png", "Страница «визуал»",
     "Модули в 3 столбца, тумблеры те же (ModuleCard). Вверху бара — ходящий зомби и «zombie» строчными тонким широким Jost Light; название страницы строчными на уровне зомби, рядом поиск; внизу аватар Discord и ник Onest'ом."),
    ("atmo_clickgui_page.png", "Страница «атмосфера»",
     "Открытая страница Атмосферы: у облачной иконки — капли и восходящее солнце (разовая подпись при выборе, при закрытии — обратный ход). Иконка выросла, из правого края бара вырос бугорок."),
    ("clickgui_crystal.png", "Кристаллизация — середина анимации",
     "Кадр в момент открытия: карточки кристаллизуются по столбцам — масштаб outBack, подъём и искры по углам."),
    ("clickgui_reopen.png", "Снова открыл",
     "Клик по иконке возвращает страницу с той же кристальной анимацией."),
    ("clickgui_empty.png", "«Пустенько…»",
     "Повторный клик по активной иконке сворачивает страницу: по центру большое «:p» и «пустенько…», бар остаётся."),
    ("zombie_a.png", "Зомби — шаг А",
     "Зацикленный пиксельный ход в цвет темы (акцент). Шаг А."),
    ("zombie_b.png", "Зомби — шаг B",
     "Шаг B, ~0,55 с спустя: ноги сменились, туловище покачнулось."),
]

# Built-in cleanup: retired preview sets from older rounds. Deleted every run
# so the preview folder only ever holds the current sidebar shots.
STALE_PREVIEW = [PREVIEW / "atmosphere", PREVIEW / "hud.png"]


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--run", default="—", help="live-capture Actions run id, shown on the page")
    args = parser.parse_args()

    missing = [name for name, *_ in FRAMES if not (CAPTURES / name).is_file()]
    if missing:
        raise SystemExit(f"missing fresh captures in captures/: {', '.join(missing)} — run live-capture first")

    # Refresh preview/sidebar/ with the fresh frames only.
    SIDEBAR_DIR.mkdir(parents=True, exist_ok=True)
    wanted = {name for name, *_ in FRAMES}
    for old in SIDEBAR_DIR.iterdir():
        if old.is_file() and old.name not in wanted:
            old.unlink()
            print(f"removed stale preview photo: {old.relative_to(ROOT)}")
    for name in wanted:
        shutil.copyfile(CAPTURES / name, SIDEBAR_DIR / name)
    for stale in STALE_PREVIEW:
        if stale.is_dir():
            shutil.rmtree(stale)
            print(f"removed stale preview folder: {stale.relative_to(ROOT)}")
        elif stale.is_file():
            stale.unlink()
            print(f"removed stale preview photo: {stale.relative_to(ROOT)}")

    by_name = {}
    for name, title, caption in FRAMES:
        by_name[name] = (title, caption)

    def figure(name: str, big: bool = False) -> str:
        title, caption = by_name[name]
        cls = "fig big" if big else "fig"
        return (f'<figure class="{cls}"><img loading="lazy" src="sidebar/{html.escape(name)}" '
                f'alt="{html.escape(title)}"><figcaption><b>{html.escape(title)}</b> — '
                f'{html.escape(caption)} <span class="file">{html.escape(name)}</span></figcaption></figure>')

    today = datetime.date.today().isoformat()
    page = """<!doctype html>
<html lang="ru">
<head>
<meta charset="utf-8">
<title>Zombie — ClickGui «Боковой бар»: свежие кадры</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
  body { margin:0; background:#0b0e13; color:#d8dde6; font-family:system-ui, sans-serif; }
  main { max-width:1100px; margin:0 auto; padding:28px 20px 60px; }
  h1 { font-size:22px; font-weight:600; margin:0 0 6px; }
  h2 { font-size:15px; font-weight:600; margin:34px 0 10px; color:#9fb4a8; letter-spacing:.04em; }
  p.note { color:#8b95a5; font-size:13px; line-height:1.55; margin:0 0 8px; }
  .status { display:flex; flex-wrap:wrap; gap:8px; margin:14px 0 4px; }
  .status span { background:#121826; border:1px solid #263043; border-radius:999px; padding:5px 12px; font-size:12.5px; color:#aeb8c6; }
  .status b { color:#7fd8b8; }
  figure { margin:0 0 26px; }
  figure img { width:100%; border-radius:12px; border:1px solid #232a35; display:block; cursor:zoom-in; }
  figcaption { font-size:13px; color:#aeb8c6; margin-top:8px; line-height:1.55; }
  figcaption b { color:#e8edf3; }
  figcaption .file { display:block; color:#5f6b7d; font-size:11px; font-family:ui-monospace, monospace; margin-top:2px; }
  .pair { display:grid; grid-template-columns:1fr 1fr; gap:18px; }
  ul.spec { font-size:13.5px; color:#aeb8c6; line-height:1.75; padding-left:18px; }
  ul.spec b { color:#e8edf3; } ul.spec a { color:#7fd8b8; text-decoration:none; }
  code { color:#7fd8b8; }
  #lightbox { display:none; position:fixed; inset:0; background:rgba(4,6,10,.94); z-index:20;
              align-items:center; justify-content:center; cursor:zoom-out; }
  #lightbox img { max-width:96vw; max-height:94vh; border-radius:10px; }
  #lightbox .cap { position:fixed; left:0; right:0; bottom:14px; text-align:center; color:#aeb8c6; font-size:13px; }
</style>
</head>
<body>
<main>
  <h1>Zombie — ClickGui «Боковой бар»</h1>
  <p class="note">Только свежие живые кадры этого захвата: ходящий зомби-логотип в цвете темы и слово
  «zombie» строчными (Jost Light, широкий тонкий, с трекингом), иконки страниц столбиком с бугорком
  на активной и разовой подписью, внизу аватар Discord с ником (Onest). Материал — <b>Размытие (блюр)</b>,
  не жидкое стекло. Старые фотографии из превью удалены; страница собирается скриптом
  <code>scripts/build-preview.py</code> из <code>captures/</code>.</p>
  <div class="status">
    <span>захват: <b>__DATE__</b></span><span>run: <b>__RUN__</b></span>
    <span>материал: <b>Размытие</b></span><span>кадров: <b>__COUNT__</b></span>
  </div>

  <h2>ПО СПЕКЕ — ГДЕ СМОТРЕТЬ</h2>
  <ul class="spec">
    <li><b>Зомби-логотип зациклен, в цвет темы</b> → <a href="#zombie">кадры А/B внизу</a></li>
    <li><b>«zombie» строчными, широкий тонкий шрифт</b> → верх бара на любом кадре</li>
    <li><b>Иконки столбиком, черта, аватар Discord + ник внизу</b> → <a href="#pages">страницы</a></li>
    <li><b>Выбранная иконка выросла, бугорок, подпись</b> (облако — капли и солнце; меч — взмах; бег — штрихи; глаз — блики) → <a href="#pages">страница атмосферы</a></li>
    <li><b>Повторный клик сворачивает страницу</b>: «:p» + «пустенько…» → <a href="#empty">пустенько</a></li>
    <li><b>Модули в 3 столбца кристаллизуются</b> → <a href="#crystal">середина анимации</a></li>
    <li><b>Название страницы строчными на уровне зомби + поиск</b> → шапка на кадрах страниц</li>
    <li><b>Тумблеры те же</b> → карточки модулей</li>
    <li><b>Шрифты</b>: Jost (основной, широкий тонкий) + Onest (ник/подписи); иконки Phosphor, анимации разовые, без бесконечных циклов (кроме зомби)</li>
  </ul>

  <h2 id="pages">СТРАНИЦЫ</h2>
  __FIG_MODULES__
  __FIG_ATMO__

  <h2 id="crystal">АНИМАЦИИ</h2>
  __FIG_CRYSTAL__
  __FIG_REOPEN__

  <h2 id="empty">ПУСТЕНЬКО</h2>
  __FIG_EMPTY__

  <h2 id="zombie">ЗОМБИ — ШАГ ЗА ШАГОМ</h2>
  <div class="pair">
  __FIG_ZA__
  __FIG_ZB__
  </div>

  <h2>КАК ПЕРЕСНИМАТЬ</h2>
  <p class="note"><code>gh workflow run live-capture.yml --ref arena/a59eadbd-chelipiz -f only_atmo=true
  -f commit_captures=true -f modules_json='…'</code> (раскладка «Боковой бар», материалы «Размытие»),
  дождаться бота, затем <code>python3 scripts/build-preview.py --run &lt;id&gt;</code>.
  Не пушить в ветку, пока идёт захват.</p>
  <p class="note">Сгенерировано __DATE__ из captures/ скриптом scripts/build-preview.py. Не редактировать вручную.</p>
</main>
<div id="lightbox"><img alt=""><div class="cap"></div></div>
<script>
(function () {
  var lb = document.getElementById('lightbox'), lbImg = lb.querySelector('img'), lbCap = lb.querySelector('.cap');
  document.addEventListener('click', function (e) {
    var img = e.target.closest('figure img');
    if (img) { lbImg.src = img.src; lbCap.textContent = img.alt; lb.style.display = 'flex'; }
    else if (e.target === lb || e.target === lbImg) { lb.style.display = 'none'; }
  });
  document.addEventListener('keydown', function (e) { if (e.key === 'Escape') lb.style.display = 'none'; });
})();
</script>
</body>
</html>
"""
    replacements = {
        "__DATE__": today,
        "__RUN__": html.escape(args.run),
        "__COUNT__": str(len(FRAMES)),
        "__FIG_MODULES__": figure("clickgui_modules.png", big=True),
        "__FIG_ATMO__": figure("atmo_clickgui_page.png", big=True),
        "__FIG_CRYSTAL__": figure("clickgui_crystal.png", big=True),
        "__FIG_REOPEN__": figure("clickgui_reopen.png"),
        "__FIG_EMPTY__": figure("clickgui_empty.png", big=True),
        "__FIG_ZA__": figure("zombie_a.png"),
        "__FIG_ZB__": figure("zombie_b.png"),
    }
    for key, value in replacements.items():
        page = page.replace(key, value)

    OUT = PREVIEW / "index.html"
    OUT.write_text(page, encoding="utf-8")
    print(f"wrote {OUT} ({len(FRAMES)} fresh frames, run {args.run})")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
