#!/usr/bin/env python3
"""Delete ext-stubs types that participate in ambiguity and lack explicit imports in MC sources."""
import os, re

MC = '/tmp/dl/mcsrc/src/main/java'
EXT = 'tools/ext-stubs'
LOG = '/tmp/stuberr.txt'

explicit = set()
for dp, _, fns in os.walk(MC):
    for fn in fns:
        if not fn.endswith('.java'):
            continue
        try:
            txt = open(os.path.join(dp, fn), encoding='utf-8', errors='replace').read()
        except Exception:
            continue
        for m in re.finditer(r'^import\s+([\w.]+);', txt, re.M):
            explicit.add(m.group(1))

log = open(LOG, encoding='utf-8', errors='replace').read()
fqns = set()
for m in re.finditer(r'both class ([\w.]+) in [\w.]+ and class ([\w.]+) in [\w.]+ match', log):
    fqns.add(m.group(1))
    fqns.add(m.group(2))
# also 'reference to X is ambiguous' blocks listing both
for m in re.finditer(r'both (?:class|interface) ([\w.]+) in [\w.]+ and (?:class|interface) ([\w.]+) in [\w.]+ match', log):
    fqns.add(m.group(1)); fqns.add(m.group(2))

removed = 0
for fqn in sorted(fqns):
    if fqn in explicit:
        continue
    # maybe nested: check outer explicit
    outer = fqn
    while '.' in outer:
        outer = outer.rsplit('.', 1)[0]
        if outer in explicit:
            break
    else:
        outer = None
    if outer and outer in explicit:
        continue
    path = os.path.join(EXT, fqn.replace('.', '/') + '.java')
    if os.path.exists(path):
        os.remove(path)
        removed += 1
        print('removed', fqn)
print(f'ambiguous cleanup removed={removed} (candidates={len(fqns)})')
