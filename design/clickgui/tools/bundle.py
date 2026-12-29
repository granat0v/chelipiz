"""Собирает design/clickgui/index.html + css + js + шрифты в design/clickgui.html
(один файл в корне репозитория, открывается без сервера)."""
import base64
import pathlib
import re

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'design/clickgui'
OUT = ROOT / 'design/clickgui.html'
FONTS = ROOT / 'src/client/resources/assets/zombie/fonts'


def b64(name):
    return base64.b64encode((FONTS / name).read_bytes()).decode()


html = (SRC / 'index.html').read_text(encoding='utf-8')

css = ''
for name in ('shell.css', 'designs.css'):
    part = (SRC / name).read_text(encoding='utf-8')
    for face, fn in (('Plex Sans', 'plex-sans.ttf'), ('Plex Mono', 'plex-mono.ttf')):
        part = re.sub(r'@font-face \{ font-family: "%s"; src: url\([^)]+\)' % re.escape(face),
                      '@font-face { font-family: "%s"; src: url(data:font/ttf;base64,%s)' % (face, b64(fn)), part)
    css += part + '\n'
html = re.sub(r'<link rel="stylesheet" href="[^"]+">', '', html)
html = html.replace('<title>', '<style>\n' + css + '\n</style>\n<title>')


def inline(m):
    path = SRC / m.group(1)
    if not path.exists():
        raise SystemExit('нет файла ' + str(path))
    return '<script>\n' + path.read_text(encoding='utf-8') + '\n</script>'


html = re.sub(r'<script src="([^"]+)"></script>', inline, html)
OUT.write_text(html, encoding='utf-8')
print('wrote', OUT.name, round(OUT.stat().st_size / 1024), 'KB')
