#!/usr/bin/env python3
"""Generate type-only stubs for external (non-MC) packages imported by mc-stubs."""
import os, re, sys, collections

stub_root = sys.argv[1] if len(sys.argv) > 1 else 'tools/mc-stubs'
out_root = sys.argv[2] if len(sys.argv) > 2 else 'tools/ext-stubs'

JDK_PKGS = ('java.', 'javax.crypto', 'javax.swing', 'javax.management', 'javax.sql',
            'javax.naming', 'javax.net', 'javax.script', 'javax.sound', 'javax.tools',
            'javax.lang', 'javax.annotation.processing', 'jdk.', 'sun.', 'com.sun.')
EXTERNAL_PREFIXES = (
    'com.mojang.', 'org.joml', 'org.slf4j', 'it.unimi.', 'org.jetbrains',
    'com.google.', 'org.apache', 'it.unimi', 'org.ejsf', 'org.antlr',
    'com.sun.', 'javax.', 'org.objectweb', 'jdk.', 'org.jspecify',
    'com.mojang', 'io.netty', 'org.lwjgl',  # lwjgl: only import-stubs for non-GL uses
)
SKIP_PREFIXES = (
    'java.', 'javax.lang', 'net.minecraft.', 'org.spongepowered.asm.mixin',
    'net.fabricmc.',
)

def is_external(qname):
    if any(qname.startswith(p) for p in SKIP_PREFIXES):
        return False
    if qname.startswith('javax.annotation'):
        return True
    if any(qname.startswith(p) for p in JDK_PKGS):
        return False
    return True  # everything else must be materialized (tree types are skipped later)

# collect imports
imports = set()
for dirpath, _, files in os.walk(stub_root):
    for fn in files:
        if not fn.endswith('.java'):
            continue
        try:
            txt = open(os.path.join(dirpath, fn), encoding='utf-8').read()
        except Exception:
            continue
        for m in re.finditer(r'^import\s+(static\s+)?([\w.]+);', txt, re.M):
            q = m.group(2)
            if q.endswith('.*'):
                continue
            if is_external(q):
                imports.add(q)

# also include wildcard roots we care about: nothing (we skip wildcards)

# decide kind: nested types -> file of outer; skip annotations we hand-write? none
by_outer = {}
for q in sorted(imports):
    parts = q.split('.')
    # find outer: try successively shorter prefixes that are top-level (capitalized last part chain)
    # simple rule: outer = package + first capitalized segment
    outer_parts = None
    for i in range(len(parts) - 1, 0, -1):
        seg = parts[i]
        if seg[:1].isupper():
            outer_parts = parts[:i+1]
            break
    if not outer_parts:
        continue
    outer = '.'.join(outer_parts)
    nested = parts[len(outer_parts):]
    by_outer.setdefault(outer, set())
    if nested:
        by_outer[outer].add('.'.join(nested))

# skip packages we hand-wrote
HAND = ('com.mojang.brigadier.Message',)

def indent(s, n):
    return '\n'.join((' ' * n) + line if line.strip() else line for line in s.split('\n'))

count = 0
for outer, nested in sorted(by_outer.items()):
    if outer in HAND or any(outer == h.rsplit('.', 1)[0] and False for h in HAND):
        continue
    if outer == 'com.mojang.brigadier.Message':
        continue
    pkg = outer.rsplit('.', 1)[0]
    simple = outer.rsplit('.', 1)[1]
    # skip if the type already exists in the MC stub tree or hand-written api stubs
    rel = outer.replace('.', '/') + '.java'
    if (os.path.exists(os.path.join(stub_root, rel))
            or os.path.exists(os.path.join('tools/api-stubs', rel))
            or os.path.exists(os.path.join(out_root, rel))):
        continue
    path = os.path.join(out_root, outer.replace('.', '/') + '.java')
    os.makedirs(os.path.dirname(path), exist_ok=True)
    lines = []
    lines.append(f'package {pkg};')
    lines.append('')
    # heuristic kind
    # annotations often referenced as @X or X.class with lowercase usage? unknown; default class
    # if imported as `import a.b.C.D` where C is a known annotation-style? can't know; class is fine unless used as annotation
    if simple.endswith('Exception'):
        decl = f'public class {simple} extends Exception'
        if not simple.endswith('RuntimeException') and not simple.endswith('Throwable'):
            # checked exception (serialVersionUID-less stub)
            pass
        decl += ' implements java.io.Serializable {'
        body = [decl, f'    public {simple}() {{ super(); }}', f'    public {simple}(String message) {{ super(message); }}']
    elif simple.endswith('Error') and simple not in ('JsonError',):
        body = [f'public class {simple} extends Error implements java.io.Serializable {{',
                f'    public {simple}() {{ super(); }}', f'    public {simple}(String message) {{ super(message); }}']
    elif simple.endswith('Throwable'):
        body = [f'public class {simple} extends Throwable implements java.io.Serializable {{',
                f'    public {simple}() {{ super(); }}', f'    public {simple}(String message) {{ super(message); }}']
    elif pkg.endswith('.annotations') or simple in ('Nullable','NotNull','NonNull','MustBeInvokedByOverriders','ApiStatus','VisibleForTesting','Contract','Range','DoNotCall','Unmodifiable','ThreadSafe','NotThreadSafe','Immutable','CheckReturnValue','CanIgnoreReturnValue','ParametersAreNonnullByDefault','ParametersAreNullableByDefault','InlineMe','Beta','Override','Deprecated'):
        body = [f'public @interface {simple} {{']
        # append nested after
        for n in sorted(nested):
            n_simple = n.rsplit('.', 1)[-1]
            body.append(f'    public static class {n_simple} {{ }}')
        body.append('}')
        lines.extend(body)
        open(path, 'w', encoding='utf-8').write('\n'.join(lines) + '\n')
        count += 1
        continue
    else:
        body = [f'public class {simple} {{']
    for n in sorted(nested):
        n_simple = n.rsplit('.', 1)[-1]
        if n_simple.endswith('Exception'):
            body.append(f'    public static class {n_simple} extends Exception {{ public {n_simple}() {{ super(); }} public {n_simple}(String m) {{ super(m); }} }}')
        else:
            body.append(f'    public static class {n_simple} {{ }}')
    body.append('}')
    lines.extend(body)
    open(path, 'w', encoding='utf-8').write('\n'.join(lines) + '\n')
    count += 1

print(f'generated {count} external stubs from {len(imports)} imports -> {out_root}')
