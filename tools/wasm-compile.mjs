// Compile the Aquamarine2 client with teavm-javac (real OpenJDK javac compiled to WebAssembly).
// The bundled compiler accepts basename-only file keys, so we seed with our own sources and
// iteratively pull in exactly the stub files that the diagnostics ask for.
import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const PKG = '/tmp/bw/node_modules/@browserrun/java';

fs.copyFileSync(path.join(PKG, 'compiler.wasm-runtime.js'), '/tmp/bw/rt.mjs');
const { load } = await import('file:///tmp/bw/rt.mjs');

const teavm = await load(fs.readFileSync(path.join(PKG, 'compiler.wasm')));
const sdk = new Int8Array(fs.readFileSync(path.join(PKG, 'compile-classlib-teavm.bin')));
const teaLib = new Int8Array(fs.readFileSync(path.join(PKG, 'runtime-classlib-teavm.bin')));

function walk(dir, out) {
  for (const e of fs.readdirSync(dir, { withFileTypes: true })) {
    const p = path.join(dir, e.name);
    if (e.isDirectory()) walk(p, out);
    else if (e.name.endsWith('.java')) out.push(p);
  }
}

// ---- index every candidate file by simple type name ----
const allFiles = [];
for (const base of ['src/client/java', 'tools/mc-stubs', 'tools/ext-stubs', 'tools/api-stubs']) {
  const d = path.join(ROOT, base);
  if (fs.existsSync(d)) walk(d, allFiles);
}
const bySimple = new Map(); // simple name -> [abs paths]
const byFqcn = new Map();   // fqcn -> abs path
const pkgOf = new Map();    // abs path -> package
for (const f of allFiles) {
  const content = fs.readFileSync(f, 'utf8');
  const pm = content.match(/(?:^|\n)\s*package\s+([\w.]+)\s*;/);
  const pkg = pm ? pm[1] : '';
  pkgOf.set(f, pkg);
  const tm = content.match(/(?:^|\n)\s*(?:public\s+|final\s+|abstract\s+)*(?:class|interface|enum|record)\s+(\w+)/);
  if (!tm) continue;
  const simple = tm[1];
  if (!bySimple.has(simple)) bySimple.set(simple, []);
  bySimple.get(simple).push(f);
  const fq = pkg ? pkg + '.' + simple : simple;
  if (!byFqcn.has(fq)) byFqcn.set(fq, f);
}

// ---- seed: our own client sources ----
const ourFiles = [];
walk(path.join(ROOT, 'src/client/java'), ourFiles);
const EXCLUDE = new Set(['Aquamarine2DataGenerator.java', 'FontRenderer.java', 'Logo.java']);
for (const f of Array.from(ourFiles)) if (EXCLUDE.has(path.basename(f))) ourFiles.splice(ourFiles.indexOf(f), 1);
const shimDir = path.join(ROOT, 'tools/wasm-shims');
if (fs.existsSync(shimDir)) walk(shimDir, ourFiles);
const added = new Map(); // key (basename) -> abs path
const seedKeys = new Set();
function addFile(abs, why) {
  const key = path.basename(abs);
  const prev = added.get(key);
  if (prev === abs) return false;
  if (prev && seedKeys.has(key)) {
    console.log(`  !! key conflict on ${key}: seed kept, wanted ${path.relative(ROOT, abs)} (${why})`);
    return false;
  }
  if (prev) console.log(`  !! key collision on ${key}: keeping ${path.relative(ROOT, prev)}, overriding with ${path.relative(ROOT, abs)} (${why})`);
  added.set(key, abs);
  return true;
}
for (const f of ourFiles) { addFile(f, 'seed'); seedKeys.add(path.basename(f)); }

function compileOnce() {
  const c = teavm.exports.createCompiler();
  const diags = [];
  c.onDiagnostic(d => diags.push({
    severity: String(d.severity),
    file: String(d.fileName),
    line: Number(d.lineNumber),
    message: String(d.message),
  }));
  c.setSdk(sdk);
  c.setTeaVMClasslib(teaLib);
  for (const key of added.keys()) {
    const abs = added.get(key);
    c.addSourceFile(key, fs.readFileSync(abs, 'utf8'));
  }
  let ok = false, thrown = null;
  try { ok = c.compile(); } catch (e) { thrown = String(e && e.message || e); }
  return { ok, thrown, diags };
}

function sourceLine(diag) {
  const abs = added.get(diag.file);
  if (!abs) return '';
  const lines = fs.readFileSync(abs, 'utf8').split('\n');
  return lines[diag.line - 1] || '';
}

function resolve(diag) {
  const msg = diag.message;
  const line = sourceLine(diag);

  // import-based resolution (package does not exist / cannot find symbol on import line)
  const imp = line.match(/import\s+(?:static\s+)?([\w.]+)\s*;/);
  if (imp && !imp[1].startsWith('java.') && !imp[1].startsWith('javax.')) {
    const fq = imp[1];
    if (byFqcn.has(fq)) return byFqcn.get(fq);
    const simple = fq.split('.').pop();
    if (bySimple.has(simple)) return bySimple.get(simple)[0];
  }

  // "symbol: class Foo" / "symbol:   variable Foo"
  const sym = msg.match(/symbol:\s+(?:class|interface|enum|record)\s+(\w+)/);
  if (sym) {
    const simple = sym[1];
    const cands = bySimple.get(simple) || [];
    if (cands.length === 1) return cands[0];
    if (cands.length > 1) {
      // prefer import in erroring file, then same package
      const errAbs = added.get(diag.file);
      if (errAbs) {
        const src = fs.readFileSync(errAbs, 'utf8');
        const im = src.match(new RegExp('import\\s+(?:static\\s+)?[\\w.]*\\.' + simple + '\\s*;'));
        if (im) {
          const fq = im[0].replace(/^import\s+(?:static\s+)?/, '').replace(/\s*;$/, '');
          if (byFqcn.has(fq)) return byFqcn.get(fq);
        }
        const errPkg = pkgOf.get(errAbs) || '';
        const same = cands.filter(f => (pkgOf.get(f) || '') === errPkg);
        if (same.length >= 1) return same[0];
      }
      console.log(`  ?? ambiguous ${simple}, candidates: ${cands.map(f => path.relative(ROOT, f)).join(', ')}`);
      return null;
    }
    return null; // type not found anywhere -> real error (or missing platform class)
  }

  // static import / fully-qualified usage on the line
  const fqn = line.match(/import\s+(?:static\s+)?([\w.]+)\s*;/) || line.match(/\b((?:net|com|org|io|javax)\.[\w.]+)\b/);
  if (fqn) {
    const fq = fqn[1];
    if (byFqcn.has(fq)) return byFqcn.get(fq);
    const simple = fq.split('.').pop();
    if (bySimple.has(simple)) return bySimple.get(simple)[0];
  }
  return null;
}

const seenErr = new Set();
let lastErrCount = 0;
for (let round = 1; round <= 60; round++) {
  const t0 = Date.now();
  const { ok, thrown, diags } = compileOnce();
  const errors = diags.filter(d => d.severity === 'error');
  console.log(`round ${round}: ok=${ok} errors=${errors.length} files=${added.size} ms=${Date.now() - t0}${thrown ? ' THROWN=' + thrown : ''}`);
  if (ok && errors.length === 0) {
    let outs = null;
    try { outs = typeof (teavm.exports.createCompiler) === 'function' ? null : null; } catch {}
    console.log('COMPILE_OK');
    // count outputs via a fresh listing (recompile not needed: reuse last compiler is gone; report keys instead)
    console.log('added files:', added.size);
    process.exit(0);
  }
  const addedThisRound = new Set();
  const BROKEN_ANNO = new Set(['Environment','Mixin','Inject','At','Unique','Shadow','Final','Mutable','Overwrite','Retention','Target','Documented','Inherited','Repeatable','AliasFor','Nullable','NotNull']);
  const annoLine = /@(Environment|Mixin|Inject|At|Unique|Shadow|Final|Mutable|Overwrite)\b/;
  const isAnnoGap = (d) => {
    const m = d.message.match(/symbol:\s+(?:class|interface|enum|record)\s+(\w+)/);
    if (m && BROKEN_ANNO.has(m[1])) return true;
    const line = sourceLine(d);
    if (annoLine.test(line)) return true;
    return false;
  };
  const ourRaw = errors.filter(d => seedKeys.has(d.file));
  const ourErrs = ourRaw.filter(d => !isAnnoGap(d));
  const annoGaps = ourRaw.length - ourErrs.length;
  if (annoGaps > 0) console.log(`  (annotation sdk-gap errors ignored: ${annoGaps})`);
  if (ourErrs.length === 0 && errors.length > 0) {
    console.log('OUR_FILES_CLEAN (remaining errors are stub-only)');
    let n = 0;
    for (const d of errors) { if (n++ >= 5) break; console.log(`  stub: ${d.file}:${d.line} ${d.message.split('\n')[0]}`); }
    process.exit(0);
  }
  for (const d of ourErrs) {
    console.log(`  OUR ${d.file}:${d.line} ${d.message.replace(/\n/g, ' | ')}`);
  }
  for (const d of errors) {
    const sig = `${d.file}:${d.line}:${d.message}`;
    if (seenErr.has(sig)) continue;
    seenErr.add(sig);
    const next = resolve(d);
    if (next && !Array.from(added.values()).includes(next)) {
      if (addFile(next, `req by ${d.file}:${d.line}`)) addedThisRound.add(next);
    }
  }
  if (addedThisRound.size === 0) {
    console.log('no more resolvable errors; remaining distinct errors:', seenErr.size, 'last round errors:', errors.length);
    // print up to 40 remaining
    let shown = 0;
    for (const d of errors) {
      if (shown++ >= 40) break;
      console.log(`  REMAIN ${d.file}:${d.line} ${d.message.replace(/\n/g, ' | ')}`);
    }
    if (errors.length > 0) process.exit(1);
    process.exit(0);
  }
  if (errors.length === lastErrCount && addedThisRound.size === 0) break;
  lastErrCount = errors.length;
}
console.log('round limit reached');
process.exit(1);
