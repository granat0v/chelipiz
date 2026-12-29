import base64, pathlib, re

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'process/clickgui'
OUT = ROOT / 'clickgui.html'
FONTS = ROOT / 'src/client/resources/assets/zombie/fonts'

def b64(name):
    return base64.b64encode((FONTS / name).read_bytes()).decode()

css = (SRC / 'src/app.css').read_text(encoding='utf-8')
for face, fn in [('Plex Sans', 'plex-sans.ttf'), ('Plex Mono', 'plex-mono.ttf'), ('Phosphor', 'phosphor_ui.ttf')]:
    css = re.sub(r'@font-face \{ font-family: "%s"; src: url\([^)]+\)' % re.escape(face),
                 '@font-face { font-family: "%s"; src: url(data:font/ttf;base64,%s)' % (face, b64(fn)), css)

scripts = []
for name in ['data.js', 'core.js', 'parts.js', 'render.js', 'ui.js']:
    scripts.append((SRC / 'src' / name).read_text(encoding='utf-8'))
layout_files = sorted((SRC / 'src/layouts').glob('*.js'))
layout_js = '\n'.join(f.read_text(encoding='utf-8') for f in layout_files)
app_js = (SRC / 'src/app.js').read_text(encoding='utf-8')

html = f'''<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Zombie Client — ClickGUI: 25 лаяутов</title>
<style>
{css}
</style>
</head>
<body>
<div id="lab">
  <header class="lab-bar">
    <div class="lab-brand">
      <span class="mark" aria-hidden="true"></span>
      <span class="name">Zombie</span>
      <span class="what">ClickGUI lab</span>
    </div>
    <div class="lab-tabs-wrap">
      <button class="lab-arrow" id="tabsPrev" type="button" aria-label="Лаяуты назад" title="Назад · [">‹</button>
      <nav class="lab-tabs" id="layoutTabs" aria-label="Лаяуты"></nav>
      <button class="lab-arrow" id="tabsNext" type="button" aria-label="Лаяуты вперёд" title="Вперёд · ]">›</button>
    </div>
    <div class="lab-tools">
      <label class="lab-select"><span>лаяут</span><select id="layoutSelect" aria-label="Лаяут"></select></label>
      <label class="lab-select"><span>тема</span><select id="themeSelect" aria-label="Тема"></select></label>
      <button class="lab-btn" id="resetBtn" type="button" title="Сбросить правки модулей и настройки">сброс</button>
    </div>
  </header>

  <div class="lab-stage" id="stage">
    <div class="lab-viewport" id="viewport">
      <div class="lab-screen" id="screen"></div>
    </div>
  </div>

  <footer class="lab-foot" id="layoutNotes"></footer>
</div>
<script>
{scripts[0]}
</script>
<script>
{scripts[1]}
</script>
<script>
{scripts[2]}
</script>
<script>
{scripts[3]}
</script>
<script>
{scripts[4]}
</script>
<script>window.LAYOUTS = [];</script>
<script>
{layout_js}
</script>
<script>
{app_js}
</script>
</body>
</html>
'''

OUT.write_text(html, encoding='utf-8')
print('wrote', OUT.name, round(OUT.stat().st_size / 1024), 'KB, layouts:', len(layout_files))
