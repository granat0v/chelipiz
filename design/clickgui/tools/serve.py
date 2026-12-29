"""Живое превью витрины дизайнов: корень отдаёт страницу (без листингов), /d/ — исходники из design/clickgui/, чтобы правки были видны без пересборки.

    python3 design/clickgui/tools/serve.py            # http://localhost:8080/
    PORT=8090 python3 design/clickgui/tools/serve.py
"""
import http.server
import os
import pathlib
import socketserver

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'design/clickgui'
PAGE = ROOT / 'design/clickgui.html'
FONTS = ROOT / 'src/client/resources/assets/zombie/fonts'
TYPES = {'.html': 'text/html; charset=utf-8', '.js': 'text/javascript; charset=utf-8',
         '.css': 'text/css; charset=utf-8', '.ttf': 'font/ttf'}

LIVE = '''<!doctype html><html lang="ru"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Папки — дизайны ClickGUI</title>
<link rel="stylesheet" href="/d/shell.css"><link rel="stylesheet" href="/d/designs.css"></head><body>
<div id="bar"><span class="logo" aria-hidden="true"></span><b>Zombie</b><i>ClickGUI · дизайны</i>
<span class="grow"></span><span class="pick" id="pick"></span>
<button type="button" id="themeBtn">тема · Зомби</button></div>
<div id="board"><div id="vp"><div id="screen"></div></div></div>
<div id="about" hidden></div>
<script src="/d/data.js"></script><script src="/d/shell.js"></script><script src="/d/designs.js"></script>
</body></html>'''


class Handler(http.server.BaseHTTPRequestHandler):
    def send(self, body, ctype):
        self.send_response(200)
        self.send_header('Content-Type', ctype)
        self.send_header('Content-Length', str(len(body)))
        self.send_header('Cache-Control', 'no-store')
        self.end_headers()
        self.wfile.write(body)

    def do_GET(self):
        path = self.path.split('?')[0]
        if path in ('/', '/index.html'):
            return self.send(LIVE.encode('utf-8'), TYPES['.html'])
        if path.startswith('/d/'):
            f = (SRC / path[3:]).resolve()
            if SRC in f.parents and f.is_file():
                body = f.read_bytes()
                if f.suffix == '.css':
                    body = body.replace(b'../../../src/client/resources/assets/zombie/fonts/', b'/fonts/')
                return self.send(body, TYPES.get(f.suffix, 'text/plain; charset=utf-8'))
        if path.startswith('/fonts/') and path.split('/')[-1] in ('plex-sans.ttf', 'plex-mono.ttf'):
            return self.send((FONTS / path.split('/')[-1]).read_bytes(), TYPES['.ttf'])
        self.send_response(404)
        self.send_header('Content-Length', '0')
        self.end_headers()

    def log_message(self, *a):
        pass


class Server(socketserver.ThreadingTCPServer):
    allow_reuse_address = True
    daemon_threads = True


if __name__ == '__main__':
    port = int(os.environ.get('PORT', 8080))
    print('designs on 0.0.0.0:%d' % port, flush=True)
    with Server(('0.0.0.0', port), Handler) as srv:
        srv.serve_forever()
