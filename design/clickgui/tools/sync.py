"""Копирует реальный ClickGUI («Папки») из process/clickgui/src в витрину дизайнов.

Витрина не переписывает интерфейс — она показывает тот же самый ClickGUI
(core.js, parts.js, a_folders.js, data.js, base.css) и накатывает сверху скин.
"""
import pathlib
import shutil

ROOT = pathlib.Path(__file__).resolve().parents[3]
SRC = ROOT / 'process/clickgui/src'
DST = ROOT / 'design/clickgui/src'

for name in ('data.js', 'core.js', 'parts.js'):
    shutil.copyfile(SRC / name, DST / name)
shutil.copyfile(SRC / 'layouts/a_folders.js', DST / 'a_folders.js')
shutil.copyfile(SRC / 'app.css', DST / 'base.css')
print('synced', ', '.join(p.name for p in sorted(DST.iterdir())))
