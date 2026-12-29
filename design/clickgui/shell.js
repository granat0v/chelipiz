/* Витрина дизайнов: оболочка, темы, переключение — сами дизайны лежат в designs.js. */
(() => {
  const DATA = window.DG_DATA;
  window.DG = { DATA, DESIGNS: [] };

  const screen = document.getElementById('screen');
  const vp = document.getElementById('vp');
  const pick = document.getElementById('pick');
  const themeBtn = document.getElementById('themeBtn');

  let current = 0;
  let light = false;
  let cleanup = null;
  let state = { cat: 'VISUALS', q: '', open: 'ESP', enabled: new Set(['Interface']) };
  DATA.mods.VISUALS.forEach(m => { if (m.on) state.enabled.add(m.n); });

  window.addEventListener('resize', fit);
  function fit() {
    const board = document.getElementById('board');
    const k = Math.min((board.clientWidth - 36) / 960, (board.clientHeight - 36) / 540);
    vp.style.width = Math.round(960 * k) + 'px';
    vp.style.height = Math.round(540 * k) + 'px';
    screen.style.transform = 'scale(' + k + ')';
  }

  function paintPick() {
    pick.replaceChildren(...window.DG.DESIGNS.map((d, i) => {
      const b = document.createElement('button');
      b.type = 'button';
      b.textContent = (i + 1) + ' · ' + d.name;
      if (i === current) b.className = 'on';
      b.title = d.about;
      b.addEventListener('click', () => show(i));
      return b;
    }));
    document.getElementById('about').textContent = window.DG.DESIGNS[current].about;
  }

  function show(i) {
    current = i;
    try { cleanup && cleanup(); } catch (e) { /* noop */ }
    cleanup = null;
    screen.replaceChildren();
    const gui = document.createElement('div');
    gui.className = 'gui';
    const scene = document.createElement('div');
    scene.className = 'scene';
    scene.innerHTML = '<div class="sky"></div><div class="hill h2"></div><div class="hill h1"></div><div class="hill h3"></div><div class="vig"></div>';
    screen.append(scene, gui);

    let toastEl = null, toastTimer = 0;
    const toast = (msg) => {
      if (!toastEl || !toastEl.isConnected) {
        toastEl = document.createElement('div');
        toastEl.className = 'tq-pop';
        gui.append(toastEl);
      }
      toastEl.textContent = msg;
      requestAnimationFrame(() => toastEl.classList.add('on'));
      clearTimeout(toastTimer);
      toastTimer = setTimeout(() => toastEl.classList.remove('on'), 1800);
    };
    const api = { state, light, toast, data: DATA, setOpen(name) { state.open = name; }, persistOpen: false };
    cleanup = window.DG.DESIGNS[i].mount(gui, api) || null;
    paintPick();
    try { history.replaceState(null, '', '#' + window.DG.DESIGNS[i].id); } catch (e) { /* file:// */ }
  }

  function applyTheme() {
    screen.classList.toggle('light', light);
    themeBtn.textContent = light ? 'тема · Бумага' : 'тема · Зомби';
    themeBtn.classList.toggle('on', light);
  }

  themeBtn.addEventListener('click', () => { light = !light; applyTheme(); show(current); });
  document.addEventListener('keydown', (e) => {
    if (e.ctrlKey || e.metaKey || e.altKey) return;
    const tag = (e.target && e.target.tagName) || '';
    if (tag === 'INPUT' || tag === 'TEXTAREA') return;
    const n = Number(e.key);
    if (n >= 1 && n <= window.DG.DESIGNS.length) { e.preventDefault(); show(n - 1); }
    if (e.key === 't' || e.key === 'T' || e.key === 'е') { light = !light; applyTheme(); show(current); }
  });

  window.DG.show = show;
  document.addEventListener('DOMContentLoaded', () => {});
  const boot = () => {
    const fromHash = window.DG.DESIGNS.findIndex(d => '#' + d.id === location.hash);
    if (fromHash >= 0) current = fromHash;
    fit();
    applyTheme();
    show(current);
  };
  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', boot); else boot();
})();
