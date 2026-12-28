#!/usr/bin/env python3
"""Live, real-game ClickGui previews.

The page deliberately reads only captures/clickgui/. Older captures in the
repository root are not shown and are never used as a substitute for a new
capture. A capture run clears this directory before writing its new frames.

Usage:
    python3 scripts/preview_server.py [port]

Binds 0.0.0.0 so the Arena browser preview can reach it. All asset URLs are
relative to this server; no browser-side localhost address is required.
"""

import html
import json
import os
import sys
import time
from http.server import HTTPServer, SimpleHTTPRequestHandler
from urllib.parse import quote, unquote, urlparse

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))
CAPTURE_DIR = os.path.join(ROOT, "captures", "clickgui")
IMAGE_SUFFIXES = {".png", ".jpg", ".jpeg", ".gif", ".webp"}
VIDEO_SUFFIXES = {".mp4", ".webm", ".ogg"}


def capture_items():
    """Return only the current ClickGui capture set, newest first."""
    try:
        names = os.listdir(CAPTURE_DIR)
    except FileNotFoundError:
        return []
    items = []
    for name in names:
        path = os.path.join(CAPTURE_DIR, name)
        if not os.path.isfile(path):
            continue
        suffix = os.path.splitext(name)[1].lower()
        if suffix not in IMAGE_SUFFIXES and suffix not in VIDEO_SUFFIXES:
            continue
        stat = os.stat(path)
        items.append({
            "name": name,
            "url": "/captures/clickgui/" + quote(name),
            "kind": "video" if suffix in VIDEO_SUFFIXES else "image",
            "size": stat.st_size,
            "mtime": stat.st_mtime,
        })
    items.sort(key=lambda item: (item["mtime"], item["name"]), reverse=True)
    return items


def format_size(size):
    if size < 1024:
        return f"{size} B"
    if size < 1024 * 1024:
        return f"{size / 1024:.0f} KB"
    return f"{size / (1024 * 1024):.1f} MB"


def render_gallery():
    items = capture_items()
    now = time.strftime("%Y-%m-%d %H:%M:%S", time.localtime())
    cards = []
    for item in items:
        name = html.escape(item["name"])
        url = html.escape(item["url"], quote=True)
        if item["kind"] == "video":
            media = (f'<video src="{url}" controls muted loop playsinline '
                     f'preload="metadata" aria-label="{name}"></video>')
        else:
            media = f'<img src="{url}" alt="{name}" loading="lazy">'
        cards.append(
            f'<figure>{media}<figcaption><b>{name}</b>'
            f'<span>{format_size(item["size"])} · '
            f'{time.strftime("%H:%M:%S", time.localtime(item["mtime"]))}</span>'
            f'</figcaption></figure>'
        )
    if not cards:
        cards.append(
            '<div class="empty"><strong>Новых кадров пока нет</strong>'
            '<p>Это не старые скриншоты. Запустите захват ClickGui: '
            'каталог captures/clickgui будет очищен и наполнен только новыми кадрами.</p>'
            '<code>AQUA_ONLY_CLICKGUI=1 bash .github/workflows/live-capture.sh</code></div>'
        )

    page = f'''<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="refresh" content="10">
<title>ClickGui — новые кадры из игры</title>
<style>
:root {{ color-scheme: dark; }}
* {{ box-sizing: border-box; }}
body {{ margin: 0; font-family: system-ui, -apple-system, "Segoe UI", Roboto, sans-serif;
       background: #0b0e13; color: #e8edf4; }}
header, main, footer {{ max-width: 1280px; margin: 0 auto; padding-left: 24px; padding-right: 24px; }}
header {{ padding-top: 28px; }}
h1 {{ margin: 0 0 7px; font-size: 27px; font-weight: 650; letter-spacing: -.02em; }}
p.sub {{ margin: 0; color: #9fb0c3; font-size: 14px; line-height: 1.55; max-width: 850px; }}
.bar {{ display: flex; flex-wrap: wrap; gap: 8px; align-items: center; margin: 17px 0 4px; }}
.badge {{ display: inline-block; padding: 5px 11px; border-radius: 999px; font-size: 12px;
          border: 1px solid #2b3b55; color: #bcd0ea; background: #131b29; }}
a.btn {{ padding: 7px 13px; border-radius: 9px; font-size: 13px; text-decoration: none;
         border: 1px solid #2b3b55; color: #cfe0f2; background: #162033; }}
a.btn:hover {{ background: #1d2c44; }}
a.btn.mint {{ border-color: #134e4a; color: #7ff0d4; background: #04201d; }}
section {{ margin-top: 28px; }}
h2 {{ font-size: 18px; font-weight: 630; margin: 0 0 12px; border-left: 3px solid #2FE6A7;
      padding-left: 10px; }}
h2 .n {{ color: #7c8aa0; font-weight: 500; font-size: 13px; margin-left: 8px; }}
.grid {{ display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 14px; }}
figure {{ margin: 0; background: #11161f; border: 1px solid #263246; border-radius: 13px; overflow: hidden; }}
figure img, figure video {{ display: block; width: 100%; height: auto; background: #000; }}
figcaption {{ padding: 10px 13px 12px; font-size: 12px; color: #c6d2e0; overflow-wrap: anywhere; }}
figcaption b {{ color: #fff; font-size: 13px; display: block; margin-bottom: 3px; font-weight: 550; }}
figcaption span {{ color: #7c8aa0; }}
.empty {{ padding: 28px; border: 1px solid #263246; border-radius: 13px; background: #11161f;
          color: #9fb0c3; line-height: 1.6; }}
.empty strong {{ color: #e8edf4; font-size: 17px; }}
.empty p {{ margin: 8px 0 14px; }}
.empty code {{ color: #7ff0d4; font-size: 12px; overflow-wrap: anywhere; }}
footer {{ color: #71839a; font-size: 12.5px; line-height: 1.6; padding-top: 20px; padding-bottom: 36px; }}
footer a {{ color: #7cc4ff; }}
</style>
</head>
<body>
<header>
  <h1>clickgui <span style="color:#7ff0d4">/</span> живые кадры</h1>
  <p class="sub">Только новые снимки и анимации из Minecraft. Страница перечитывает каталог при каждом
  открытии и обновляется автоматически каждые 10 секунд. Старые общие скриншоты в эту галерею не входят.</p>
  <div class="bar">
    <span class="badge">Новых кадров: {len(items)}</span>
    <span class="badge">captures/clickgui/</span>
    <a class="btn mint" href="/">Обновить сейчас</a>
    <a class="btn" href="/api/clickgui">JSON списка</a>
    <a class="btn" href="/captures/clickgui/">Открыть папку</a>
  </div>
</header>
<main>
<section>
  <h2>Новый захват <span class="n">сформировано {now}</span></h2>
  <div class="grid">{''.join(cards)}</div>
</section>
</main>
<footer>Реальные кадры из игры, а не сгенерированные концепты. Для старого архива концептов есть
<a href="/preview/concepts/v3/PROMPTS.md">исходные промты</a>; он не смешивается с новыми превью.</footer>
</body>
</html>'''
    return page.encode("utf-8")


class Handler(SimpleHTTPRequestHandler):
    def __init__(self, *args, **kwargs):
        super().__init__(*args, directory=ROOT, **kwargs)

    def do_GET(self):
        parsed = urlparse(self.path)
        path = unquote(parsed.path)
        if path == "/api/clickgui":
            body = json.dumps({
                "directory": "captures/clickgui",
                "generatedAt": time.strftime("%Y-%m-%dT%H:%M:%S%z"),
                "items": capture_items(),
            }, ensure_ascii=False).encode("utf-8")
            self.send_response(200)
            self.send_header("Content-Type", "application/json; charset=utf-8")
            self.send_header("Content-Length", str(len(body)))
            self.end_headers()
            self.wfile.write(body)
            return
        if path in {"/", "/index.html", "/live", "/live.html", "/preview", "/preview/", "/preview/index.html"}:
            body = render_gallery()
            self.send_response(200)
            self.send_header("Content-Type", "text/html; charset=utf-8")
            self.send_header("Content-Length", str(len(body)))
            self.end_headers()
            self.wfile.write(body)
            return
        super().do_GET()

    def end_headers(self):
        self.send_header("Cache-Control", "no-store")
        super().end_headers()

    def log_message(self, fmt, *args):
        sys.stderr.write("[preview] " + (fmt % args) + "\n")


def main():
    requested = int(sys.argv[1]) if len(sys.argv) > 1 else 8080
    for port in [requested] + list(range(8081, 8100)):
        try:
            server = HTTPServer(("0.0.0.0", port), Handler)
        except OSError:
            continue
        print(f"[preview] root: {ROOT}")
        print(f"[preview] live ClickGui gallery: http://0.0.0.0:{port}/")
        print(f"[preview] new captures only: {CAPTURE_DIR}")
        try:
            server.serve_forever()
        except KeyboardInterrupt:
            print("[preview] stopped")
        finally:
            server.server_close()
        return
    raise SystemExit(f"No free port near {requested}")


if __name__ == "__main__":
    main()
