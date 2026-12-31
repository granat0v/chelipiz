#!/usr/bin/env python3
"""Builds process/clickgui/src/data.js from the real client source.

The lab mirrors the in-game ClickGUI: module names stay English in the source,
everything the interface shows goes through the Russian table in
src/client/resources/assets/zombie/lang/ru.json (Lang.t in the client).

Reads:
  src/client/java/zombie/client/module/impl/**/*.java  module names, descriptions, categories, settings
  src/client/resources/assets/zombie/lang/ru.json      Russian translations
  src/client/java/zombie/client/module/impl/visual/Ambience.java  the atmosphere layers
  src/client/java/zombie/client/module/impl/InterfaceModule.java  named material constants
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
    """The Russian table of the client, same as Lang.t: missing keys fall back to the source."""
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


def parse_settings(src: str, translate: bool = True):
    tr_ = tr if translate else (lambda t: t)
    found = []
    for m in NUM_RE.finditer(src):
        name, default, lo, hi, step, positional, suffix = m.groups()
        found.append((m.start(), {"t": "num", "n": tr_(name), "v": float(default), "min": float(lo),
                                  "max": float(hi), "step": float(step), "s": suffix or positional or ""}))
    for m in BOOL_RE.finditer(src):
        found.append((m.start(), {"t": "bool", "n": tr_(m.group(1)), "v": m.group(2) == "true"}))
    for m in MODE_RE.finditer(src):
        opts = [m.group(2)] + re.findall(r'"([^"]+)"', m.group(3) or "")
        found.append((m.start(), {"t": "mode", "n": tr_(m.group(1)), "v": tr_(m.group(2)),
                                   "opts": list(dict.fromkeys(tr_(o) for o in opts))}))
    for m in MULTI_RE.finditer(src):
        raw = m.group(2) or ""
        opts = re.findall(r'"([^"]+)"', raw) or re.findall(r'"([^"]+)"', m.group(3) or "")
        if not opts:
            continue
        found.append((m.start(), {"t": "multi", "n": tr_(m.group(1)),
                                   "opts": list(dict.fromkeys(tr_(o) for o in opts)),
                                   "v": list(dict.fromkeys(tr_(o) for o in opts))[:1]}))
    for m in COLOR_RE.finditer(src):
        hexargb = m.group(2)
        # 0xFFRRGGBB (ARGB) -> #RRGGBB for the browser
        found.append((m.start(), {"t": "color", "n": tr_(m.group(1)), "v": "#" + hexargb[2:]}))
    found.sort(key=lambda pair: pair[0])
    # deduplicate by position+type (regexes never overlap, but be safe)
    return [item for _, item in found]


INTERFACE_CONSTS = {"GLASS": "Жидкое стекло", "BLUR": "Размытие"}


def parse_interface(src: str):
    """InterfaceModule is written with named constants; resolve them so the Settings page has real rows."""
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
            # Ambience is tuned on its own page: the column card is only the switch.
            "page": bool(re.search(r"boolean\s+settingsOnPage\(\)\s*\{\s*\n\s*return\s+true\s*;", src)),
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



# Same order as AMBIENCE_LAYERS in ClickGuiScreen.java; BLOOD has no group of its own — the
# blood flowers live on the leaves page, so only the layer's own switch is exported below.
AMB_LAYERS = [
    ("SKY", "Sky & light"),
    ("SNOW", "Snow & frost"),
    ("LEAVES", "Season & leaves"),
    ("BLOOD", "Blood flowers"),
    ("RAIN", "Rain & wind"),
    ("WET", "Wet ground"),
    ("LIGHTNING", "Lightning"),
    ("PARTICLES", "Air particles"),
    ("GRADING", "Cinema grading"),
    ("EVENTS", "Event bursts"),
]


def parse_ambience():
    """Ambience is tuned on its own page: layers, each with a group of settings."""
    path = ROOT / "src/client/java/zombie/client/module/impl/visual/Ambience.java"
    src = path.read_text(encoding="utf-8") if path.is_file() else ""
    by_name = {}
    for m in re.finditer(r'private final \w+Setting (\w+) = add\(new \w+Setting\(\s*"([^"]+)"', src):
        by_name[m.group(1)] = m.group(2)
    all_settings = {s["n"]: s for s in parse_settings(src, translate=False)}
    layers = []
    for key, title in AMB_LAYERS:
        method = AMB_METHOD.get(key, key.lower())
        body = re.search(r'public Setting<\?>\[\] %sSettings\(\)\s*\{(.*?)\n    \}' % method, src, re.S)
        if not body:
            if key == "BLOOD":
                layers.append({"key": key, "title": tr(title), "switch": by_name.get(AMB_SWITCH[key], ""), "settings": []})
            continue
        names = [by_name.get(v) for v in re.findall(r'\b(\w+)\b', body.group(1))]
        names = [n for n in names if n]
        # SKY has no setting of its own: its switch is the Ambience module itself (empty marker).
        switch = "" if key == "SKY" else (by_name.get(AMB_SWITCH.get(key, ""), "") or "")
        rows = [all_settings[n] for n in names if n in all_settings]
        if rows:
            layers.append({"key": key, "title": tr(title), "switch": switch, "settings": rows})
        elif key == "BLOOD":
            # the layer has a switch but borrows the settings of the leaves page
            layers.append({"key": key, "title": tr(title), "switch": switch, "settings": []})
    return layers


AMB_METHOD = {"EVENTS": "event", "BLOOD": "blood"}

AMB_SWITCH = {
    "SKY": "",
    "SNOW": "snowCover",
    "LEAVES": "autumnLeaves",
    "BLOOD": "bloodFlowers",
    "RAIN": "rain3d",
    "WET": "wetEnabled",
    "LIGHTNING": "lightningEnabled",
    "PARTICLES": "worldParticles",
    "GRADING": "postEnabled",
    "EVENTS": "eventParticles",
}


MODULES = parse_modules()
THEMES = parse_themes()
DATA = {
    "cats": CATS,
    "catOrder": ["COMBAT", "MOVEMENT", "VISUALS", "PLAYER", "CLIENT"],
    "modules": MODULES,
    "themes": THEMES,
    # Binds are mouse buttons only (M2 is the middle one). The client keeps them in configs;
    # these are the defaults.
    "binds": {"Esp": "M2", "Chams": "M3", "Zoom": "M3"},
    "ambience": parse_ambience(),
}

OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_text("window.ZOMBIE_DATA = " + json.dumps(DATA, ensure_ascii=False) + ";\n", encoding="utf-8")

print(f"modules: {len(MODULES)}  settings: {sum(len(m['settings']) for m in MODULES)}  themes: {len(THEMES)}"
      f"  ambience layers: {len(DATA['ambience'])}")
from collections import Counter
print("by category:", Counter(m["cat"] for m in MODULES))
print("wrote", OUT.relative_to(ROOT), OUT.stat().st_size, "bytes")
