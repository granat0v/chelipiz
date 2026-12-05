#!/usr/bin/env python3
"""Delete ext-stubs types that no original MC source can possibly reference."""
import os, re, sys

MC = '/tmp/dl/mcsrc/src/main/java'
EXT = 'tools/ext-stubs'

# collect explicit imports and (wildcard pkg -> set of identifiers used in files that import it)
explicit = set()
wild_pkgs = set()
# also collect per-file: for wildcard justification we need pkg->files; then identifiers
from collections import defaultdict
wild_files = defaultdict(list)
for dp, _, fns in os.walk(MC):
    for fn in fns:
        if not fn.endswith('.java'):
            continue
        p = os.path.join(dp, fn)
        try:
            txt = open(p, encoding='utf-8', errors='replace').read()
        except Exception:
            continue
        for m in re.finditer(r'^import\s+([\w.]+);', txt, re.M):
            explicit.add(m.group(1))
        for m in re.finditer(r'^import\s+([\w.]+)\.\*;', txt, re.M):
            wild_pkgs.add(m.group(1))
            wild_files[m.group(1)].append(txt)

removed = kept = 0
for dp, _, fns in os.walk(EXT):
    for fn in fns:
        if not fn.endswith('.java'):
            continue
        path = os.path.join(dp, fn)
        rel = os.path.relpath(path, EXT)[:-5].replace('/', '.')
        parts = rel.split('.')
        # find outer type (first Capitalized segment)
        idx = next((i for i, p in enumerate(parts) if p[:1].isupper()), None)
        if idx is None:
            continue
        pkg = '.'.join(parts[:idx])
        simple = parts[idx]
        fqn = '.'.join(parts[:idx + 1])
        justified = fqn in explicit or any(imp.startswith(fqn + '.') for imp in explicit)
        if not justified and pkg in wild_pkgs:
            # identifier appears in some file importing pkg.*
            for txt in wild_files.get(pkg, []):
                if re.search(r'\b' + re.escape(simple) + r'\b', txt):
                    justified = True
                    break
        if not justified and (fqn.startswith('net.fabricmc') or fqn.startswith('com.google.gson')):
            justified = True
        if not justified:
            os.remove(path)
            removed += 1
        else:
            kept += 1
print(f'pollution cleanup: removed={removed} kept={kept}')
