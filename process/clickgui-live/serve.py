#!/usr/bin/env python3
"""Статический сервер страницы «ClickGUI «Папки» в живой игре».

    python3 process/clickgui-live/serve.py            # http://localhost:8093/
    PORT=9000 python3 process/clickgui-live/serve.py  # свой порт

Слушает 0.0.0.0, чтобы страница была доступна снаружи (превью в браузере).
Отдаёт только эту папку и ресурсы клиента, нужные странице (шрифты, логотип).
Без листингов директорий.
"""
from __future__ import annotations

import http.server
import os
import pathlib
import socketserver
import sys

ROOT = pathlib.Path(__file__).resolve().parents[2]
HERE = pathlib.Path(__file__).resolve().parent
ASSETS = ROOT / "src" / "client" / "resources" / "assets" / "zombie" / "fonts"
TYPES = {
    ".html": "text/html; charset=utf-8",
    ".js": "text/javascript; charset=utf-8",
    ".css": "text/css; charset=utf-8",
    ".png": "image/png",
    ".jpg": "image/jpeg",
    ".svg": "image/svg+xml",
    ".ttf": "font/ttf",
    ".json": "application/json; charset=utf-8",
    ".md": "text/markdown; charset=utf-8",
}


class Handler(http.server.BaseHTTPRequestHandler):
    def send(self, body: bytes, ctype: str) -> None:
        self.send_response(200)
        self.send_header("Content-Type", ctype)
        self.send_header("Content-Length", str(len(body)))
        self.send_header("Cache-Control", "no-store")
        self.end_headers()
        self.wfile.write(body)

    def not_found(self) -> None:
        self.send_response(404)
        self.send_header("Content-Length", "0")
        self.end_headers()

    def do_GET(self) -> None:
        path = self.path.split("?")[0]
        if path in ("/", "/index.html"):
            page = HERE / "index.html"
            if page.is_file():
                return self.send(page.read_bytes(), TYPES[".html"])
            return self.not_found()
        if path == "/favicon.ico":
            return self.not_found()
        # Шрифты и логотип из ресурсов клиента: страница ссылается на них относительными
        # путями ../../src/... и ../../art/..., которые браузер с корня сайта сводит к /src/... и /art/...
        if "/assets/zombie/fonts/" in path or path.startswith("/art/"):
            name = path.rsplit("/", 1)[-1]
            candidate = (ASSETS / name) if name.endswith(".ttf") else (ROOT / "art" / name)
            if candidate.is_file():
                return self.send(candidate.read_bytes(), TYPES.get(candidate.suffix, "application/octet-stream"))
            return self.not_found()
        target = (HERE / path.lstrip("/")).resolve()
        if HERE in target.parents and target.is_file():
            return self.send(target.read_bytes(), TYPES.get(target.suffix, "application/octet-stream"))
        self.not_found()

    def log_message(self, *args) -> None:
        pass


class Server(socketserver.ThreadingTCPServer):
    allow_reuse_address = True
    daemon_threads = True


def main() -> int:
    port = int(os.environ.get("PORT") or (sys.argv[1] if len(sys.argv) > 1 else 8093))
    with Server(("0.0.0.0", port), Handler) as srv:
        print(f"ClickGUI live shots on 0.0.0.0:{port}", flush=True)
        srv.serve_forever()
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
