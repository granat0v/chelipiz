/* The showcase shell: the design strip (drag, wheel, keys), the theme, the 960×540 scale.
   Inside every screen is the real «Folders» layout (process/clickgui/src/layouts/a_folders.js),
   so everything the main ClickGUI can do works in every design. */
(() => {
  const { h } = window.Core;
  const Core = window.Core;
  const D = window.ZOMBIE_DATA;
  const SK = window.SKINS || [];

  const stage = document.getElementById('stage');
  const deck = document.getElementById('deck');
  const picks = document.getElementById('skins');
  const aboutEl = document.getElementById('about');
  const themeBtn = document.getElementById('themeBtn');
  const countEl = document.getElementById('count');
  const prevBtn = document.getElementById('prevBtn');
  const nextBtn = document.getElementById('nextBtn');

  const N = SK.length;
  const ASPECT = 16 / 9;
  let ratio = 0.8;
  let slotW = 960;
  let gap = 30;
  let pos = 0;         // strip position in designs (fractional while dragging)
  let cur = 0;         // the current design (whole number)
  let themeIndex = 0;
  let darkIndex = 0;
  const views = new Map();   // design index -> { vp, screen, host, dispose, skin, ready, disposeHook }
  const slots = [];          // permanent strip slots: every design keeps its place even before it mounts
  const themes = new Map();  // design index -> theme index

  const DARK = D.themes.map((t, i) => ({ t, i })).filter(x => x.t.dark).map(x => x.i);
  const LIGHT = D.themes.map((t, i) => ({ t, i })).filter(x => !x.t.dark).map(x => x.i);
  const rgb = (x) => {
    x = String(x || '').replace('#', '');
    return x.length === 6 ? [0, 2, 4].map(i => parseInt(x.slice(i, i + 2), 16)) : [0, 0, 0];
  };
  const mix = (a, b, k) => '#' + rgb(a).map((v, i) => Math.round(v * k + rgb(b)[i] * (1 - k)).toString(16).padStart(2, '0')).join('');
  const TOKENS = ['--bg', '--panel', '--panel-2', '--well', '--text', '--dim', '--faint',
    '--line', '--line-strong', '--accent', '--accent-2', '--on-accent', '--shadow'];

  D.layouts = window.LAYOUTS;

  // ---------------------------------------------------------------- сцена под интерфейсом
  function buildScene(gui) {
    const sc = h('div', { class: 'scene' });
    sc.innerHTML = '<div class="s-sky"></div><div class="s-hill s-h2"></div><div class="s-hill s-h1"></div><div class="s-hill s-h3"></div><div class="s-vignette"></div>';
    gui.append(sc);
  }

  // ---------------------------------------------------------------- размер слота и масштаб
  function layout() {
    const sw = stage.clientWidth, sh = stage.clientHeight;
    const padX = Math.min(380, sw * 0.26), padY = 42;
    slotW = Math.max(300, Math.min(sw - padX, (sh - padY) * ASPECT));
    ratio = slotW / 960;
    deck.style.height = Math.round(540 * ratio) + 'px';
    slots.forEach((slot, i) => {
      slot.style.width = Math.round(slotW) + 'px';
      slot.style.height = Math.round(540 * ratio) + 'px';
      slot.style.left = Math.round(i * (slotW + gap)) + 'px';
    });
    views.forEach((view) => {
      view.vp.style.width = Math.round(slotW) + 'px';
      view.vp.style.height = Math.round(540 * ratio) + 'px';
      view.screen.style.transform = 'scale(' + ratio + ')';
      view.host.gui.__k = ratio;
    });
    Core.scale = ratio;
    place(false);
  }
  window.addEventListener('resize', layout);

  // ---------------------------------------------------------------- слоты ленты
  SK.forEach((s, i) => {
    const slot = h('div', { class: 'lab-slot' });
    slot.dataset.index = String(i);
    deck.append(slot);
    slots.push(slot);
  });

  // ---------------------------------------------------------------- позиция ленты
  function place(animate) {
    deck.style.transition = animate ? 'transform .46s cubic-bezier(0.22, 1, 0.36, 1)' : 'none';
    deck.style.transform = 'translate3d(' + (Math.round(stage.clientWidth / 2 - slotW / 2 - pos * (slotW + gap))) + 'px, 0, 0)';
    const p = Math.max(0, Math.min(1, pos / (N - 1 || 1)));
    deck.style.setProperty('--p', p.toFixed(4));
    deck.style.setProperty('--at', pos.toFixed(3));
    views.forEach((view, i) => {
      const d = i - pos;
      const ad = Math.abs(d);
      view.vp.classList.toggle('side', Math.round(pos) !== i);
      view.vp.classList.toggle('far', ad > 1.35);
      view.vp.style.opacity = String(Math.max(0, Math.min(1, 1 - ad * 0.9)));
    });
    slots.forEach((slot, i) => {
      const d = Math.abs(i - pos);
      slot.style.opacity = String(Math.max(0, Math.min(1, 1 - d * 0.9)));
    });
  }

  // ---------------------------------------------------------------- тема конкретного экрана
  function applyThemeTo(index, want) {
    const view = views.get(index);
    if (!view) return;
    const skin = view.skin;
    let i = want == null ? (themes.has(index) ? themes.get(index) : themeIndex) : want;
    // в режиме шрифтов образцы всегда на теме «Зомби» — сравниваются только буквы
    if (window.TYPO && window.TYPO.inFonts) i = 0;
    const t0 = D.themes[i] || D.themes[0];
    if (skin.forceLight && t0.dark) i = LIGHT[0] ?? i;
    if (skin.forceDark && !t0.dark) i = DARK[0] ?? i;
    const t = D.themes[i] || D.themes[0];
    themes.set(index, i);
    const s = view.screen.style;
    TOKENS.forEach(k => s.removeProperty(k));
    view.screen.classList.toggle('light', !t.dark);
    view.screen.dataset.theme = t.name;
    const over = skin.palette ? skin.palette(t) : null;
    if (!over) {
      s.setProperty('--bg', t.bg);
      s.setProperty('--panel', t.dark ? mix(t.text, t.bg, 0.065) : '#fffdf9');
      s.setProperty('--panel-2', t.dark ? mix(t.text, t.bg, 0.1) : '#f2ede4');
      s.setProperty('--well', t.dark ? mix(t.bg, '#000000', 0.55) : '#ebe5da');
      s.setProperty('--text', t.text);
      s.setProperty('--dim', t.dark ? mix(t.text, t.bg, 0.62) : '#5d5449');
      s.setProperty('--faint', t.dark ? mix(t.text, t.bg, 0.38) : '#8b8277');
      s.setProperty('--line', t.dark ? 'rgba(237,237,237,0.07)' : 'rgba(31,27,22,0.10)');
      s.setProperty('--line-strong', t.dark ? 'rgba(237,237,237,0.18)' : 'rgba(31,27,22,0.24)');
      s.setProperty('--accent', t.a1);
      s.setProperty('--accent-2', t.a2);
      s.setProperty('--on-accent', t.dark ? mix(t.bg, '#000000', 0.4) : '#ffffff');
      s.setProperty('--shadow', t.dark ? 'rgba(0,0,0,0.6)' : 'rgba(40,30,20,0.22)');
    } else {
      Object.entries(over).forEach(([k, v]) => v && s.setProperty(k, v));
    }
    if (index === cur) {
      themeIndex = i;
      darkIndex = Math.max(0, DARK.indexOf(i));
      themeBtn.textContent = 'тема · ' + t.name;
      themeBtn.title = 'Тема «' + t.name + '» · клавиша T';
    }
  }

  // ---------------------------------------------------------------- монтирование одного дизайна
  function mountView(index, themeFor) {
    const skin = SK[index];
    let view = views.get(index);
    if (view) {
      if (themeFor != null) applyThemeTo(index, themeFor);
      return view;
    }
    const vp = h('div', { class: 'lab-viewport side no-anim' });
    vp.dataset.index = String(index);
    const screen = h('div', { class: 'lab-screen' });
    vp.append(screen);
    slots[index].append(vp);
    requestAnimationFrame(() => requestAnimationFrame(() => vp.classList.remove('no-anim')));
    if (themeFor != null) themes.set(index, themeFor);

    view = { vp, screen, host: null, dispose: null, skin, index };
    views.set(index, view);

    screen.dataset.skin = skin.id;
    screen.className = 'lab-screen';
    // стили дизайна — в общий <head>, но с префиксом экрана: у каждого экрана своя копия правил
    if (skin._css) {
      let st = document.querySelector('style[data-skin-css="' + skin.id + '"]');
      if (!st) {
        st = document.createElement('style');
        st.dataset.skinCss = skin.id;
        st.textContent = skin._css;
        document.head.append(st);
      }
    }
    const host = Core.createHost({ screen });
    host.gui.__k = ratio;
    host.setTheme = (i) => applyThemeTo(index, i);
    host.onChange = () => { if (index === cur) refreshShell(); };
    buildScene(host.gui);

    // тема должна быть проставлена до отрисовки содержимого
    view.host = host;
    applyThemeTo(index, themeFor != null ? themeFor : themeIndex);

    const def = D.layouts[0];
    Core.setOpen('');
    host._open = '';
    try {
      view.dispose = def.mount(host) || null;
    } catch (err) {
      // чужой экран мог оставить открытую панель в localStorage — начинаем чисто
      Core.setOpen('');
      view.dispose = def.mount(host) || null;
    }
    const cards = screen.querySelectorAll(".fld-card");
    cards.forEach((c, i) => c.style.setProperty('--i', i % 3));
    // слой эффектов внутри окна (и панели настроек при её появлении)
    decorate(screen, host, skin);
    // масштаб слота изменился после layout() — переставим карточку панели настроек
    requestAnimationFrame(() => {
      try { window.dispatchEvent(new Event('resize')); } catch (e) { /* noop */ }
    });

    // дизайну может понадобиться собственное движение (дымка, волны, глоу, разлёт карточек)
    if (skin.dynamic) {
      view.disposeHook = skin.dynamic(screen, host, { api: { Core, D, SKINS: SK }, index }) || null;
    }
    return view;
  }

  // эффекты дизайна живут ВНУТРИ окна, а не на фоне: .fxw вставляется в .fld-win / .fld-pop
  // «.lab-screen[data-skin="glow"][data-spec="x"] …» → «.lab-screen[data-skin="glow"] …»
  function fontsCss(css) {
    return css.replace(/\.lab-screen\[data-skin="glow"\]\[data-spec="[a-z]+"\] /g, '.lab-screen[data-skin="glow"] ');
  }

  let fontsChrome = false;

  function decorate(screen, host, skin) {
    const gui = host.gui;
    const doc = screen.ownerDocument;
    if (window.TYPO && window.TYPO.inFonts) {
      // режим шрифтов: эффекты и палитра — от «Глоу», панель настроек держим как в «Глоу»,
      // а гарнитуру заголовков ставит typefaces.js (style[data-spec-css] + inline на первом имени)
      if (skin.fx) gui.querySelectorAll('.fld-win, .fld-pop').forEach((el) => {
        if (el.querySelector(':scope > .fxw')) return;
        const fx = doc.createElement('div');
        fx.className = 'fxw fxw-' + skin.id;
        fx.innerHTML = skin.fx;
        el.prepend(fx);
      });
      const n = gui.querySelector('.fld-card-name');
      const sp = window.TYPO.specimen;
      if (n && sp) n.style.fontFamily = sp.family;
      return;
    }
    const ensure = () => {
      if (skin.fx) {
        gui.querySelectorAll('.fld-win, .fld-pop').forEach((el) => {
          if (el.querySelector(':scope > .fxw')) return;
          const fx = doc.createElement('div');
          fx.className = 'fxw fxw-' + skin.id;
          fx.innerHTML = skin.fx;
          el.prepend(fx);
        });
      }
      // при смене категории перераздаём задержки появления карточкам
      gui.querySelectorAll('.fld-card').forEach((c, i) => c.style.setProperty('--i', i % 3));
    };
    ensure();
    const mo = new MutationObserver(ensure);
    mo.observe(gui, { childList: true, subtree: true });
    host._fxmo = mo;
  }

  function destroyView(index) {
    const view = views.get(index);
    if (!view) return;
    try { view.disposeHook && view.disposeHook(); } catch (e) { /* noop */ }
    try { view.dispose && view.dispose(); } catch (e) { /* noop */ }
    try { view.host._fxmo && view.host._fxmo.disconnect(); } catch (e) { /* noop */ }
    view.host.gui.remove();
    view.vp.remove();
    views.delete(index);
  }

  // ---------------------------------------------------------------- оболочка (список, счётчик, описание)
  function refreshShell() {
    const skin = SK[cur];
    [...picks.children].forEach((b, i) => {
      const on = i === cur;
      b.classList.toggle('on', on);
      b.classList.toggle('off', i < cur - 1 || i > cur + 1);
      b.setAttribute('aria-selected', String(on));
    });
    countEl.innerHTML = '<b>' + (cur + 1) + '</b> / ' + N;
    aboutEl.innerHTML = '<b>' + (cur + 1) + ' · ' + skin.name + '</b>' + skin.about;
    stage.classList.toggle('has-prev', cur > 0);
    stage.classList.toggle('has-next', cur < N - 1);
    themeBtn.textContent = 'тема · ' + ((D.themes[themes.get(cur) ?? themeIndex] || D.themes[0]).name);
    if (window.TYPO && window.TYPO.inFonts) return;
    try { history.replaceState(null, '', '#' + skin.id); } catch (e) { /* file:// */ }
  }

  function preload() {
    [cur - 1, cur + 1].forEach((i) => { if (i >= 0 && i < N) mountView(i, themes.get(cur) ?? themeIndex); });
    [cur - 2, cur + 2].forEach((i) => { if (i >= 0 && i < N) mountView(i, themes.get(cur) ?? themeIndex); });
    [...views.keys()].forEach((i) => { if (Math.abs(i - cur) > 2) destroyView(i); });
  }

  function go(index, animate) {
    const i = Math.max(0, Math.min(N - 1, index));
    cur = i;
    pos = i;
    if (!views.has(i)) mountView(i, themeIndex);
    // тема текущего экрана — в подпись и в тему по умолчанию
    themeIndex = themes.get(i) ?? themeIndex;
    darkIndex = Math.max(0, DARK.indexOf(themeIndex));
    preload();
    refreshShell();
    place(animate !== false);
  }

  // ---------------------------------------------------------------- листание
  prevBtn.addEventListener('click', () => go(cur - 1));
  nextBtn.addEventListener('click', () => go(cur + 1));

  let drag = null, suppressClick = false;
  // параллакс: указатель чуть наклоняет окно внутри каждого экрана (как в самом клиенте)
  let pxT = 0, pyT = 0, pxC = 0, pyC = 0, pxRaf = 0;
  function pxFrame() {
    pxC += (pxT - pxC) * 0.16;
    pyC += (pyT - pyC) * 0.16;
    const root = document.documentElement.style;
    root.setProperty('--px', pxC.toFixed(4));
    root.setProperty('--py', pyC.toFixed(4));
    if (Math.abs(pxT - pxC) + Math.abs(pyT - pyC) > 0.0015) pxRaf = requestAnimationFrame(pxFrame);
    else pxRaf = 0;
  }
  window.addEventListener('pointermove', (e) => {
    const r = stage.getBoundingClientRect();
    if (!r.width || !r.height) return;
    pxT = Math.max(-1, Math.min(1, (e.clientX - r.left) / r.width * 2 - 1));
    pyT = Math.max(-1, Math.min(1, (e.clientY - r.top) / r.height * 2 - 1)) * 0.6;
    if (!pxRaf) pxRaf = requestAnimationFrame(pxFrame);
  }, { passive: true });

  stage.addEventListener('pointerdown', (e) => {
    if (e.button !== 0) return;
    // внутри панели настроек, шкал, меню и модалок лента не листается — там свои жесты
    if (e.target.closest && e.target.closest('.fld-pop, .gui-modal, .gui-menu, .mt-row, .sw, input, .fld-tab')) return;
    suppressClick = false;
    drag = { x: e.clientX, start: pos, moved: 0, id: e.pointerId, t: performance.now() };
    stage.classList.add('grabbing');
    deck.style.transition = 'none';
  });
  window.addEventListener('pointermove', (e) => {
    if (!drag || e.pointerId !== drag.id) return;
    const dx = e.clientX - drag.x;
    drag.moved = Math.max(drag.moved, Math.abs(dx));
    if (drag.moved < 6) return;
    suppressClick = true;
    pos = Math.max(-0.35, Math.min(N - 1 + 0.35, drag.start - dx / (slotW + gap)));
    place(false);
  }, true);
  window.addEventListener('pointerup', (e) => {
    if (!drag) return;
    const dx = e.clientX - drag.x;
    const dt = Math.max(1, performance.now() - drag.t);
    const v = dx / dt;                    // px/ms
    let target = drag.start - dx / (slotW + gap);
    if (Math.abs(v) > 0.45) target = drag.start - Math.sign(v) * (0.6 + Math.min(1.2, Math.abs(v)));
    const next = Math.max(0, Math.min(N - 1, Math.round(target)));
    stage.classList.remove('grabbing');
    const wasDrag = drag.moved >= 6;
    drag = null;
    if (wasDrag || Math.abs(dx) > 3) { go(next); setTimeout(() => { suppressClick = false; }, 60); }
    else place(true);
  });
  window.addEventListener('pointercancel', () => { if (drag) { drag = null; stage.classList.remove('grabbing'); place(true); } });

  // клики внутри не должны работать, если это было перетаскивание
  stage.addEventListener('click', (e) => { if (suppressClick) { e.stopPropagation(); e.preventDefault(); } }, true);

  let wheelAt = 0;
  stage.addEventListener('wheel', (e) => {
    const d = Math.abs(e.deltaX) > Math.abs(e.deltaY) ? e.deltaX : e.deltaY;
    if (Math.abs(d) < 2) return;
    e.preventDefault();
    const now = performance.now();
    if (now - wheelAt < 260) return;
    wheelAt = now;
    go(cur + (d > 0 ? 1 : -1));
  }, { passive: false });

  function nextTheme() {
    const skin = SK[cur];
    const t = D.themes[themeIndex] || D.themes[0];
    const lightOK = !skin.forceDark;
    let i;
    if (t.dark) {
      const at = DARK.indexOf(themeIndex);
      if (lightOK && LIGHT.length && at === DARK.length - 1) i = LIGHT[0];
      else i = DARK[(at + 1 + DARK.length) % DARK.length];
    } else {
      const at = LIGHT.indexOf(themeIndex);
      i = at >= 0 && at < LIGHT.length - 1 ? LIGHT[at + 1] : DARK[0];
    }
    themeIndex = i;
    [cur, cur - 1, cur + 1, cur + 2, cur - 2].forEach((k) => { if (views.has(k)) applyThemeTo(k, i); });
    refreshShell();
  }
  Core.resetTheme = () => applyThemeTo(cur, themeIndex);
  themeBtn.addEventListener('click', nextTheme);

  // ---------------------------------------------------------------- режимы: дизайны / шрифты
  const modesEl = document.getElementById('modes');
  function setMode(mode) {
    const fonts = mode === 'fonts';
    if (fonts) {
      window.TYPO && window.TYPO.open(typeof window.TYPO.index === 'number' ? window.TYPO.index : 0);
    } else {
      window.TYPO && window.TYPO.close();
    }
    [...modesEl.children].forEach(b => b.classList.toggle('on', b.dataset.mode === mode));
    picks.style.display = fonts ? 'none' : '';
    countEl.style.display = fonts ? 'none' : '';
    prevBtn.style.display = fonts ? 'none' : '';
    nextBtn.style.display = fonts ? 'none' : '';
    aboutEl.parentElement.style.display = fonts ? 'none' : '';
    if (fonts) themeBtn.textContent = 'тема · ' + ((D.themes[themeIndex] || D.themes[0]).name);
    else refreshShell();
  }
  modesEl.addEventListener('click', (e) => {
    const b = e.target.closest && e.target.closest('button[data-mode]');
    if (b) setMode(b.dataset.mode);
  });
  window.addEventListener('typo:change', () => {
    const b = modesEl.querySelector('[data-mode="fonts"]');
    if (b && !b.classList.contains('on')) setMode('fonts');
  });

  // ---------------------------------------------------------------- клавиатура витрины
  document.addEventListener('keydown', (e) => {
    if (window.TYPO && window.TYPO.active) return;
    if (e.ctrlKey || e.metaKey || e.altKey) return;
    const tag = (e.target && e.target.tagName) || '';
    if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
    const active = views.get(cur);
    if (active && active.host.gui.querySelector('.gui-modal-scrim, .gui-menu')) return;
    if (e.key === 't' || e.key === 'T') { e.preventDefault(); nextTheme(); return; }
    if (e.key === '[' || e.key === 'ArrowLeft' && e.shiftKey) { e.preventDefault(); go(cur - 1); return; }
    if (e.key === ']' || e.key === 'ArrowRight' && e.shiftKey) { e.preventDefault(); go(cur + 1); return; }
    if (e.key === '0') { e.preventDefault(); go(N - 1); return; }
    const n = Number(e.key);
    if (n >= 1 && n <= Math.min(9, N)) { e.preventDefault(); go(n - 1); return; }
  });

  // ---------------------------------------------------------------- кнопки дизайнов
  SK.forEach((s, i) => {
    const b = h('button', { class: 'lab-skin', type: 'button', role: 'tab', 'aria-selected': 'false', title: s.name + ' — клавиша ' + (i + 1) },
      h('i', { style: { background: s.dot || '#8b8b93' } }),
      h('b', { text: String(i + 1) }),
      document.createTextNode(s.name));
    b.addEventListener('click', () => go(i));
    picks.append(b);
  });

  // ---------------------------------------------------------------- старт
  const fromHash = (location.hash || '').slice(1);
  const found = SK.findIndex(s => s.id === fromHash);
  const fontsMode = window.TYPO ? window.TYPO.inFonts : false;
  function applyHash(hash) {
    const hsh = (hash || '').slice(1);
    if (hsh.indexOf('type-') === 0 && window.TYPO) {
      const ti = window.TYPO.list.findIndex(x => x.id === hsh.slice(5));
      setMode('fonts');
      if (ti >= 0) window.TYPO.select(ti);
      return;
    }
    const si = SK.findIndex(s => s.id === hsh);
    if (si >= 0) { if (window.TYPO && window.TYPO.active) setMode('design'); cur = si; pos = cur; mountView(cur, 0); preload(); refreshShell(); place(false); }
  }
  if (fontsMode) {
    document.body.classList.add('in-fonts');
    [...modesEl.children].forEach(b => b.classList.toggle('on', b.dataset.mode === 'fonts'));
  }
  applyHash(location.hash);
  window.addEventListener('hashchange', () => applyHash(location.hash));
  cur = found >= 0 ? found : 0;
  pos = cur;
  // Ratio по умолчанию считаем от окна, чтобы первый кадр был правильным
  const stageReady = () => {
    layout();
    mountView(cur, 0);
    preload();
    refreshShell();
    place(false);
    requestAnimationFrame(() => { views.forEach(v => v.vp.classList.remove('no-anim')); });
  };
  layout();
  stageReady();

  window.DG = {
    get skin() { return SK[cur]; },
    setMode,
    show(i) { if (window.TYPO && window.TYPO.active) setMode('design'); go(i, false); },
    theme(i) {
      themeIndex = i;
      views.forEach((v, k) => applyThemeTo(k, i));
      refreshShell();
    },
    next() { go(cur + 1); },
    prev() { go(cur - 1); },
    get index() { return cur; },
  };
})();
