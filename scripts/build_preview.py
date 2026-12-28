#!/usr/bin/env python3
"""Build the static, real-in-game preview gallery.

The manifest is the single source of truth.  ImageMagick is used when available
to make small JPEGs; without it the page falls back to the original PNGs, so the
build still works on a plain Python installation.
"""

from __future__ import annotations

import argparse
import json
import re
import shutil
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
PREVIEW = ROOT / "preview"
MANIFEST = PREVIEW / "manifest.json"
DATA_FILE = PREVIEW / "gallery-data.js"
THUMBNAILS = PREVIEW / "real"
ID_RE = re.compile(r"^[a-zA-Z0-9_-]+$")


class ManifestError(ValueError):
    """Raised when the preview manifest cannot be built safely."""


def load_items() -> list[dict[str, str]]:
    try:
        data = json.loads(MANIFEST.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        raise ManifestError(f"Cannot read {MANIFEST}: {exc}") from exc

    if not isinstance(data, dict) or not isinstance(data.get("items"), list):
        raise ManifestError("manifest.json must contain an 'items' array")

    items: list[dict[str, str]] = []
    seen: set[str] = set()
    required = ("id", "source", "title", "category", "description")
    for number, raw in enumerate(data["items"], start=1):
        if not isinstance(raw, dict):
            raise ManifestError(f"Item {number} must be an object")
        item = {key: raw.get(key, "") for key in required}
        missing = [key for key in required if not isinstance(item[key], str) or not item[key].strip()]
        if missing:
            raise ManifestError(f"Item {number} has empty/invalid fields: {', '.join(missing)}")
        if not ID_RE.fullmatch(item["id"]):
            raise ManifestError(f"Item {number} has an unsafe id: {item['id']!r}")
        if item["id"] in seen:
            raise ManifestError(f"Duplicate preview id: {item['id']}")
        seen.add(item["id"])

        source = (ROOT / item["source"]).resolve()
        try:
            source.relative_to(ROOT.resolve())
        except ValueError as exc:
            raise ManifestError(f"Source must stay inside the repository: {item['source']}") from exc
        if source.suffix.lower() != ".png" or not source.is_file():
            raise ManifestError(f"PNG capture not found: {item['source']}")
        item["source"] = source.relative_to(ROOT.resolve()).as_posix()
        items.append(item)
    return items


def image_tool() -> list[str] | None:
    convert = shutil.which("convert")
    if convert:
        return [convert]
    magick = shutil.which("magick")
    if magick:
        return [magick]
    return None


def make_thumbnail(tool: list[str], source: Path, destination: Path) -> None:
    destination.parent.mkdir(parents=True, exist_ok=True)
    command = tool + [
        str(source),
        "-auto-orient",
        "-thumbnail",
        "960x540>",
        "-strip",
        "-quality",
        "82",
        str(destination),
    ]
    try:
        subprocess.run(command, check=True, capture_output=True, text=True)
    except subprocess.CalledProcessError as exc:
        detail = (exc.stderr or exc.stdout or str(exc)).strip()
        raise ManifestError(f"ImageMagick failed for {source}: {detail}") from exc


def build(items: list[dict[str, str]]) -> None:
    tool = image_tool()
    THUMBNAILS.mkdir(parents=True, exist_ok=True)
    gallery: list[dict[str, str]] = []

    for item in items:
        source = ROOT / item["source"]
        thumbnail = THUMBNAILS / f"{item['id']}.jpg"
        if tool:
            make_thumbnail(tool, source, thumbnail)
            image = thumbnail.relative_to(PREVIEW).as_posix()
        else:
            # A plain Python checkout still gets a working gallery.  The original
            # PNG is also the most faithful preview when no converter is installed.
            image = (Path("..") / item["source"]).as_posix()
        gallery.append(
            {
                "id": item["id"],
                "title": item["title"],
                "category": item["category"],
                "description": item["description"],
                "image": image,
                "original": (Path("..") / item["source"]).as_posix(),
            }
        )

    payload = json.dumps(gallery, ensure_ascii=False, indent=2)
    DATA_FILE.write_text(f"window.ZOMBIE_PREVIEWS = {payload};\n", encoding="utf-8")
    mode = "JPEG thumbnails + original PNG links" if tool else "original PNGs (ImageMagick not installed)"
    print(f"Built {len(gallery)} real preview(s): {mode}")
    print(f"Wrote {DATA_FILE.relative_to(ROOT)}")


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--check",
        action="store_true",
        help="Validate the manifest and source PNGs without writing files",
    )
    args = parser.parse_args()
    try:
        items = load_items()
        if args.check:
            print(f"Manifest OK: {len(items)} preview(s), all source PNGs exist")
        else:
            build(items)
    except ManifestError as exc:
        print(f"error: {exc}", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
