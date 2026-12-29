"""Builds src/client/resources/assets/zombie/fonts/solar_icons.ttf from art/icons/solar_bold_subset.json.

Codepoints are read from Icons.java, so the font always matches the Java constants.
Requires: fonttools, skia-pathops (used to resolve evenodd fill rules into plain contours).
Usage: python3 scripts/build_icon_font.py [--check]
"""
import json
import re
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

import pathops
from fontTools.fontBuilder import FontBuilder
from fontTools.pens.cu2quPen import Cu2QuPen
from fontTools.pens.transformPen import TransformPen
from fontTools.pens.ttGlyphPen import TTGlyphPen
from fontTools.svgLib.path import parse_path

ROOT = Path(__file__).resolve().parent.parent
SUBSET = ROOT / "art/icons/solar_bold_subset.json"
JAVA = ROOT / "src/client/java/zombie/client/render/font/Icons.java"
OUT = ROOT / "src/client/resources/assets/zombie/fonts/solar_icons.ttf"

UPEM = 2048
GRID = 24          # Solar viewBox
MARGIN = 64        # keeps the 24-unit grid inside the em with the same ~8% margin as Phosphor
SCALE = (UPEM - 2 * MARGIN) / GRID
SVG_NS = "{http://www.w3.org/2000/svg}"


def codepoints():
    found = re.findall(r"public static final int (\w+) = 0x([0-9A-Fa-f]+);", JAVA.read_text(encoding="utf-8"))
    return {name: int(cp, 16) for name, cp in found}


def transform_for_grid():
    # SVG y grows down; font y grows up. Flip and scale the 24-grid into the em.
    return (SCALE, 0, 0, -SCALE, MARGIN, UPEM - MARGIN)


def icon_paths(body):
    """Yields (d, evenodd) for every path in the icon body, honouring fill-rule on parents."""
    root = ET.fromstring(f'<svg xmlns="http://www.w3.org/2000/svg">{body}</svg>')

    def walk(node, inherited):
        rule = node.get("fill-rule", inherited)
        if node.tag == SVG_NS + "path":
            yield node.get("d"), rule == "evenodd"
        for child in node:
            yield from walk(child, rule)

    yield from walk(root, "nonzero")


def glyph_for(body):
    shape = pathops.Path()
    pen = shape.getPen()
    t = transform_for_grid()
    parts = []
    for d, evenodd in icon_paths(body):
        part = pathops.Path()
        parse_path(d, TransformPen(part.getPen(), t))
        part.fillType = pathops.FillType.EVEN_ODD if evenodd else pathops.FillType.WINDING
        parts.append(part)
    for part in parts:
        shape = pathops.op(shape, part, pathops.PathOp.UNION, fix_winding=True, keep_starting_points=False)
    ttpen = TTGlyphPen(None)
    shape.draw(Cu2QuPen(ttpen, max_err=0.5, reverse_direction=False))
    return ttpen.glyph()


def build():
    subset = json.loads(SUBSET.read_text(encoding="utf-8"))["icons"]
    cps = codepoints()
    names = sorted(subset, key=lambda k: cps[k])
    glyph_order = [".notdef", "space"] + [f"solar_{k.lower()}" for k in names]
    cmap = {}
    glyphs = {}
    for name in names:
        g = glyph_for(subset[name]["body"])
        gname = f"solar_{name.lower()}"
        glyphs[gname] = g
        cmap[cps[name]] = gname

    fb = FontBuilder(UPEM, isTTF=True)
    fb.setupGlyphOrder(glyph_order)
    fb.setupCharacterMap(cmap)
    empty = TTGlyphPen(None).glyph()
    all_glyphs = {".notdef": empty, "space": empty}
    all_glyphs.update(glyphs)
    fb.setupGlyf(all_glyphs)
    metrics = {n: (UPEM, 0) for n in glyph_order}
    fb.setupHorizontalMetrics(metrics)
    fb.setupHorizontalHeader(ascent=1900, descent=-100)
    fb.setupNameTable({
        "familyName": "Solar Icons",
        "styleName": "Bold",
        "uniqueFontIdentifier": "SolarIcons-Bold-zombie",
        "fullName": "Solar Icons Bold",
        "psName": "SolarIcons-Bold",
        "version": "Version 1.0",
    })
    fb.setupOS2(sTypoAscender=1900, sTypoDescender=-100, sTypoLineGap=0,
                usWinAscent=1900, usWinDescent=100, achVendID="NONE")
    fb.setupPost()
    fb.save(OUT)
    print(f"wrote {OUT.relative_to(ROOT)}: {len(glyphs)} glyphs")


if __name__ == "__main__":
    if "--check" in sys.argv:
        cps = codepoints()
        subset = json.loads(SUBSET.read_text(encoding="utf-8"))["icons"]
        missing = [k for k in cps if k not in subset]
        print("java constants without an icon:", missing)
        sys.exit(1 if missing else 0)
    build()
