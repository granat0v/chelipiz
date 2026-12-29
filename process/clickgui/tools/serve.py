"""Живое превью ClickGUI: корень отдаёт страницу, без листингов директорий.

    python3 process/clickgui/tools/serve.py          # http://localhost:8080/ — собранный clickgui.html
    python3 process/clickgui/tools/serve.py --src    # то же, но из process/clickgui/ (без пересборки)
    python3 process/clickgui/tools/serve.py --design # корень — витрина дизайнов (design/clickgui.html), /src — её исходники

Порт берётся из PORT (по умолчанию 8080), слушаем 0.0.0.0, чтобы превью было доступно снаружи.
"""
import http.server
import pathlib
import socketserver
import os
import sys

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'process/clickgui'
PAGE = ROOT / 'clickgui.html'
TYPES = {'.html': 'text/html; charset=utf-8', '.js': 'text/javascript; charset=utf-8',
         '.css': 'text/css; charset=utf-8', '.ttf': 'font/ttf'}

LIVE = '--src' in sys.argv
DESIGN = '--design' in sys.argv
DESIGN_SRC = ROOT / 'design/clickgui'
DESIGN_PAGE = ROOT / 'design/clickgui.html'

live_index = '''<!doctype html><html lang="ru"><head><meta charset="utf-8"><title>Папки — ClickGUI</title>
<style>@font-face{font-family:'Kelly Slab';src:url(/fonts/kelly-slab.ttf) format('truetype');font-display:swap}</style>
<link rel="stylesheet" href="/src/app.css"></head><body>
<div id="lab">
  <div class="lab-bar">
    <div class="lab-brand"><span class="mark"></span><span class="name">Zombie</span><span class="what">ClickGUI · Папки</span></div>
    <div class="lab-grow"></div>
    <div class="lab-tools"><select id="themeSelect" class="lab-select" aria-label="Тема"></select>
    <button id="resetBtn" class="lab-btn" type="button">Сброс</button></div>
  </div>
  <div class="lab-stage" id="stage"><div class="lab-viewport" id="viewport"><div class="lab-screen" id="screen"></div></div></div>
  <div class="lab-foot" id="layoutNotes"></div>
</div>
<script src="/src/data.js"></script><script src="/src/core.js"></script><script src="/src/parts.js"></script>
<script>window.LAYOUTS = [];</script><script src="/src/layouts/a_folders.js"></script><script src="/src/app.js"></script>
</body></html>'''

FONT_DIR = ROOT / 'src/client/resources/assets/zombie/fonts'


class Handler(http.server.BaseHTTPRequestHandler):
    def send(self, body, ctype):
        self.send_response(200)
        self.send_header('Content-Type', ctype)
        self.send_header('Content-Length', str(len(body)))
        self.send_header('Cache-Control', 'no-store')
        self.end_headers()
        self.wfile.write(body)

    def not_found(self):
        self.send_response(404)
        self.send_header('Content-Length', '0')
        self.end_headers()

    def do_GET(self):
        path = self.path.split('?')[0]
        if DESIGN:
            if path in ('/', '/index.html', '/clickgui.html'):
                return self.send(DESIGN_PAGE.read_bytes(), TYPES['.html'])
            if path.startswith('/d/'):
                f = (DESIGN_SRC / path[len('/d/'):]).resolve()
                if DESIGN_SRC in f.parents and f.is_file():
                    return self.send(f.read_bytes(), TYPES.get(f.suffix, 'text/plain; charset=utf-8'))
                return self.not_found()
            if path.startswith('/fonts/') and path.split('/')[-1] in ('plex-sans.ttf', 'plex-mono.ttf', 'kelly-slab.ttf'):
                return self.send((FONT_DIR / path.split('/')[-1]).read_bytes(), TYPES['.ttf'])
            return self.not_found()
        if path.startswith('/fonts/'):
            name = path.split('/')[-1]
            if name in ('plex-sans.ttf', 'plex-mono.ttf', 'kelly-slab.ttf'):
                return self.send((FONT_DIR / name).read_bytes(), TYPES['.ttf'])
        if not LIVE:
            if path in ('/', '/index.html', '/clickgui.html'):
                return self.send(PAGE.read_bytes(), TYPES['.html'])
            return self.not_found()
        if path in ('/', '/index.html'):
            return self.send(live_index.encode('utf-8'), TYPES['.html'])
        if path.startswith('/src/'):
            f = (SRC / path.lstrip('/')).resolve()
            if SRC in f.parents and f.is_file():
                return self.send(f.read_bytes(), TYPES.get(f.suffix, 'text/plain; charset=utf-8'))
            # шрифты живут в ресурсах клиента, а не рядом со страницей
            if f.name in ('plex-sans.ttf', 'plex-mono.ttf', 'kelly-slab.ttf') and (FONT_DIR / f.name).is_file():
                return self.send((FONT_DIR / f.name).read_bytes(), TYPES['.ttf'])
        return self.not_found()

    def log_message(self, *a):
        pass


class Server(socketserver.ThreadingTCPServer):
    allow_reuse_address = True
    daemon_threads = True


port = int(os.environ.get('PORT') or dict(a.split('=', 1) for a in sys.argv[1:] if a.startswith('PORT=')).get('PORT', 8080))
with Server(('0.0.0.0', port), Handler) as srv:
    print('ClickGUI %s on 0.0.0.0:%d' % ('design' if DESIGN else 'src (live)' if LIVE else 'clickgui.html', port), flush=True)
    srv.serve_forever()
