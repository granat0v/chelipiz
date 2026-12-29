#!/usr/bin/env python3
"""Builds process/clickgui/src/data.js from the real client source.

Reads:
  src/client/java/zombie/client/module/impl/**/*.java  module names, descriptions, categories, settings
  src/client/resources/assets/zombie/lang/ru.json      Russian translations
  src/client/java/zombie/client/ui/theme/Presets.java   built-in themes
Writes:
  process/clickgui/src/data.js
"""

from __future__ import annotations

import glob
import json
import os
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[3]
HERE = Path(__file__).resolve().parents[1]
OUT = HERE / "src" / "data.js"

LANG = json.loads((ROOT / "src/client/resources/assets/zombie/lang/ru.json").read_text(encoding="utf-8"))

CATS = {
    "COMBAT": "Бой",
    "MOVEMENT": "Движение",
    "VISUALS": "Визуал",
    "PLAYER": "Игрок",
    "CLIENT": "Клиент",
}

MOD_ORDER = ["FakePlayer", "Sprint", "TargetEsp", "Breadcrumbs", "Esp", "Chams", "HandChams",
             "SwingAnimation", "CustomHand", "Crosshair", "DamageNumbers", "Tags", "KillEffect",
             "TotemPopChams", "Trajectories", "ArrowTrails", "Drops", "Trails", "JumpCircles", "Halo",
             "BlockOutline", "BlockEsp", "HoleEsp", "TnTTimer", "Ambience", "Glint", "FullBright",
             "MotionBlur", "AspectRatio", "BetterMinecraft", "Zoom", "FreeLook", "ItemPhysic",
             "FuckTrash", "NameProtect", "AutoTool", "FastPlace", "AutoArmor", "AutoEat", "ChestStealer",
             "Refill", "Friends", "Replay", "Optimazer", "Sounds", "Commands", "PvpStats", "InterfaceModule"]

DEFAULT_ON = {"InterfaceModule"}


def tr(text: str) -> str:
    return LANG.get(text, text)


def find_files():
    files = {}
    for path in glob.glob(str(ROOT / "src/client/java/zombie/client/module/impl/**/*.java"), recursive=True):
        files[os.path.basename(path)[:-5]] = path
    return files


NUM_RE = re.compile(
    r'new\s+NumberSetting\(\s*"([^"]+)",\s*(-?[\d.]+),\s*(-?[\d.]+),\s*(-?[\d.]+),\s*(-?[\d.]+)'
    r'(?:\s*,\s*"([^"]*)")?\s*\)'
    r'(?:\s*\n?\s*\.suffix\("([^"]*)"\))?')
BOOL_RE = re.compile(r'new\s+BoolSetting\(\s*"([^"]+)",\s*(true|false)')
MODE_RE = re.compile(r'new\s+ModeSetting\(\s*"([^"]+)",\s*"([^"]+)"((?:\s*,\s*"[^"]+")*)\s*\)')
MULTI_RE = re.compile(r'new\s+MultiSetting\(\s*"([^"]+)",\s*(?:List\.of\(([^)]*)\)|[\w.]+)\s*,?\s*((?:"[^"]+"(?:\s*,\s*)?)*)\s*\)')
COLOR_RE = re.compile(r'new\s+ColorSetting\(\s*"([^"]+)",\s*0x([0-9A-Fa-f]{8})')


def parse_settings(src: str):
    found = []
    for m in NUM_RE.finditer(src):
        name, default, lo, hi, step, positional, suffix = m.groups()
        found.append((m.start(), {"t": "num", "n": tr(name), "v": float(default), "min": float(lo),
                                  "max": float(hi), "step": float(step), "s": suffix or positional or ""}))
    for m in BOOL_RE.finditer(src):
        found.append((m.start(), {"t": "bool", "n": tr(m.group(1)), "v": m.group(2) == "true"}))
    for m in MODE_RE.finditer(src):
        opts = [m.group(2)] + re.findall(r'"([^"]+)"', m.group(3) or "")
        found.append((m.start(), {"t": "mode", "n": tr(m.group(1)), "v": tr(m.group(2)),
                                   "opts": list(dict.fromkeys(tr(o) for o in opts))}))
    for m in MULTI_RE.finditer(src):
        raw = m.group(2) or ""
        opts = re.findall(r'"([^"]+)"', raw) or re.findall(r'"([^"]+)"', m.group(3) or "")
        if not opts:
            continue
        found.append((m.start(), {"t": "multi", "n": tr(m.group(1)),
                                   "opts": list(dict.fromkeys(tr(o) for o in opts)),
                                   "v": list(dict.fromkeys(tr(o) for o in opts))[:1]}))
    for m in COLOR_RE.finditer(src):
        hexargb = m.group(2)
        # 0xFFRRGGBB (ARGB) -> #RRGGBB for the browser
        found.append((m.start(), {"t": "color", "n": tr(m.group(1)), "v": "#" + hexargb[2:]}))
    found.sort(key=lambda pair: pair[0])
    # deduplicate by position+type (regexes never overlap, but be safe)
    return [item for _, item in found]


INTERFACE_CONSTS = {"GLASS": "Жидкое стекло", "BLUR": "Размытие"}


def parse_interface(src: str):
    """InterfaceModule is written with named constants; resolve them so the Настройки page has real rows."""
    consts = dict(INTERFACE_CONSTS)
    for m in re.finditer(r'public static final String (\w+) = "([^"]+)"', src):
        consts[m.group(1)] = m.group(2)
    src = re.sub(r'new ModeSetting\(\s*"([^"]+)",\s*(\w+)\s*,\s*(\w+)\s*,\s*(\w+)\s*\)',
                 lambda m: 'new ModeSetting("%s", "%s", "%s", "%s")' % (
                     m.group(1), consts.get(m.group(2), m.group(2)),
                     consts.get(m.group(3), m.group(3)), consts.get(m.group(4), m.group(4))), src)
    return src


def parse_modules():
    files = find_files()
    out = []
    for cls in MOD_ORDER:
        path = files.get(cls)
        if not path:
            print("missing class", cls)
            continue
        src = Path(path).read_text(encoding="utf-8")
        if cls == "InterfaceModule":
            src = parse_interface(src)
        m = re.search(r'super\(\s*"((?:[^"\\]|\\.)*)"\s*,\s*"((?:[^"\\]|\\.)*)"\s*(?:,\s*Category\.(\w+))?', src)
        if not m:
            print("no super()", cls)
            continue
        name, desc, cat = m.groups()
        if not cat:
            cat = "VISUALS" if "extends VisualModule" in src else "?"
        settings = parse_settings(src)
        out.append({
            "cls": cls,
            "name": name,
            "desc": tr(desc),
            "cat": cat,
            "on": cls in DEFAULT_ON,
            "settings": settings,
        })
    return out


def parse_themes():
    src = (ROOT / "src/client/java/zombie/client/ui/theme/Presets.java").read_text(encoding="utf-8")
    themes = []
    for m in re.finditer(r'(dark|light)\("([^"]+)",\s*0x([0-9A-Fa-f]{6}),\s*0x([0-9A-Fa-f]{6}),\s*0x([0-9A-Fa-f]{6}),\s*0x([0-9A-Fa-f]{6})\)', src):
        kind, name, bg, text, a1, a2 = m.groups()
        themes.append({"name": name, "dark": kind == "dark", "bg": "#" + bg, "text": "#" + text,
                       "a1": "#" + a1, "a2": "#" + a2})
    return themes


MODULES = parse_modules()
THEMES = parse_themes()
DATA = {
    "cats": CATS,
    "catOrder": ["COMBAT", "MOVEMENT", "VISUALS", "PLAYER", "CLIENT"],
    "modules": MODULES,
    "themes": THEMES,
    # Sample bind keys on some modules (the client keeps real binds in configs; these are only defaults here)
    "binds": {"Esp": "B", "TargetEsp": "H", "Trajectories": "G", "Zoom": "C", "FreeLook": "V", "Chams": "N"},
}

OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_text("window.ZOMBIE_DATA = " + json.dumps(DATA, ensure_ascii=False) + ";\n", encoding="utf-8")

print(f"modules: {len(MODULES)}  settings: {sum(len(m['settings']) for m in MODULES)}  themes: {len(THEMES)}")
from collections import Counter
print("by category:", Counter(m["cat"] for m in MODULES))
print("wrote", OUT.relative_to(ROOT), OUT.stat().st_size, "bytes")
