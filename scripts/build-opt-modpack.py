#!/usr/bin/env python3
"""Builds a verified Modrinth .mrpack from modpack/pack-manifest.json.

Resolves real download URLs, file sizes, SHA-1, and SHA-512 hashes directly
from https://api.modrinth.com/v2/ so the resulting .mrpack imports cleanly into
Modrinth App, Prism Launcher, or ATLauncher with zero rehosted JARs.
"""

from __future__ import annotations

import json
import sys
import urllib.parse
import urllib.request
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
MANIFEST_PATH = ROOT / "modpack" / "pack-manifest.json"
OUT_PATH = ROOT / "modpack" / "zombie-fps-boost-1.21.11.mrpack"


def fetch_json(url: str):
    req = urllib.request.Request(url, headers={"User-Agent": "zombie-client-pack-builder/1.0"})
    with urllib.request.urlopen(req, timeout=30) as resp:
        return json.load(resp)


def resolve_version(entry: dict) -> dict:
    if entry.get("versionId"):
        return fetch_json(f"https://api.modrinth.com/v2/version/{entry['versionId']}")
    pid = entry["projectId"]
    loaders = urllib.parse.quote(json.dumps(["fabric"]))
    gv = urllib.parse.quote(json.dumps(["1.21.11"]))
    versions = fetch_json(f"https://api.modrinth.com/v2/project/{pid}/version?loaders={loaders}&game_versions={gv}")
    want = entry["versionNumber"]
    for v in versions:
        if v.get("version_number") == want or want in v.get("name", ""):
            return v
    if versions:
        print(f"WARN: exact version {want} not found for {entry['name']}, using {versions[0]['version_number']}", file=sys.stderr)
        return versions[0]
    raise RuntimeError(f"No Modrinth Fabric 1.21.11 version found for {entry['name']} ({pid})")


def main() -> int:
    manifest = json.loads(MANIFEST_PATH.read_text(encoding="utf-8"))
    files = []
    for entry in manifest["mods"]:
        ver = resolve_version(entry)
        primary = next((f for f in ver["files"] if f.get("primary")), ver["files"][0])
        files.append({
            "path": f"mods/{primary['filename']}",
            "hashes": {
                "sha1": primary["hashes"]["sha1"],
                "sha512": primary["hashes"]["sha512"],
            },
            "env": {"client": "required", "server": "unsupported"},
            "downloads": [primary["url"]],
            "fileSize": primary["size"],
        })
        print(f"OK  {entry['name']:24s} -> {primary['filename']} ({primary['size']} B)")

    index = {
        "formatVersion": 1,
        "game": "minecraft",
        "versionId": manifest["versionId"],
        "name": manifest["name"],
        "summary": manifest["summary"],
        "files": files,
        "dependencies": manifest["dependencies"],
    }

    OUT_PATH.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(OUT_PATH, "w", compression=zipfile.ZIP_DEFLATED) as zf:
        zf.writestr("modrinth.index.json", json.dumps(index, indent=2, ensure_ascii=False))
    print(f"\nWrote {OUT_PATH} ({len(files)} mods)")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
