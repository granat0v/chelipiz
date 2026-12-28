#!/usr/bin/env python3
"""Build preview/index.html — real in-game captures gallery from captures/.

Process (CONTEXT.md): live-capture runs on GitHub Actions and commits PNGs
into captures/. This script is the HTML step after a capture run:

    python3 scripts/build-preview.py

It scans captures/*.png, groups every frame exactly once, and rewrites
preview/index.html (hero = curated sidebar frames from preview/sidebar/,
gallery = all real captures). Stdlib only, no external assets.
Serve for a live look:  python3 -m http.server 8765 --bind 0.0.0.0
then open /preview/ .
"""

from __future__ import annotations

import html
import pathlib
import datetime

ROOT = pathlib.Path(__file__).resolve().parent.parent
CAPTURES = ROOT / "captures"
OUT = ROOT / "preview" / "index.html"

# Curated order for the current sidebar feature (CONTEXT.md). preview/sidebar/
# holds copies of the same live frames; the gallery below uses captures/.
SIDEBAR_ORDER = [
    ("clickgui_modules.png", "визуал", "страница строчными буквами рядом с поиском; модули в 3 столбца, тумблеры как были."),
    ("atmo_clickgui_page.png", "атмосфера", "у облачной иконки страница открывается с каплями и восходящим солнцем."),
    ("clickgui_crystal.png", "Кристаллы", "карточки кристаллизуются по столбцам: масштаб, подъём и искры по углам."),
    ("clickgui_empty.png", "Пустенько…", "повторный клик по активной иконке сворачивает страницу; в центре «:p»."),
    ("zombie_a.png", "Зомби, кадр А", "зацикленный шаг в цвет темы."),
    ("zombie_b.png", "Зомби, кадр B", "второй шаг, кадр спустя ~0.3 с."),
    ("clickgui_reopen.png", "Снова открыл", "клик по иконке возвращает страницу с той же кристальной анимацией."),
]
SIDEBAR_CAPTIONS = {name: (title, desc) for name, title, desc in SIDEBAR_ORDER}
SIDEBAR_STEMS = {name.removesuffix(".png") for name in SIDEBAR_CAPTIONS}

# Gallery groups: (id, title, note, predicate on stem). Order matters; a frame
# goes to the first matching group. Everything left falls into "other", so a
# new capture from live-capture.sh appears on the page without code changes.
GROUPS = [
    ("sidebar", "Боковой бар — ClickGui (актуально)", "Текущая раскладка меню «Боковой бар», материал — Размытие.",
     lambda s: s in SIDEBAR_STEMS),
    ("hud", "HUD", "Редактор, панели и элементы поверх игры.",
     lambda s: s.startswith("hud_") or s == "atmo_hud" or "_hud_" in s),
    ("hand", "Рука, взмах и F5", "CustomHand, SwingAnimation и вид от третьего лица.",
     lambda s: "hand" in s or "swing" in s or s.startswith("new_f5") or s.startswith("fresh_")),
    ("atmo", "Атмосфера: небо, туман, погода", "atmo_* и все 9 стилей объёмного тумана (fogstyle_*).",
     lambda s: s.startswith("atmo_") or s.startswith("fogstyle_")),
    ("real", "Ambience: реалистичное небо", "Часы суток и погода единого реалистичного неба (R28+).",
     lambda s: "_real_" in s),
    ("legacy", "Ambience showcase: старые пресеты (архив)", "Кадры старых сюрреалистичных пресетов неба. В текущем меню таких режимов нет (R28) — архив для истории.",
     lambda s: s.startswith(("ambience_", "sky_"))),
    ("other", "Остальное", "Пауза, сплеш и прочие живые кадры из captures/.",
     lambda s: True),
]


def group_of(stem: str) -> str:
    for gid, _title, _note, pred in GROUPS:
        if pred(stem):
            return gid
    return "other"


def humanize(stem: str) -> str:
    return stem.replace("_", " ")


def main() -> int:
    pngs = sorted(CAPTURES.glob("*.png"))
    if not pngs:
        raise SystemExit(f"no PNG captures in {CAPTURES}")

    grouped: dict[str, list[pathlib.Path]] = {gid: [] for gid, *_ in GROUPS}
    for path in pngs:
        grouped[group_of(path.stem)].append(path)

    # Sidebar group keeps the curated story order, not alphabetical.
    by_name = {p.name: p for p in grouped["sidebar"]}
    grouped["sidebar"] = [by_name[n] for n, *_ in SIDEBAR_ORDER if n in by_name] + \
        [p for p in grouped["sidebar"] if p.name not in SIDEBAR_CAPTIONS]

    total = sum(len(v) for v in grouped.values())
    assert total == len(pngs), "grouping must cover every capture exactly once"

    today = datetime.date.today().isoformat()
    chips = ['<button class="chip on" data-filter="all" type="button">Все кадры</button>']
    for gid, title, _note, _pred in GROUPS:
        if grouped[gid]:
            chips.append(
                f'<button class="chip" data-filter="{gid}" type="button">'
                f'{html.escape(title)} <span class="n">{len(grouped[gid])}</span></button>')

    sections = []
    for gid, title, note, _pred in GROUPS:
        items = grouped[gid]
        if not items:
            continue
        cards = []
        for path in items:
            rel = f"../captures/{path.name}"
            name = path.stem
            if name in SIDEBAR_CAPTIONS:
                cap_title, cap_desc = SIDEBAR_CAPTIONS[name]
                caption = f"<b>{html.escape(cap_title)}</b> — {html.escape(cap_desc)}"
            else:
                caption = f"<b>{html.escape(humanize(name))}</b>"
            cards.append(
                '<figure class="card" data-group="%s" data-name="%s">'
                '<img loading="lazy" src="%s" alt="%s">'
                '<figcaption>%s <span class="file">%s</span></figcaption></figure>'
                % (gid, html.escape(name), rel, html.escape(name), caption, path.name))
        sections.append(
            f'<section data-group="{gid}"><h2>{html.escape(title)} '
            f'<span class="n">{len(items)}</span></h2><p class="note">{html.escape(note)}</p>'
            f'<div class="grid">{"".join(cards)}</div></section>')

    page = """<!doctype html>
<html lang="ru">
<head>
<meta charset="utf-8">
<title>Zombie — реальные кадры из игры</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
  body { margin:0; background:#0b0e13; color:#d8dde6; font-family:system-ui, sans-serif; }
  main { max-width:1100px; margin:0 auto; padding:28px 20px 60px; }
  h1 { font-size:22px; font-weight:600; margin:0 0 6px; }
  h2 { font-size:15px; font-weight:600; margin:34px 0 8px; color:#9fb4a8; letter-spacing:.04em; }
  h2 .n, .chip .n { color:#7fd8b8; font-weight:400; font-size:12px; }
  p.note { color:#8b95a5; font-size:13px; line-height:1.55; margin:0 0 8px; }
  .grid { display:grid; grid-template-columns:1fr; gap:26px; }
  figure { margin:0; }
  figure.card img { width:100%; border-radius:12px; border:1px solid #232a35; display:block; cursor:zoom-in; }
  figcaption { font-size:13px; color:#aeb8c6; margin-top:8px; line-height:1.5; }
  figcaption b { color:#e8edf3; }
  figcaption .file { display:block; color:#5f6b7d; font-size:11px; font-family:ui-monospace, monospace; margin-top:2px; }
  .toolbar { position:sticky; top:0; background:rgba(11,14,19,.92); backdrop-filter:blur(8px);
             padding:12px 0; z-index:5; border-bottom:1px solid #1b222e; }
  .toolbar input { width:100%; box-sizing:border-box; background:#121826; color:#e8edf3; border:1px solid #263043;
                   border-radius:10px; padding:9px 12px; font-size:14px; }
  .chips { display:flex; flex-wrap:wrap; gap:8px; margin-top:10px; }
  .chip { background:#121826; color:#aeb8c6; border:1px solid #263043; border-radius:999px;
          padding:6px 12px; font-size:12.5px; cursor:pointer; }
  .chip.on { color:#0b0e13; background:#7fd8b8; border-color:#7fd8b8; font-weight:600; }
  .chip.on .n { color:#0b0e13; }
  .empty { display:none; color:#8b95a5; font-size:14px; margin:30px 0; }
  ul { font-size:13px; color:#aeb8c6; line-height:1.7; padding-left:18px; }
  code { color:#7fd8b8; }
  #lightbox { display:none; position:fixed; inset:0; background:rgba(4,6,10,.94); z-index:20;
              align-items:center; justify-content:center; cursor:zoom-out; }
  #lightbox img { max-width:96vw; max-height:94vh; border-radius:10px; }
  #lightbox .cap { position:fixed; left:0; right:0; bottom:14px; text-align:center; color:#aeb8c6; font-size:13px; }
</style>
</head>
<body>
<main>
  <h1>Zombie — реальные кадры из игры</h1>
  <p class="note">Живые захваты клиента (Fabric 1.21.11, Xvfb + Mesa), а не концепты:
  кадры коммитит бот <code>live-capture</code> в <code>captures/</code>, эта страница
  собирается из них скриптом <code>scripts/build-preview.py</code>. Всего кадров: <b>__TOTAL__</b>.
  Актуальная тема сейчас — боковой бар ClickGui (материал «Размытие», шрифты Jost + Onest).</p>

  <div class="toolbar">
    <input id="q" type="search" placeholder="Поиск по имени кадра, например: crystal, fog, hud…" aria-label="Поиск кадров">
    <div class="chips" id="chips">__CHIPS__</div>
  </div>
  <p class="empty" id="empty">Ничего не нашлось — попробуй другой запрос.</p>
__SECTIONS__
  <h2>КАК СНИМАЮТСЯ НОВЫЕ КАДРЫ</h2>
  <ul>
    <li>GitHub Actions: <code>gh workflow run live-capture.yml -f only_atmo=true -f commit_captures=true -f modules_json='…'</code> (см. CONTEXT.md).</li>
    <li>Бот сам кликает слоты бара и снимает <code>clickgui_crystal / clickgui_modules / atmo_clickgui_page / clickgui_empty / zombie_a / zombie_b / clickgui_reopen</code> в <code>captures/</code>.</li>
    <li>После захвата: <code>python3 scripts/build-preview.py</code> — страница перестраивается сама; новый кадр попадёт в «Остальное», пока его не отнесут к группе в скрипте.</li>
    <li>Не пушить в ветку, пока идёт захват: бот пушит кадры в конец ветки.</li>
  </ul>
  <p class="note">Сгенерировано __DATE__ скриптом <code>scripts/build-preview.py</code> из <code>captures/</code> (__TOTAL__ PNG). Не редактировать вручную.</p>
</main>
<div id="lightbox"><img alt=""><div class="cap"></div></div>
<script>
(function () {
  var filter = 'all', q = '';
  var cards = Array.prototype.slice.call(document.querySelectorAll('figure.card'));
  var sections = Array.prototype.slice.call(document.querySelectorAll('section[data-group]'));
  var empty = document.getElementById('empty');
  function apply() {
    var visible = 0;
    cards.forEach(function (c) {
      var ok = (filter === 'all' || c.dataset.group === filter) &&
               (q === '' || c.dataset.name.indexOf(q) !== -1);
      c.style.display = ok ? '' : 'none';
      if (ok) visible++;
    });
    sections.forEach(function (s) {
      var any = Array.prototype.some.call(s.querySelectorAll('figure.card'),
        function (c) { return c.style.display !== 'none'; });
      s.style.display = any ? '' : 'none';
    });
    empty.style.display = visible ? 'none' : 'block';
  }
  document.getElementById('chips').addEventListener('click', function (e) {
    var b = e.target.closest('button[data-filter]');
    if (!b) return;
    filter = b.dataset.filter;
    Array.prototype.forEach.call(document.querySelectorAll('.chip'),
      function (c) { c.classList.toggle('on', c === b); });
    apply();
  });
  document.getElementById('q').addEventListener('input', function (e) {
    q = e.target.value.trim().toLowerCase();
    apply();
  });
  var lb = document.getElementById('lightbox'), lbImg = lb.querySelector('img'), lbCap = lb.querySelector('.cap');
  document.addEventListener('click', function (e) {
    var img = e.target.closest('figure.card img');
    if (img) { lbImg.src = img.src; lbCap.textContent = img.alt; lb.style.display = 'flex'; }
    else if (e.target === lb || e.target === lbImg) { lb.style.display = 'none'; }
  });
  document.addEventListener('keydown', function (e) { if (e.key === 'Escape') lb.style.display = 'none'; });
  apply();
})();
</script>
</body>
</html>
"""
    page = page.replace("__TOTAL__", str(total))
    page = page.replace("__CHIPS__", "".join(chips))
    page = page.replace("__SECTIONS__", "\n".join(sections))
    page = page.replace("__DATE__", today)

    OUT.parent.mkdir(parents=True, exist_ok=True)
    OUT.write_text(page, encoding="utf-8")
    counts = ", ".join(f"{gid}={len(grouped[gid])}" for gid, *_ in GROUPS if grouped[gid])
    print(f"wrote {OUT} ({total} captures: {counts})")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
