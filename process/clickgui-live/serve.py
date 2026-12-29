#!/usr/bin/env python3
"""Статический сервер страницы «ClickGUI «Папки» в живой игре».

    python3 process/clickgui-live/serve.py            # http://localhost:8094/
    PORT=9000 python3 process/clickgui-live/serve.py  # свой порт

Слушает 0.0.0.0, чтобы страница была доступна снаружи (превью в браузере).
Отдаёт страницу процесса, её кадры, шрифты и логотип клиента, а по ссылкам
`/clickgui.html` и `/preview/…` — прототип ClickGUI и общую галерею превью.
Пути нормализуются как в браузере (сегменты `..` схлопываются), листингов нет.
"""
from __future__ import annotations

import http.server
import os
import pathlib
import posixpath
import socketserver
import sys

ROOT = pathlib.Path(__file__).resolve().parents[2]
HERE = pathlib.Path(__file__).resolve().parent
FONTS = ROOT / "src" / "client" / "resources" / "assets" / "zombie" / "fonts"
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


def inside(base: pathlib.Path, target: pathlib.Path) -> bool:
    try:
        target.relative_to(base)
    except ValueError:
        return False
    return True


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

    def file(self, target: pathlib.Path) -> None:
        if target.is_file():
            return self.send(target.read_bytes(), TYPES.get(target.suffix, "application/octet-stream"))
        return self.not_found()

    def do_GET(self) -> None:
        raw = self.path.split("?")[0]
        # Браузер схлопывает «..» сам; делаем то же, чтобы отдавать ассеты по нормальному пути.
        path = posixpath.normpath("/" + raw.lstrip("/"))
        if raw.endswith("/") and not path.endswith("/"):
            path += "/"
        if path in ("/", "/index.html"):
            return self.file(HERE / "index.html")
        if path == "/favicon.ico":
            return self.not_found()

        if path.startswith("/shots/"):
            target = (HERE / path.lstrip("/")).resolve()
            return self.file(target) if inside(HERE, target) else self.not_found()

        if "/assets/zombie/fonts/" in path or path.startswith("/src/client/resources/assets/zombie/fonts/"):
            return self.file(FONTS / path.rsplit("/", 1)[-1])

        if path.startswith("/art/"):
            return self.file(ROOT / "art" / path.rsplit("/", 1)[-1])

        if path == "/clickgui.html":
            return self.file(ROOT / "clickgui.html")

        if path.startswith("/preview/"):
            target = (ROOT / path.lstrip("/")).resolve()
            return self.file(target) if inside(ROOT / "preview", target) else self.not_found()

        if path.startswith("/captures/"):
            target = (ROOT / path.lstrip("/")).resolve()
            return self.file(target) if inside(ROOT / "captures", target) else self.not_found()

        target = (HERE / path.lstrip("/")).resolve()
        if inside(HERE, target):
            return self.file(target)
        self.not_found()

    def log_message(self, *args) -> None:
        pass


class Server(socketserver.ThreadingTCPServer):
    allow_reuse_address = True
    daemon_threads = True


def main() -> int:
    port = int(os.environ.get("PORT") or (sys.argv[1] if len(sys.argv) > 1 else 8094))
    with Server(("0.0.0.0", port), Handler) as srv:
        print(f"ClickGUI live shots on 0.0.0.0:{port}", flush=True)
        srv.serve_forever()
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
