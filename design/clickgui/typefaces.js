/* The «Fonts» mode: ten type samples on the very same ClickGUI window
   (all on the «Glow» effects, so only the letters are compared).
   Every sample is its own 960×540 screen; paged by the buttons above the stage, digits 1–0 and ←/→. */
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
    { id: 'dela', name: 'Dela Gothic One', family: '"Dela Gothic One", sans-serif', weight: 400, size: 14.5, spacing: '0',
      note: 'Очень плотный акцидентный гротеск, одно начертание — тяжёлые широкие буквы с вывесочным характером.' },
    { id: 'seymour', name: 'Seymour One', family: '"Seymour One", sans-serif', weight: 400, size: 11.5, spacing: '-.01em',
      note: 'Сверхширокий жирный акцидент — кирпичные буквы, максимум характера простыми формами.' },
    { id: 'orelega', name: 'Orelega One', family: '"Orelega One", serif', weight: 400, size: 16.5, spacing: '.005em',
      note: 'Акцидентная антиква с тяжёлыми засечками — редкий зверь, ни гротеск, ни шаблон.' },
    { id: 'rubikmono', name: 'Rubik Mono One', family: '"Rubik Mono One", monospace', weight: 400, size: 12, spacing: '-.01em',
      note: 'Широкий моноширинный акцидент — техно-характер, каждая буква на одном шаге.' },
    { id: 'play', name: 'Play', family: '"Play", sans-serif', weight: 400, size: 17.5, spacing: '.005em',
      note: 'Широкий геометрический акцидент с техно-характером — не обычный интерфейсный гротеск.' },
    { id: 'prata', name: 'Prata', family: '"Prata", serif', weight: 400, size: 17.5, spacing: '0',
      note: 'Журнальная антиква высокого контраста с очень тонкими штрихами.' },
    { id: 'forum', name: 'Forum', family: '"Forum", serif', weight: 400, size: 18.5, spacing: '.005em',
      note: 'Антиква с римскими пропорциями и широким ритмом — строгая, архитектурная.' },
    { id: 'unicase', name: 'Cormorant Unicase', family: '"Cormorant Unicase", serif', weight: 600, size: 17, spacing: '.01em',
      note: 'Уникуза: строчные нарисованы как прописные — высокий контраст, только заголовки.' },
    { id: 'alegreyasc', name: 'Alegreya SC', family: '"Alegreya SC", serif', weight: 800, size: 17, spacing: '.005em',
      note: 'Капс-антиква начертанием 800 — строка заголовка, совсем не гротеск.' },
    { id: 'stalinist', name: 'Stalinist One', family: '"Stalinist One", sans-serif', weight: 400, size: 10, spacing: '-.01em',
      note: 'Неоновая вывеска: орнаментированные прописные — самый характерный из всех, для имён в заголовках.' },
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
