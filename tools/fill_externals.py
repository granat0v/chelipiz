#!/usr/bin/env python3
"""Iteratively compile stubs and materialize missing external types until clean."""
import os, re, subprocess, sys, shutil

JAVAC = '/tmp/dl/toolkit/bin/java/linux-x86_64/bin/javac'
SRCROOTS = ['tools/mc-stubs', 'tools/ext-stubs', 'tools/api-stubs']
OUT = 'tools/out-stubs'
EXT = 'tools/ext-stubs'
JDK_PKGS = ('java.', 'javax.crypto', 'javax.swing', 'javax.management', 'javax.sql',
            'javax.naming', 'javax.net', 'javax.script', 'javax.sound', 'javax.tools',
            'javax.lang', 'javax.annotation.processing', 'jdk.', 'sun.', 'com.sun.')

def all_sources():
    files = []
    for r in SRCROOTS:
        for dp, _, fns in os.walk(r):
            for fn in fns:
                if fn.endswith('.java'):
                    files.append(os.path.join(dp, fn))
    return files

def compile_all():
    shutil.rmtree(OUT, ignore_errors=True)
    os.makedirs(OUT, exist_ok=True)
    cmd = [JAVAC, '--release', '21', '-encoding', 'UTF-8', '-nowarn', '-Xmaxerrs', '3000',
           '-d', OUT, '-sourcepath', ':'.join(SRCROOTS)] + all_sources()
    r = subprocess.run(cmd, capture_output=True, text=True)
    return r.stdout + r.stderr

def find_existing(fqn):
    rel = fqn.replace('.', '/') + '.java'
    for root in SRCROOTS:
        p = os.path.join(root, rel)
        if os.path.exists(p):
            return p
    return None

def split_fqn(fqn):
    parts = fqn.split('.')
    # package = leading all-lowercase segments; outer = first Capitalized; rest = nested
    i = 0
    while i < len(parts) and parts[i][:1].islower():
        i += 1
    pkg_parts, type_parts = parts[:i], parts[i:]
    return '.'.join(pkg_parts), type_parts

def header_for(simple, kind, arity, extends=None):
    tparams = '<' + ', '.join('T' + str(k + 1) for k in range(arity)) + '>' if arity > 0 else ''
    ext = f' extends {extends}' if extends else ''
    if simple.endswith('Exception'):
        return (f'public {kind} {simple}{tparams} extends Exception implements java.io.Serializable {{\n'
                f'    public {simple}() {{ super(); }}\n'
                f'    public {simple}(String message) {{ super(message); }}\n}}')
    return f'public {kind} {simple}{tparams}{ext} {{\n}}'

def ensure_top_level(fqn, arity=0, kind='class'):
    pkg, types = split_fqn(fqn)
    if not types:
        return False
    if any(pkg.startswith(p) or fqn.startswith(p) for p in JDK_PKGS):
        return False
    simple = types[0]
    path = os.path.join(EXT, (pkg + '.' + simple).replace('.', '/') + '.java') if pkg else os.path.join(EXT, simple + '.java')
    if find_existing((pkg + '.' + simple) if pkg else simple):
        # maybe upgrade arity
        p = find_existing((pkg + '.' + simple) if pkg else simple)
        if p.startswith(EXT) and arity > 0:
            txt = open(p, encoding='utf-8').read()
            m = re.search(r'public (?:class|interface|enum) ' + re.escape(simple) + r'(?!<\w)', txt)
            if m:
                tparams = '<' + ', '.join('T' + str(k + 1) for k in range(arity)) + '>'
                txt = txt[:m.end()] + tparams + txt[m.end():]
                open(p, 'w', encoding='utf-8').write(txt)
                return True
        return False
    os.makedirs(os.path.dirname(path), exist_ok=True)
    open(path, 'w', encoding='utf-8').write(
        (f'package {pkg};\n\n' if pkg else '\n') + header_for(simple, kind, arity) + '\n')
    return True

def ensure_nested(fqn, arity=0):
    pkg, types = split_fqn(fqn)
    if len(types) < 2:
        return False
    top_fqn = (pkg + '.' + types[0]) if pkg else types[0]
    if not ensure_top_level(top_fqn):
        # exists already
        pass
    p = find_existing(top_fqn)
    if not p:
        return False
    if not p.startswith(EXT):
        return False  # in-tree nested: mc-stubs should already have it
    txt = open(p, encoding='utf-8').read()
    changed = False
    for i in range(1, len(types)):
        name = types[i]
        # check if already declared at any nesting
        existing = re.search(r'\b(?:class|interface|enum) ' + re.escape(name) + r'(<[^>]*>)?', txt)
        if existing:
            if arity > 0 and not existing.group(1):
                tparams0 = '<' + ', '.join('T' + str(k + 1) for k in range(arity)) + '>'
                decl0 = existing.group(0)
                txt = txt.replace(decl0, decl0 + tparams0, 1)
                open(p, 'w', encoding='utf-8').write(txt)
                return True
            continue
        # insert before last closing brace
        idx = txt.rstrip().rfind('}')
        tparams = '<' + ', '.join('T' + str(k + 1) for k in range(arity)) + '>' if arity > 0 else ''
        decl = f'    public static class {name}{tparams} {{\n    }}\n'
        txt = txt[:idx] + decl + txt[idx:]
        changed = True
    if changed:
        open(p, 'w', encoding='utf-8').write(txt)
        return True
    return False

def imports_of(fpath):
    explicit, wild = [], []
    try:
        for line in open(fpath, encoding='utf-8'):
            m = re.match(r'import\s+([\w.*]+);', line)
            if m:
                q = m.group(1)
                if q.endswith('.*'):
                    wild.append(q[:-2])
                else:
                    explicit.append(q)
    except Exception:
        pass
    return explicit, wild

def candidates(fpath, simple):
    explicit, wild = imports_of(fpath)
    cands = []
    for q in explicit:
        if q.rsplit('.', 1)[1] == simple:
            cands.append(q)  # full fqn incl nested path
    if cands:
        return cands
    cands += [w + '.' + simple for w in wild if not w.startswith(('java.', 'javax.', 'jdk.', 'net.minecraft'))]
    return cands

def cleanup_bad_dirs():
    removed = 0
    for root, dirs, files in os.walk(EXT):
        for d in list(dirs):
            if d[:1].isupper():
                shutil.rmtree(os.path.join(root, d), ignore_errors=True)
                removed += 1
    return removed

def main():
    cleanup_bad_dirs()
    for it in range(15):
        log = compile_all()
        nerr = len(re.findall(r'error:', log))
        print(f'iter {it}: errors={nerr}')
        if nerr == 0:
            print('CLEAN')
            return 0
        gen = 0
        # cannot find symbol
        for m in re.finditer(
                r'([^\s:]+\.java):(\d+): error: cannot find symbol[\s\S]{0,2000}?symbol:\s+(?:class|interface)\s+([\w.$]+)', log):
            fpath, sym = m.group(1), m.group(3)
            simple = sym.split('.')[-1]
            if not simple[:1].isupper():
                continue
            for fqn in candidates(fpath, simple):
                if find_existing(fqn):
                    continue
                if ensure_nested(fqn) or ensure_top_level(fqn):
                    gen += 1
        # generic arity
        for m in re.finditer(r'([^\s:]+\.java):(\d+): error: type (\w+) does not take parameters', log):
            fpath, lineno, name = m.group(1), int(m.group(2)), m.group(3)
            try:
                line = open(fpath, encoding='utf-8').readlines()[lineno - 1]
            except Exception:
                continue
            mm = re.search(re.escape(name) + r'<([^<>]*(?:<[^<>]*>[^<>]*)*)>', line)
            arity = 1
            if mm:
                inner, depth, commas = mm.group(1), 0, 0
                for ch in inner:
                    if ch == '<':
                        depth += 1
                    elif ch == '>':
                        depth -= 1
                    elif ch == ',' and depth == 0:
                        commas += 1
                arity = commas + 1
            for fqn in candidates(fpath, name):
                if ensure_nested(fqn, arity=arity):
                    gen += 1
                elif ensure_top_level(fqn, arity=arity):
                    gen += 1
                else:
                    # existing top-level: bump arity if smaller
                    p = find_existing(fqn)
                    if p and p.startswith(EXT):
                        txt = open(p, encoding='utf-8').read()
                        m2 = re.search(r'public (?:class|interface) ' + re.escape(fqn.rsplit('.',1)[-1]) + r'(<[^>]*>)?', txt)
                        if m2:
                            cur = 0
                            if m2.group(1):
                                cur = m2.group(1).count(',') + 1
                            if arity > cur:
                                tparams = '<' + ', '.join('T' + str(k+1) for k in range(arity)) + '>'
                                old_decl = m2.group(0)
                                new_decl = re.sub(r'(<[^>]*>)?$', '', old_decl) + tparams
                                open(p, 'w', encoding='utf-8').write(txt.replace(old_decl, new_decl, 1))
                                gen += 1
        # location: package X (fully-qualified usage without import)
        for m in re.finditer(
                r'([^\s:]+\.java):(\d+): error: cannot find symbol[\s\S]{0,2000}?symbol:\s+(?:class|interface)\s+([\w.$]+)\s+location:\s+package\s+([\w.]+)', log):
            fpath, sym, pkg = m.group(1), m.group(3), m.group(4)
            simple = sym.split('.')[-1]
            if not simple[:1].isupper():
                continue
            fqn = pkg + '.' + simple
            if ensure_nested(fqn) or ensure_top_level(fqn):
                gen += 1
        # location: interface/class X (nested type of X)
        for m in re.finditer(
                r'([^\s:]+\.java):(\d+): error: cannot find symbol[\s\S]{0,2000}?symbol:\s+(?:class|interface)\s+([\w.$]+)\s+location:\s+(?:interface|class|enum)\s+([\w.$]+)', log):
            fpath, sym, outer = m.group(1), m.group(3), m.group(4)
            simple = sym.split('.')[-1]
            if not simple[:1].isupper() or '.' in sym:
                continue
            for base in candidates(fpath, outer.split('.')[-1]):
                fqn = base + '.' + simple
                if ensure_nested(fqn) or ensure_top_level(fqn):
                    gen += 1
        # interface expected here -> flip the caret type to an interface
        for m in re.finditer(
                r'([^\s:]+\.java):(\d+): error: interface expected here([\s\S]{0,2000}?)(?=\n[^\s:]+\.java:\d+:|$)', log):
            fpath, codeblk = m.group(1), m.group(3)
            lines = [l for l in codeblk.split('\n') if l.strip()]
            if len(lines) < 2:
                continue
            code, caret = lines[0], lines[1]
            col = caret.find('^')
            if col < 0:
                continue
            mm = re.search(r'[A-Z]\w*$', code[:col])
            if not mm:
                continue
            name = mm.group(0)
            target = None
            for cand in candidates(fpath, name):
                fp = os.path.join(EXT, cand.replace('.', '/') + '.java')
                if os.path.exists(fp):
                    target = fp
                    break
            if not target:
                continue
            src = open(target, encoding='utf-8').read()
            if re.search(r'public (class|record) ' + name + r'\b', src):
                src = re.sub(r'public class ' + name + r'\b', 'public interface ' + name, src, count=1)
                # generic interface if usage has type args on that line
                if re.search(r'\b' + name + r'<', code) and '<' not in src.split('\n')[0]:
                    src = src.replace('public interface ' + name,
                                      'public interface ' + name + '<T1>', 1)
                    # methods returning T1-ish are fine as-is (throwing bodies)
                open(target, 'w', encoding='utf-8').write(src)
                gen += 1

        # wrong number of type arguments -> set arity from usage at caret
        for m in re.finditer(r'([^\s:]+\.java):(\d+): error: wrong number of type arguments; required \d+', log):
            fpath, lineno = m.group(1), int(m.group(2))
            # code + caret follow
            rest = log[m.end():m.end() + 800]
            lines = rest.split('\n')
            while lines and lines[0].strip() == '':
                lines.pop(0)
            if len(lines) < 2:
                continue
            code_line, caret_line = lines[0], lines[1]
            col = caret_line.find('^')
            if col < 0 or col >= len(code_line):
                continue
            mm = re.match(r'([A-Z]\w*)', code_line[col:])
            if not mm:
                # caret may sit on '<' — take the identifier before it
                before = code_line[:col]
                mm = re.search(r'([A-Z]\w*)\s*$', before)
                if not mm:
                    continue
                name = mm.group(1)
                gm0 = re.search(re.escape(name) + r'<', code_line)
                if not gm0:
                    continue
                col = gm0.end() - 1  # point at '<'
            else:
                name = mm.group(1)
            # count type args of Name<...> on this line (first occurrence at/after col)
            sub = code_line[col:]
            gm = re.search(re.escape(name) + r'<', sub)
            arity = 0
            if gm:
                i = col + gm.end()
                depth, commas = 0, 0
                while i < len(code_line):
                    ch = code_line[i]
                    if ch == '<':
                        depth += 1
                    elif ch == '>':
                        depth -= 1
                        if depth == 0:
                            break
                    elif ch == ',' and depth == 1:
                        commas += 1
                    i += 1
                arity = commas + 1
            if arity <= 0:
                continue
            for fqn in candidates(fpath, name):
                p = find_existing(fqn)
                if not p or not p.startswith(EXT):
                    continue
                txt = open(p, encoding='utf-8').read()
                simple = fqn.rsplit('.', 1)[-1]
                m2 = re.search(r'public (?:class|interface) ' + re.escape(simple) + r'(\s*)(<[^>]*>)?', txt)
                if not m2:
                    continue
                cur = (m2.group(2).count(',') + 1) if m2.group(2) else 0
                if cur != arity:
                    tparams = '<' + ', '.join('T' + str(k+1) for k in range(arity)) + '>'
                    old_decl = m2.group(0)
                    new_decl = 'public ' + ('class' if ' class ' in old_decl else 'interface') + ' ' + simple + tparams
                    open(p, 'w', encoding='utf-8').write(txt.replace(old_decl, new_decl, 1))
                    gen += 1
        # interface flips
        for pat, want in ((r'interface expected here', 'interface'), (r'no interface expected here', 'class')):
            for m in re.finditer(pat, log):
                # parse: file:line: error: PAT\n<code>\n<caret>
                start = m.start()
                # walk back to the file:line header
                hm = None
                for hm in re.finditer(r'([^\s:]+\.java):(\d+): error: ' + pat, log[:start + 200]):
                    pass
                if not hm:
                    continue
                fpath, lineno = hm.group(1), int(hm.group(2))
                # code + caret lines follow
                rest = log[hm.end():hm.end() + 1200]
                lines = [l for l in rest.split('\n')]
                while lines and lines[0].strip() == '':
                    lines.pop(0)
                if len(lines) < 2:
                    continue
                code_line = lines[0]
                caret_line = lines[1]
                col = caret_line.find('^')
                simple = None
                if col >= 0 and col < len(code_line):
                    mm2 = re.match(r'[\w.$]+', code_line[col:])
                    if mm2:
                        simple = mm2.group(0).split('.')[-1]
                if not simple or not simple[:1].isupper():
                    continue
                for fqn in candidates(fpath, simple):
                    p = find_existing(fqn)
                    if not p or not p.startswith(EXT):
                        continue
                    txt = open(p, encoding='utf-8').read()
                    if want == 'interface' and re.search(r'public class ' + re.escape(simple) + r'\b', txt):
                        open(p, 'w', encoding='utf-8').write(
                            re.sub(r'public class (' + re.escape(simple) + r')\b', r'public interface \1', txt, count=1))
                        gen += 1
                    elif want == 'class' and re.search(r'public interface ' + re.escape(simple) + r'\b', txt):
                        open(p, 'w', encoding='utf-8').write(
                            re.sub(r'public interface (' + re.escape(simple) + r')\b', r'public class \1', txt, count=1))
                        gen += 1
        if gen == 0:
            open('/tmp/stuberr.txt', 'w').write(log)
            print('stuck; log -> /tmp/stuberr.txt')
            return 1
    open('/tmp/stuberr.txt', 'w').write(log)
    return 1

if __name__ == '__main__':
    sys.exit(main())
