/* The lab shell: theme, scaling to the window, the scene and mounting the layout. */
(() => {
  const { h } = window.Core;
  const Core = window.Core;
  const D = window.ZOMBIE_DATA;
  const viewport = document.getElementById('viewport');
  const screenEl = document.getElementById('screen');
  const themeSel = document.getElementById('themeSelect');
  const layoutSel = document.getElementById('layoutSelect');
  const notesEl = document.getElementById('layoutNotes');
  const resetBtn = document.getElementById('resetBtn');

  let current = null;
  let currentTheme = 0;

  // ---------------------------------------------------------------- the scene under the interface
  function buildScene(gui) {
    const sc = h('div', { class: 'scene' });
    sc.innerHTML = '<div class="s-sky"></div><div class="s-hill s-h2"></div><div class="s-hill s-h1"></div><div class="s-hill s-h3"></div><div class="s-vignette"></div>';
    gui.append(sc);
  }

  // ---------------------------------------------------------------- fit the 960×540 screen into the window
  function fit() {
    const stage = document.getElementById('stage');
    const pad = 36;
    const k = Math.min(Math.max(200, stage.clientWidth - pad) / 960, Math.max(140, stage.clientHeight - pad) / 540);
    Core.scale = k;
    viewport.style.width = Math.round(960 * k) + 'px';
    viewport.style.height = Math.round(540 * k) + 'px';
    screenEl.style.transform = 'scale(' + k + ')';
  }
  window.addEventListener('resize', fit);

  // ---------------------------------------------------------------- theme
  function rgb(x) {
    x = String(x || '').replace('#', '');
    return x.length === 6 ? [0, 2, 4].map(i => parseInt(x.slice(i, i + 2), 16)) : [0, 0, 0];
  }
  function mix(a, b, k) {
    return '#' + rgb(a).map((v, i) => Math.round(v * k + rgb(b)[i] * (1 - k)).toString(16).padStart(2, '0')).join('');
  }
  function applyTheme(i) {
    currentTheme = i;
    const t = D.themes[i] || D.themes[0];
    const s = screenEl.style;
    screenEl.classList.toggle('light', !t.dark);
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
    themeSel.value = String(i);
    if (current && current.host.reload) { /* a theme only changes the variables — nothing to repaint */ }
  }

  // ---------------------------------------------------------------- parallax: the pointer tilts the stack
  let pxT = 0, pyT = 0, pxC = 0, pyC = 0, parallaxRaf = 0;
  function parallaxFrame() {
    pxC += (pxT - pxC) * 0.16;
    pyC += (pyT - pyC) * 0.16;
    document.documentElement.style.setProperty('--px', pxC.toFixed(4));
    document.documentElement.style.setProperty('--py', pyC.toFixed(4));
    if (Math.abs(pxT - pxC) + Math.abs(pyT - pyC) > 0.0015) parallaxRaf = requestAnimationFrame(parallaxFrame);
    else parallaxRaf = 0;
  }
  function kickParallax() {
    if (!parallaxRaf) parallaxRaf = requestAnimationFrame(parallaxFrame);
  }
  window.addEventListener('mousemove', (e) => {
    const r = viewport.getBoundingClientRect();
    if (!r.width || !r.height) return;
    pxT = Math.max(-1, Math.min(1, (e.clientX - r.left) / r.width * 2 - 1));
    pyT = Math.max(-1, Math.min(1, (e.clientY - r.top) / r.height * 2 - 1)) * 0.6;
    kickParallax();
  }, { passive: true });

  // ---------------------------------------------------------------- mounting
  function layoutFor() {
    const id = String(location.hash || '').replace('#', '').trim();
    const i = D.layouts.findIndex(l => l.id === id);
    return i >= 0 ? i : 0;
  }

  function load() {
    const def = D.layouts[layoutFor()];
    try { current && current.dispose && current.dispose(); } catch (e) { /* noop */ }
    current && current.host.gui.remove();
    screenEl.innerHTML = '';

    const host = Core.createHost({ screen: screenEl });
    host.setTheme = (i) => applyTheme(i);
    host.getTheme = () => (D.themes[currentTheme] || D.themes[0]).name;
    host.reload = null;
    buildScene(host.gui);
    const dispose = def.mount(host) || null;
    current = { def, host, dispose };
    applyTheme(currentTheme);

    notesEl.replaceChildren(h('div', { class: 'notes-about' }, h('b', { text: def.letter + ' · ' + def.title }), def.about));
    try { history.replaceState(null, '', '#' + def.id); } catch (e) { /* file:// */ }
    if (layoutSel) layoutSel.value = def.id;
    fit();
  }

  // ---------------------------------------------------------------- start-up
  D.layouts = window.LAYOUTS || [];
  if (layoutSel) D.layouts.forEach(l => layoutSel.append(h('option', { value: l.id, text: l.letter + ' · ' + l.title })));
  if (layoutSel) layoutSel.addEventListener('change', () => { try { location.hash = '#' + layoutSel.value; } catch (e) { /* file:// */ } load(); });
  D.themes.forEach((t, i) => themeSel.append(h('option', { value: i, text: t.name })));
  themeSel.addEventListener('change', () => applyTheme(Number(themeSel.value)));
  Core.resetTheme = () => applyTheme(currentTheme);
  resetBtn.addEventListener('click', () => { Core.resetState(); load(); });
  window.__load = load;
  fit();
  load();
})();
