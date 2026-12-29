"""Живое превью витрины дизайнов: всё отдаётся прямо из design/clickgui/, без пересборки.

    python3 design/clickgui/tools/serve.py            # http://localhost:8080/
    PORT=8090 python3 design/clickgui/tools/serve.py
"""
import http.server
import os
import pathlib
import socketserver

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'design/clickgui'
FONTS = ROOT / 'src/client/resources/assets/zombie/fonts'
TYPES = {'.html': 'text/html; charset=utf-8', '.js': 'text/javascript; charset=utf-8',
         '.css': 'text/css; charset=utf-8', '.ttf': 'font/ttf', '.md': 'text/markdown; charset=utf-8'}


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
            return self.send((SRC / 'index.html').read_bytes(), TYPES['.html'])
        name = path.rsplit('/', 1)[-1]
        if name in ('plex-sans.ttf', 'plex-mono.ttf'):
            return self.send((FONTS / name).read_bytes(), TYPES['.ttf'])
        f = (SRC / path.lstrip('/')).resolve()
        if SRC in f.parents and f.is_file():
            return self.send(f.read_bytes(), TYPES.get(f.suffix, 'text/plain; charset=utf-8'))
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
