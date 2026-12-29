/* Zombie ClickGUI lab — shell: layout tabs, theme, fit-to-viewport, scene, layout lifecycle. */
(() => {
  const { h, D, createHost } = window.Core;
  let current = null;      // { def, host, dispose }
  let currentKey = null;
  let currentTheme = 0;
  let currentTab = 0;

  const viewport = document.getElementById('viewport');
  const screenEl = document.getElementById('screen');
  const tabsEl = document.getElementById('layoutTabs');
  const tabsPrev = document.getElementById('tabsPrev');
  const tabsNext = document.getElementById('tabsNext');
  const layoutSel = document.getElementById('layoutSelect');
  const themeSel = document.getElementById('themeSelect');
  const notesEl = document.getElementById('layoutNotes');

  // ---------------------------------------------------------------- scene
  function buildScene(gui) {
    const sc = h('div', { class: 'scene' });
    sc.innerHTML = `
      <div class="s-sky"></div><div class="s-glow"></div><div class="s-sun"></div>
      <div class="s-cloud s-c1"></div><div class="s-cloud s-c2"></div><div class="s-cloud s-c3"></div>
      <div class="s-hill s-h2"></div><div class="s-hill s-h1"></div><div class="s-hill s-h3"></div>
      <div class="s-cross"></div>
      <div class="s-hint">superflat · 32 fps · день 4</div>
      <div class="s-vignette"></div>`;
    gui.append(sc);
  }

  // ---------------------------------------------------------------- fit
  function fit() {
    const stage = document.getElementById('stage');
    const pad = 36;
    const sw = Math.max(200, stage.clientWidth - pad);
    const sh = Math.max(140, stage.clientHeight - pad);
    const k = Math.min(sw / 960, sh / 540);
    window.Core.scale = k;
    viewport.style.width = Math.round(960 * k) + 'px';
    viewport.style.height = Math.round(540 * k) + 'px';
    screenEl.style.transform = 'scale(' + k + ')';
  }
  window.addEventListener('resize', fit);

  // ---------------------------------------------------------------- themes
  function applyTheme(i) {
    currentTheme = i;
    const t = D.themes[i] || D.themes[0];
    screenEl.classList.toggle('light', !t.dark);
    screenEl.style.setProperty('--bg', t.bg);
    screenEl.style.setProperty('--panel', t.bg);
    screenEl.style.setProperty('--panel-2', t.dark ? '#232328' : '#e7e1d6');
    screenEl.style.setProperty('--well', t.dark ? '#121215' : '#efeae0');
    screenEl.style.setProperty('--text', t.text);
    screenEl.style.setProperty('--accent', t.a1);
    screenEl.style.setProperty('--accent-2', t.a2);
    screenEl.style.setProperty('--on-accent', t.dark ? '#120b09' : '#ffffff');
    screenEl.style.setProperty('--dim', t.dark ? mixHex(t.text, t.bg, 0.62) : '#5d5449');
    screenEl.style.setProperty('--faint', t.dark ? mixHex(t.text, t.bg, 0.4) : '#8b8277');
    screenEl.style.setProperty('--line', t.dark ? mixHex(t.text, t.bg, 0.16) : 'rgba(31,27,22,.13)');
    screenEl.style.setProperty('--line-strong', t.dark ? mixHex(t.text, t.bg, 0.3) : 'rgba(31,27,22,.27)');
    screenEl.setAttribute('data-theme', t.name);
    if (current && current.def.onTheme) current.def.onTheme(t);
  }
  function mixHex(a, b, ka) {
    const pa = hex2rgb(a), pb = hex2rgb(b);
    const m = pa.map((v, i) => Math.round(v * ka + pb[i] * (1 - ka)));
    return '#' + m.map(v => v.toString(16).padStart(2, '0')).join('');
  }
  function hex2rgb(x) {
    x = String(x || '').replace('#', '');
    if (x.length === 6) return [0, 2, 4].map(i => parseInt(x.slice(i, i + 2), 16));
    return [0, 0, 0];
  }

  // ---------------------------------------------------------------- tabs
  function buildTabs() {
    tabsEl.replaceChildren();
    D.layouts.forEach((l, i) => {
      const b = h('button', { class: 'lab-tab' + (i === currentTab ? ' on' : ''), type: 'button', title: l.about,
        'data-index': String(i), 'aria-current': i === currentTab ? 'true' : 'false' },
        h('b', { text: String(l.letter) }), l.title);
      b.addEventListener('click', () => { currentTab = i; load(i); });
      tabsEl.append(b);
    });
    syncTabs();
  }
  // the strip is wider than the bar: keep the active tab in view and let the arrows / wheel / [ ] reach the rest
  function syncTabs() {
    // only the arrows and the picker follow the scroll — never fight a manual scroll
    if (tabsPrev) tabsPrev.disabled = tabsEl.scrollLeft <= 2;
    if (tabsNext) tabsNext.disabled = tabsEl.scrollLeft + tabsEl.clientWidth >= tabsEl.scrollWidth - 2;
    if (layoutSel) layoutSel.value = String(currentTab);
  }
  function revealActiveTab() {
    const active = tabsEl.children[currentTab];
    if (!active) return;
    const tr = tabsEl.getBoundingClientRect(), ar = active.getBoundingClientRect();
    if (ar.left < tr.left + 12) tabsEl.scrollLeft += ar.left - tr.left - 24;
    else if (ar.right > tr.right - 12) tabsEl.scrollLeft += ar.right - tr.right + 24;
    syncTabs();
  }
  function scrollTabsBy(dx) {
    if (tabsEl.scrollBy) tabsEl.scrollBy({ left: dx, behavior: 'smooth' });
    else tabsEl.scrollLeft += dx;
    setTimeout(syncTabs, 220);
  }
  function step(dir) {
    const n = D.layouts.length;
    load(((currentTab + dir) % n + n) % n);
  }

  // ---------------------------------------------------------------- layout lifecycle
  function load(i) {
    currentTab = i;
    const def = D.layouts[i];
    currentKey = def.id;
    try { current && current.dispose && current.dispose(); } catch (e) { console.warn('dispose', e); }
    current && current.host.gui.remove();
    screenEl.innerHTML = '';

    const host = createHost({ screen: screenEl, layout: def });
    host.setTheme = (i) => { applyTheme(i); themeSel.value = String(i); };
    host.getTheme = () => (D.themes[currentTheme] || D.themes[0]).name;
    buildScene(host.gui);
    if (def.onMounted) def.onMounted(host);
    const dispose = def.mount(host) || null;
    current = { def, host, dispose };
    applyTheme(currentTheme);

    notesEl.replaceChildren(
      h('div', { class: 'notes-about' }, h('b', { text: def.letter + ' · ' + def.title }), def.about),
      h('div', { class: 'notes-parts' }, ...def.parts.map(p => h('span', {}, h('i', { text: p[0] }), p[1]))),
      h('div', { class: 'notes-meta', html: def.meta }),
    );
    try { history.replaceState(null, '', '#' + def.id); } catch (e) { /* file:// */ }
    buildTabs();
    revealActiveTab();
    fit();
  }

  // ---------------------------------------------------------------- boot
  D.layouts = window.LAYOUTS;
  if (D.layouts.length < 2) {
    // единственный лаяут: прячем переключатели, оставляем только тему
    const wrap = tabsEl.parentElement;
    if (wrap) wrap.style.display = 'none';
    const lsel = layoutSel && layoutSel.closest('label');
    if (lsel) lsel.style.display = 'none';
  }
  D.themes.forEach((t, i) => themeSel.append(h('option', { value: i, text: t.name })));
  D.layouts.forEach((l, i) => layoutSel.append(h('option', { value: i, text: l.letter + ' · ' + l.title })));
  layoutSel.addEventListener('change', () => load(Number(layoutSel.value)));
  tabsPrev.addEventListener('click', () => scrollTabsBy(-220));
  tabsNext.addEventListener('click', () => scrollTabsBy(220));
  tabsEl.addEventListener('scroll', syncTabs, { passive: true });
  tabsEl.addEventListener('wheel', (e) => {
    if (Math.abs(e.deltaY) > Math.abs(e.deltaX)) { e.preventDefault(); tabsEl.scrollLeft += e.deltaY; syncTabs(); }
  }, { passive: false });
  document.addEventListener('keydown', (e) => {
    if (D.layouts.length < 2) return;
    if (e.ctrlKey || e.metaKey) return;
    const tag = (e.target && e.target.tagName) || '';
    if (tag === 'INPUT' || tag === 'SELECT' || tag === 'TEXTAREA') return;
    if (e.key === '[' || (e.altKey && e.key === 'ArrowLeft')) { e.preventDefault(); step(-1); }
    else if (e.key === ']' || (e.altKey && e.key === 'ArrowRight')) { e.preventDefault(); step(1); }
  });
  themeSel.addEventListener('change', () => applyTheme(Number(themeSel.value)));
  document.getElementById('resetBtn').addEventListener('click', () => {
    window.Core.resetState();
    load(currentTab);
  });
  window.__load = load;
  const fromHash = D.layouts.findIndex(l => '#' + l.id === location.hash);
  if (fromHash >= 0) currentTab = fromHash;
  buildTabs();
  fit();
  load(currentTab);
})();
