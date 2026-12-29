/* Оболочка витрины: список дизайнов, тема, масштаб экрана 960×540 под окно.
   Внутри экрана — настоящий лаяут «Папки» (process/clickgui/src/layouts/a_folders.js),
   поэтому всё, что умеет основной ClickGUI, работает и в каждом дизайне. */
(() => {
  const { h } = window.Core;
  const Core = window.Core;
  const D = window.ZOMBIE_DATA;
  const SK = window.SKINS || [];

  const screenEl = document.getElementById('screen');
  const stage = document.getElementById('stage');
  const viewport = document.getElementById('viewport');
  const picks = document.getElementById('skins');
  const aboutEl = document.getElementById('about');
  const themeBtn = document.getElementById('themeBtn');

  let skinIndex = 0;
  let themeIndex = 0;
  let current = null;

  // ---------------------------------------------------------------- сцена под интерфейсом
  function buildScene(gui) {
    const sc = h('div', { class: 'scene' });
    sc.innerHTML = '<div class="s-sky"></div><div class="s-hill s-h2"></div><div class="s-hill s-h1"></div><div class="s-hill s-h3"></div><div class="s-vignette"></div>';
    gui.append(sc);
  }

  // ---------------------------------------------------------------- вписать 960×540 в окно
  function fit() {
    const pad = 36;
    const k = Math.min(
      Math.max(240, stage.clientWidth - pad) / 960,
      Math.max(160, stage.clientHeight - pad) / 540
    );
    Core.scale = k;
    viewport.style.width = Math.round(960 * k) + 'px';
    viewport.style.height = Math.round(540 * k) + 'px';
    screenEl.style.transform = 'scale(' + k + ')';
  }
  window.addEventListener('resize', fit);

  // ---------------------------------------------------------------- тема (токены «Папок»)
  const rgb = (x) => {
    x = String(x || '').replace('#', '');
    return x.length === 6 ? [0, 2, 4].map(i => parseInt(x.slice(i, i + 2), 16)) : [0, 0, 0];
  };
  const mix = (a, b, k) => '#' + rgb(a).map((v, i) => Math.round(v * k + rgb(b)[i] * (1 - k)).toString(16).padStart(2, '0')).join('');

  const TOKENS = ['--bg', '--panel', '--panel-2', '--well', '--text', '--dim', '--faint',
    '--line', '--line-strong', '--accent', '--accent-2', '--on-accent', '--shadow'];

  // индекс тёмной темы «в круге» и текущая тема
  let darkIndex = 0;
  const DARK = D.themes.map((t, i) => ({ t, i })).filter(x => x.t.dark).map(x => x.i);
  const LIGHT = D.themes.map((t, i) => ({ t, i })).filter(x => !x.t.dark).map(x => x.i);

  function applyTheme(i) {
    const skin = current ? current.skin : null;
    const want = D.themes[i] || D.themes[0];
    // скин может требовать тьму или бумагу — тогда тема берётся своего класса
    if (skin && skin.forceLight && want.dark) i = LIGHT[0] ?? i;
    if (skin && skin.forceDark && !want.dark) i = DARK[0] ?? i;
    themeIndex = i;
    darkIndex = Math.max(0, DARK.indexOf(i));
    const t = D.themes[i] || D.themes[0];
    const s = screenEl.style;
    screenEl.classList.toggle('light', !t.dark);
    screenEl.dataset.theme = t.name;
    // скин может подменить палитру целиком (например, «Бумага» или «CRT»)
    TOKENS.forEach(k => s.removeProperty(k));
    const over = current && current.skin.palette ? current.skin.palette(t) : null;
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
    themeBtn.textContent = 'тема · ' + t.name;
    themeBtn.title = 'Тема «' + t.name + '» · клавиша T';
  }
  Core.resetTheme = () => applyTheme(themeIndex);

  // следующая тема: тёмные идут по кругу по часовой, из светлой — назад в тёмные
  function nextTheme() {
    const cur = D.themes[themeIndex] || D.themes[0];
    const skin = current ? current.skin : null;
    const lightOK = !skin || !skin.forceDark;
    if (cur.dark) {
      const at = DARK.indexOf(themeIndex);
      const nxt = DARK.length > 1 ? DARK[(at + 1 + DARK.length) % DARK.length] : themeIndex;
      // раз в круг заглядываем на светлую тему (если дизайн её допускает)
      if (lightOK && LIGHT.length && at === DARK.length - 1) applyTheme(LIGHT[0]);
      else applyTheme(nxt);
    } else {
      const at = LIGHT.indexOf(themeIndex);
      applyTheme(at >= 0 && at < LIGHT.length - 1 ? LIGHT[at + 1] : DARK[0]);
    }
    mount();
  }

  // ---------------------------------------------------------------- монтирование
  function loadLayout(skin) {
    try { current && current.dispose && current.dispose(); } catch (e) { /* noop */ }
    if (current && current.host) current.host.gui.remove();
    screenEl.innerHTML = '';
    current = { def: D.layouts[0], host: null, dispose: null, skin };
    // панель настроек помнит модуль в localStorage — начинаем чисто
    Core.setOpen('');
    const def = D.layouts[0];
    const host = Core.createHost({ screen: screenEl });
    host.setTheme = applyTheme;
    buildScene(host.gui);
    const dispose = def.mount(host) || null;
    current = { def, host, dispose, skin: SK[skinIndex] };
  }

  function mount() {
    const skin = SK[skinIndex];
    screenEl.dataset.skin = skin.id;
    screenEl.className = 'lab-screen' + (window.__noAnim ? ' no-anim' : '');
    loadLayout(skin);
    applyTheme(themeIndex);
    // задержки волны: номер карточки в колонке
    const cards = screenEl.querySelectorAll('.fld-card');
    cards.forEach((c, i) => c.style.setProperty('--i', i % 12));
    skin.onMount && skin.onMount(screenEl, host());
    aboutEl.innerHTML = '<b>' + (skinIndex + 1) + ' · ' + skin.name + '</b>' + skin.about;
    [...picks.children].forEach((b, i) => b.classList.toggle('on', i === skinIndex));
    try { history.replaceState(null, '', '#' + skin.id); } catch (e) { /* file:// */ }
    window.__noAnim = false;
    fit();
  }
  const host = () => current && current.host;

  SK.forEach((s, i) => {
    const b = h('button', { class: 'lab-skin', type: 'button', role: 'tab', 'aria-selected': 'false', title: s.name + ' — клавиша ' + (i + 1) },
      h('i', { style: { background: s.dot || '#8b8b93' } }),
      h('b', { text: String(i + 1) }),
      document.createTextNode(s.name));
    b.addEventListener('click', () => { skinIndex = i; mount(); });
    picks.append(b);
  });

  themeBtn.addEventListener('click', nextTheme);

  // ---------------------------------------------------------------- клавиатура витрины
  document.addEventListener('keydown', (e) => {
    if (e.ctrlKey || e.metaKey || e.altKey) return;
    const tag = (e.target && e.target.tagName) || '';
    if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
    if (current && current.host.gui.querySelector('.gui-modal-scrim, .gui-menu')) return;
    if (e.key === 't' || e.key === 'T' || e.key === 'е' || e.key === 'Е') { e.preventDefault(); nextTheme(); return; }
    const n = Number(e.key);
    if (n >= 1 && n <= SK.length) { e.preventDefault(); skinIndex = n - 1; mount(); return; }
    if (e.key === '[' || e.key === ']') {
      e.preventDefault();
      skinIndex = (skinIndex + (e.key === ']' ? 1 : SK.length - 1)) % SK.length;
      mount();
    }
  });

  // ---------------------------------------------------------------- старт
  D.layouts = window.LAYOUTS;
  const fromHash = (location.hash || '').slice(1);
  const found = SK.findIndex(s => s.id === fromHash);
  skinIndex = found >= 0 ? found : 0;
  if (found >= 0) window.__noAnim = true;
  fit();
  mount();
  window.DG = {
    get skin() { return SK[skinIndex]; },
    show(i) { skinIndex = ((i % SK.length) + SK.length) % SK.length; mount(); },
    theme(i) { applyTheme(i); mount(); },
  };
})();
