"""Собирает process/clickgui/index.html в один самодостаточный clickgui.html:
шрифты и стили — внутрь, скрипты — по порядку из разметки."""
import base64, pathlib, re

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'process/clickgui'
OUT = ROOT / 'clickgui.html'
FONTS = ROOT / 'src/client/resources/assets/zombie/fonts'

def b64(name):
    return base64.b64encode((FONTS / name).read_bytes()).decode()

html = (SRC / 'index.html').read_text(encoding='utf-8')

css = (SRC / 'src/app.css').read_text(encoding='utf-8')
for face, fn in [('Plex Sans', 'plex-sans.ttf'), ('Plex Mono', 'plex-mono.ttf')]:
    css = re.sub(r'@font-face \{ font-family: "%s"; src: url\([^)]+\)' % re.escape(face),
                 '@font-face { font-family: "%s"; src: url(data:font/ttf;base64,%s)' % (face, b64(fn)), css)

html = html.replace('<link rel="stylesheet" href="src/app.css">', '<style>\n' + css + '\n</style>')
html = html.replace('<title>Папки — ClickGUI</title>', '<title>Zombie Client — Папки — ClickGUI</title>')

def inline(m):
    path = SRC / m.group(1)
    if not path.exists():
        raise SystemExit('нет файла ' + str(path))
    return '<script>\n' + path.read_text(encoding='utf-8') + '\n</script>'

html, n = re.subn(r'<script src="([^"]+)"></script>', inline, html)
OUT.write_text(html, encoding='utf-8')
print('wrote', OUT.name, round(OUT.stat().st_size / 1024), 'KB, scripts:', n)
