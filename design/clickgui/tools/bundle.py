"""Собирает витрину дизайнов в один файл design/clickgui.html
(шрифты Plex и весь ClickGUI «Папки» внутри — открывается без сервера)."""
import base64
import pathlib
import re

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'design/clickgui'
OUT = ROOT / 'design/clickgui.html'
FONTS = ROOT / 'src/client/resources/assets/zombie/fonts'


def b64(name):
    return base64.b64encode((FONTS / name).read_bytes()).decode()


def inline_css(text, base):
    for face, fn in (('Plex Sans', 'plex-sans.ttf'), ('Plex Mono', 'plex-mono.ttf')):
        text = re.sub(r'@font-face \{ font-family: "%s"; src: url\([^)]+\)' % re.escape(face),
                      '@font-face { font-family: "%s"; src: url(data:font/ttf;base64,%s)' % (face, b64(fn)), text)
    # шрифты витрины (woff2) — тоже внутрь одного файла
    def emb(m):
        f = base / m.group(1)
        if not f.is_file():
            raise SystemExit('нет шрифта ' + str(f))
        return 'url(data:font/woff2;base64,' + base64.b64encode(f.read_bytes()).decode() + ')'
    return re.sub(r'url\("([^"]+\.woff2)"\)', emb, text)


html = (SRC / 'index.html').read_text(encoding='utf-8')

css = ''
for link in re.findall(r'<link rel="stylesheet" href="([^"]+)">', html):
    css += inline_css((SRC / link).read_text(encoding='utf-8'), SRC) + '\n'
html = re.sub(r'<link rel="stylesheet" href="[^"]+">', '', html)
html = html.replace('<title>', '<style>\n' + css + '</style>\n<title>')


def inline_js(m):
    path = SRC / m.group(1)
    if not path.exists():
        raise SystemExit('нет файла ' + str(path))
    return '<script>\n' + path.read_text(encoding='utf-8') + '\n</script>'


html = re.sub(r'<script src="([^"]+)"></script>', inline_js, html)
OUT.write_text(html, encoding='utf-8')
print('wrote', OUT.name, round(OUT.stat().st_size / 1024), 'KB')
