/* Режим «Шрифты»: десять шрифтовых образцов на одном и том же окне ClickGUI
   (все — на эффектах «Глоу», чтобы сравнение шло только по буквам).
   Каждый образец — отдельный экран 960×540; листается кнопками над сценой, клавишами 1–0 и ←/→. */
(() => {
  const { h } = window.Core;
  const Core = window.Core;
  const D = window.ZOMBIE_DATA;

  let inFonts = (window.LAB_MODE || 'designs') === 'fonts';

  const box = document.getElementById('fontMode');
  const stageEl = document.getElementById('fontStage');
  const barEl = document.getElementById('fontBar');
  if (!box || !stageEl || !barEl) return;

  // ---------------------------------------------------------------- десять начертаний
  // «vary» — необязательные оси вариативного шрифта (font-variation-settings)
  const SPECIMENS = [
    { id: 'unbounded', name: 'Unbounded', family: '"Unbounded", sans-serif', weight: 300, size: 14.5, spacing: '0',
      vary: '"wdth" 100',
      note: 'Широкий геометрический гротеск, вес 300 — размашистые округлые буквы, характер без декора.' },
    { id: 'daysone', name: 'Days One', family: '"Days One", sans-serif', weight: 400, size: 15.5, spacing: '0',
      note: 'Плотный широкий дисплейный, одно начертание — тяжёлые, уверенные имена в духе гоночных вывесок.' },
    { id: 'jura', name: 'Jura', family: '"Jura", sans-serif', weight: 500, size: 17.5, spacing: '.01em',
      vary: '"wdth" 100',
      note: 'Технологичный широкий гротеск с плавными переходами — «футуристичный» без кислоты.' },
    { id: 'tektur', name: 'Tektur', family: '"Tektur", sans-serif', weight: 500, size: 17.5, spacing: '.01em',
      vary: '"wdth" 100',
      note: 'Угловатый инженерный гротеск (есть ось ширины) — собранный, «чертёжный» вид.' },
    { id: 'exo2', name: 'Exo 2', family: '"Exo 2", sans-serif', weight: 450, size: 17, spacing: '.005em',
      note: 'Широкий техно-гротеск, вес 450 — открытые формы, много воздуха между буквами.' },
    { id: 'advent', name: 'Advent Pro', family: '"Advent Pro", sans-serif', weight: 450, size: 17.5, spacing: '.01em',
      vary: '"wdth" 135',
      note: 'Растянут по оси ширины до 135 — буквально «широкий и стильный», но всё ещё читаемый.' },
    { id: 'scada', name: 'Scada', family: '"Scada", sans-serif', weight: 400, size: 17, spacing: '.01em',
      note: 'Геометрический с широкими апертурами (400/700) — строгий, приборный, с кириллицей.' },
    { id: 'sofia', name: 'Sofia Sans', family: '"Sofia Sans", sans-serif', weight: 500, size: 16.5, spacing: '.005em',
      vary: '"wdth" 100',
      note: 'Современный широкий гротеск, вес 500 — ровный, чуть размашистый, без «нейросетевой» мягкости.' },
    { id: 'murecho', name: 'Murecho', family: '"Murecho", sans-serif', weight: 500, size: 17.5, spacing: '.005em',
      note: 'Японский по происхождению гротеск с полной кириллицей — широкие открытые знаки, ровный ритм.' },
    { id: 'ruda', name: 'Ruda', family: '"Ruda", sans-serif', weight: 500, size: 16.5, spacing: '.005em',
      note: 'Широкий гротеск с крупной x-высотой и каплевидными окончаниями — «спортивный» характер.' },
  ];

  // ---------------------------------------------------------------- образец
  const GLOW = (window.SKINS || []).find(s => s.id === 'glow') || {};
  const THEME = D.themes[0];
  const TOKENS = ['--bg', '--panel', '--panel-2', '--well', '--text', '--dim', '--faint',
    '--line', '--line-strong', '--accent', '--accent-2', '--on-accent', '--shadow'];

  // стили «Глоу» подключаем один раз (они уже собраны в skins.js и привязаны к data-skin="glow")
  if (GLOW._css) {
    let st = document.querySelector('style[data-skin-css="glow"]');
    if (!st) {
      st = document.createElement('style');
      st.dataset.skinCss = 'glow';
      st.textContent = GLOW._css;
      document.head.append(st);
    }
  }

  // для каждого образца — своё семейство поверх стилей «Глоу»
  const cssFor = (s) => {
    const pre = '.lab-screen[data-skin="glow"][data-spec="' + s.id + '"] ';
    return [
      '.fld-card-name', '.fld-brand', '.fld-pop-name', '.gui-modal-head b',
    ].map(sel => pre + sel).join(',\n') + ' { font-family: ' + s.family + '; font-weight: ' + s.weight + '; letter-spacing: ' + s.spacing + ';' + (s.vary ? ' font-variation-settings: ' + s.vary + ';' : '') + ' }\n' +
      // как в референсе: одна гарнитура на весь интерфейс окна (кроме моно-метаданных)
      pre + '.gui, ' + pre + '.gui :where(button, input, select, .fld-card-desc, .fld-tab) { font-family: ' + s.family + '; }\n' +
      pre + '.fld-tab { font-weight: 400; }\n' +
      pre + '.fld-card-name { font-size: ' + s.size + 'px; line-height: 1.16; }\n' +
      pre + '.fld-brand { font-size: 14px; letter-spacing: ' + s.spacing + '; }\n' +
      pre + '.fld-pop-name { font-size: 16px; }\n' +
      pre + '.gui-modal-head b { font-size: 16px; }\n';
  };

  const cache = new Map();
  let cur = 0;
  let scale = 0.8;
  let active = false;

  function measure() {
    const sw = stageEl.clientWidth, sh = stageEl.clientHeight;
    // в режиме шрифтов окно чуть крупнее: внизу ещё панель образцов
    const w = Math.max(320, Math.min(sw - 80, (sh - 90) * 16 / 9));
    scale = w / 960;
    return w;
  }

  function mountSpec(i) {
    if (cache.has(i)) return cache.get(i);
    const s = SPECIMENS[i];

    let st = document.querySelector('style[data-spec-css="' + s.id + '"]');
    if (!st) {
      st = document.createElement('style');
      st.dataset.specCss = s.id;
      st.textContent = cssFor(s);
      document.head.append(st);
    }

    const slot = h('div', { class: 'lab-fontslot' });
    const vp = h('div', { class: 'lab-viewport' });
    const screen = h('div', { class: 'lab-screen' });
    screen.dataset.skin = 'glow';
    screen.dataset.spec = s.id;
    screen.dataset.theme = THEME.name;
    vp.append(screen);
    slot.append(vp);
    stageEl.append(slot);
    slot.style.top = '6px';
    slot.style.transform = 'translate(-50%, 0)';

    // панель настроек не открываем: в режиме шрифтов важны имена карточек и категории
    // палитра «Глоу» под тему «Зомби»
    const pal = GLOW.palette ? GLOW.palette(THEME) : null;
    if (pal) Object.entries(pal).forEach(([k, v]) => v && screen.style.setProperty(k, v));

    const host = Core.createHost({ screen });
    // сцена под интерфейсом
    const sc = h('div', { class: 'scene' });
    sc.innerHTML = '<div class="s-sky"></div><div class="s-hill s-h2"></div><div class="s-hill s-h1"></div><div class="s-hill s-h3"></div><div class="s-vignette"></div>';
    host.gui.append(sc);

    Core.setOpen('');
    try { D.layouts[0].mount(host); } catch (e) { Core.setOpen(''); D.layouts[0].mount(host); }

    // слой эффектов «Глоу» внутри окна
    const fx = screen.ownerDocument.createElement('div');
    fx.className = 'fxw fxw-glow';
    fx.innerHTML = GLOW.fx || '';
    host.gui.querySelectorAll('.fld-win, .fld-pop').forEach(el => { if (!el.querySelector(':scope > .fxw')) el.prepend(fx.cloneNode(true)); });
    const ensure = () => {
      host.gui.querySelectorAll('.fld-pop').forEach(el => {
        if (!el.querySelector(':scope > .fxw')) {
          const f = screen.ownerDocument.createElement('div');
          f.className = 'fxw fxw-glow';
          f.innerHTML = GLOW.fx || '';
          el.prepend(f);
        }
      });
    };
    const mo = new MutationObserver(ensure);
    mo.observe(host.gui, { childList: true, subtree: true });

    const rec = { i, s, slot, vp, screen, host, mo, disposeHook: GLOW.dynamic ? GLOW.dynamic(screen, host) : null };
    // чтобы имена были видны в работе — включаем пару модулей и открываем панель ESP
    ensure();
    cache.set(i, rec);
    return rec;
  }

  function applySize(rec, w) {
    const ww = Math.round(w), hh = Math.round(540 * scale);
    rec.vp.style.width = ww + 'px';
    rec.vp.style.height = hh + 'px';
    rec.screen.style.transform = 'scale(' + scale + ')';
    rec.slot.style.width = ww + 'px';
    rec.slot.style.height = hh + 'px';
    rec.host.gui.__k = scale;
    Core.scale = scale;
  }

  function layout() {
    if (!active) return;
    const w = measure();
    const sw = stageEl.clientWidth;
    cache.forEach((rec) => {
      applySize(rec, w);
      rec.slot.style.pointerEvents = rec.i === cur ? 'auto' : 'none';
    });
    place();
  }

  function place() {
    const step = measure() + 110;
    cache.forEach((rec) => {
      const d = rec.i - cur;
      const off = d * step;
      rec.slot.style.transform = 'translate(calc(-50% + ' + off + 'px), 0)';
      rec.slot.style.opacity = String(d === 0 ? 1 : 0);
      rec.slot.style.pointerEvents = d === 0 ? 'auto' : 'none';
    });
  }

  function preload() {
    [cur, cur - 1, cur + 1, cur - 2, cur + 2].forEach((i) => {
      if (i < 0 || i >= SPECIMENS.length) return;
      const rec = mountSpec(i);
      applySize(rec, measure());
    });
    [...cache.keys()].forEach((i) => {
      if (Math.abs(i - cur) > 2) {
        const rec = cache.get(i);
        try { rec.disposeHook && rec.disposeHook(); } catch (e) { /* noop */ }
        rec.mo.disconnect();
        rec.vp.remove(); rec.slot.remove();
        cache.delete(i);
      }
    });
  }

  function refresh() {
    const s = SPECIMENS[cur];
    [...barEl.children].forEach((b, i) => b.classList.toggle('on', i === cur));
    const noteEl = box.querySelector('.lab-fontnote');
    if (noteEl) noteEl.innerHTML = '<b>' + (cur + 1) + ' · ' + s.name + '</b><i></i>' + s.note;
    try { history.replaceState(null, '', '#type-' + s.id); } catch (e) { /* file:// */ }
  }

  function go(i, silent) {
    cur = Math.max(0, Math.min(SPECIMENS.length - 1, i));
    preload();
    const rec = cache.get(cur);
    if (rec) applySize(rec, measure());
    place();
    freezeOthers();
    refresh();
    if (!silent) window.dispatchEvent(new CustomEvent('typo:change', { detail: { index: cur, specimen: SPECIMENS[cur] } }));
  }

  // остановить внутренние анимации у соседних (скрытых) образцов
  function freezeOthers() {
    cache.forEach((rec, i) => {
      rec.screen.querySelectorAll('.fxw i, .fxw').forEach((el) => {
        el.style.animationPlayState = i === cur ? 'running' : 'paused';
      });
    });
  }

  // ---------------------------------------------------------------- панель образцов
  SPECIMENS.forEach((s, i) => {
    const b = h('button', { type: 'button', title: s.name },
      h('b', { text: ('0' + (i + 1)).slice(-2) }), document.createTextNode(s.name));
    b.addEventListener('click', () => go(i));
    barEl.append(b);
  });
  box.append(h('div', { class: 'lab-fontnote' }));

  window.addEventListener('resize', layout);

  document.addEventListener('keydown', (e) => {
    if (!active) return;
    if (e.ctrlKey || e.metaKey || e.altKey) return;
    const tag = (e.target && e.target.tagName) || '';
    if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
    const rec = cache.get(cur);
    if (rec && rec.host.gui.querySelector('.gui-modal-scrim, .gui-menu')) return;
    if (e.key === 'ArrowRight' || e.key === ']') { e.preventDefault(); e.stopPropagation(); go(cur + 1); return; }
    if (e.key === 'ArrowLeft' || e.key === '[') { e.preventDefault(); e.stopPropagation(); go(cur - 1); return; }
    if (e.key === '0') { e.preventDefault(); e.stopPropagation(); go(9); return; }
    const n = Number(e.key);
    if (n >= 1 && n <= 9) { e.preventDefault(); e.stopPropagation(); go(n - 1); return; }
  }, true);

  window.TYPO = {
    get active() { return active; },
    get index() { return cur; },
    get specimen() { return SPECIMENS[cur]; },
    list: SPECIMENS,
    get inFonts() { return inFonts; },
    open(i) {
      active = true;
      inFonts = true;
      document.body.classList.add('in-fonts');
      box.hidden = false;
      if (i != null) cur = Math.max(0, Math.min(SPECIMENS.length - 1, i));
      layout();
      go(cur, true);
      requestAnimationFrame(() => layout());
    },
    close() {
      active = false;
      inFonts = false;
      document.body.classList.remove('in-fonts');
      box.hidden = true;
    },
    select(i) { go(i); },
    next() { go(cur + 1); },
    prev() { go(cur - 1); },
  };
})();
