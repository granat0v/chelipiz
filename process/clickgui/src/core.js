/* Zombie ClickGUI — the core: state, widgets, host (toasts, modals, menus, key capture). */
(() => {
  const D = window.ZOMBIE_DATA;
  const Core = (window.Core = {});
  Core.D = D;

  // ------------------------------------------------------------------ helpers
  const h = Core.h = (tag, attrs = {}, ...kids) => {
    const el = document.createElement(tag);
    for (const [k, v] of Object.entries(attrs || {})) {
      if (v == null || v === false) continue;
      if (k === 'class') el.className = v;
      else if (k === 'style' && typeof v === 'object') {
        for (const [sk, sv] of Object.entries(v)) {
          if (sk.startsWith('--')) el.style.setProperty(sk, sv); else el.style[sk] = sv;
        }
      }
      else if (k === 'html') el.innerHTML = v;
      else if (k === 'text') el.textContent = v;
      else if (k.startsWith('on') && typeof v === 'function') el.addEventListener(k.slice(2).toLowerCase(), v);
      else el.setAttribute(k, v === true ? '' : v);
    }
    for (const kid of kids.flat(9)) {
      if (kid == null || kid === false || kid === '') continue;
      el.append(kid.nodeType ? kid : document.createTextNode(String(kid)));
    }
    return el;
  };

  // ------------------------------------------------------------------ state
  const S = Core.S = (window.ZOMBIE_DATA.state = { on: {}, val: {}, bind: {} });
  const key = (m, s) => m.name + '\u0000' + s.n;

  function norm(s) {
    if (s.t === 'bool') return !!s.v;
    if (s.t === 'num') return Number(s.v);
    if (s.t === 'color') return String(s.v);
    if (s.t === 'multi') return s.opts.map(o => (s.v || []).includes(o));
    return String(s.v);
  }
  function init() {
    for (const m of D.modules) {
      S.on[m.name] = !!m.on;
      for (const s of m.settings) S.val[key(m, s)] = norm(s);
    }
    S.bind = Object.assign({}, D.binds);
  }
  Core.reset = init;
  init();

  Core.isOn = (m) => !!m && (m.name === 'Interface' ? true : !!S.on[m.name]);
  Core.get = (m, s) => {
    const k = key(m, s);
    if (!(k in S.val)) S.val[k] = norm(s);
    return S.val[k];
  };
  Core.set = (m, s, v) => { S.val[key(m, s)] = v; };
  Core.toggle = (m, host, force) => {
    if (m.name === 'Interface') return true;
    const v = force === undefined ? !Core.isOn(m) : !!force;
    S.on[m.name] = v;
    if (host && host.notify) host.notify(m.name + (v ? ' включён' : ' выключен'));
    return v;
  };
  Core.resetModule = (m) => { for (const s of m.settings) S.val[key(m, s)] = norm(s); };
  Core.bind = (m) => S.bind[m.cls || m.name] || '';
  Core.bindName = (b) => !b ? '' : b === 'M2' ? 'СКМ' : b === 'M3' ? 'боковая мышь' : b[0] === 'M' ? 'кнопка ' + b[1] : b;
  Core.setBind = (m, b) => { S.bind[m.cls || m.name] = b || ''; };
  // the open settings panel survives closing the ClickGUI: its module name lives in localStorage
  const OPEN_KEY = 'zombie.clickgui.open';
  Core.open = () => { try { return localStorage.getItem(OPEN_KEY) || ''; } catch (e) { return Core._open || ''; } };
  Core.setOpen = (name) => {
    Core._open = name || '';
    try { name ? localStorage.setItem(OPEN_KEY, name) : localStorage.removeItem(OPEN_KEY); } catch (e) { /* file:// */ }
  };

  Core.hidden = (m) => S.val[m.name + '\u0000@hide'] === true;
  Core.hide = (m, v) => { S.val[m.name + '\u0000@hide'] = !!v; };
  Core.visible = (m) => !Core.hidden(m);

  Core.fmt = (s, v) => {
    const step = s.step || 1;
    const dec = step >= 1 ? 0 : step >= 0.1 ? 1 : step >= 0.01 ? 2 : 3;
    let n = Number(v).toFixed(dec);
    if (dec > 0) n = n.replace(/0+$/, '').replace(/\.$/, '');
    return n + (s.s || '');
  };
  Core.snap = (s, v) => {
    const step = s.step || 1;
    const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
    const r = Math.round((v - lo) / step) * step + lo;
    return Math.max(lo, Math.min(hi, Number(r.toFixed(4))));
  };
  Core.pct = (s, v) => {
    const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
    return Math.max(0, Math.min(100, ((v - lo) / (hi - lo || 1)) * 100));
  };
  Core.stats = () => ({
    on: D.modules.filter(m => Core.isOn(m)).length,
    total: D.modules.length,
    binds: Object.values(S.bind).filter(Boolean).length,
  });

  // ------------------------------------------------------------------ widgets
  const W = Core.W = {};

  W.switchEl = (on, onToggle, cls = '') => {
    const b = h('button', { class: 'sw' + (on ? ' on' : '') + (cls ? ' ' + cls : ''), type: 'button', role: 'switch', 'aria-checked': String(!!on) }, h('i'));
    b.addEventListener('click', (e) => {
      e.stopPropagation();
      const next = !b.classList.contains('on');
      b.classList.toggle('on', next);
      b.setAttribute('aria-checked', String(next));
      onToggle(next);
    });
    return b;
  };
  W.keycap = (label, title) => h('span', { class: 'key' + (label ? '' : ' empty'), title: title || (label ? 'Бинд' : 'Бинд не назначен'), text: label || '—' });

  // ------------------------------------------------------------------ host
  Core.createHost = (opts) => {
    const screenEl = opts.screen;
    const gui = h('div', { class: 'gui' });
    screenEl.append(gui);

    let z = 10;
    const layers = [];
    let keyCapture = null;

    const host = {
      gui, screen: screenEl,
      notify(text) {
        let t = gui.querySelector('.toast');
        if (!t) { t = h('div', { class: 'toast', role: 'status' }); gui.append(t); }
        t.textContent = text;
        requestAnimationFrame(() => t.classList.add('on'));
        clearTimeout(t._h);
        t._h = setTimeout(() => t.classList.remove('on'), 2000);
      },
      zTop(el) { el.style.zIndex = String(++z); return el; },
      captureKey(fn) { keyCapture = fn; },
      closeMenus() { layers.filter(l => l.menu).slice().forEach(l => l.close()); },
    };

    host.modal = ({ title, body, width = 320, actions = [], onClose, headExtra }) => {
      host.closeMenus();
      const scrim = h('div', { class: 'gui-modal-scrim', style: { position: 'absolute', inset: '0', zIndex: String(++z) } });
      const box = h('div', { class: 'gui-modal', role: 'dialog', 'aria-label': title, style: { width: width + 'px' } },
        h('div', { class: 'gui-modal-head' },
          h('b', { text: title }),
          headExtra || '',
          h('button', { class: 'icon-btn', type: 'button', 'aria-label': 'Закрыть', onClick: () => close() }, '×')),
        h('div', { class: 'gui-modal-body scroll' }, body || ''),
        actions.length ? h('div', { class: 'gui-modal-foot' },
          ...actions.map(a => h('button', { class: 'btn' + (a.primary ? ' on' : ''), type: 'button', text: a.label, onClick: () => a.action && a.action() }))) : '');
      scrim.addEventListener('mousedown', (e) => { if (e.target === scrim) close(); });
      scrim.append(box);
      gui.append(scrim);
      function close() {
        if (!scrim.isConnected) return;
        scrim.remove();
        const i = layers.indexOf(entry); if (i >= 0) layers.splice(i, 1);
        onClose && onClose();
      }
      const entry = { el: scrim, modal: true, close };
      layers.push(entry);
      return close;
    };

    host.menu = (x, y, items) => {
      const menu = h('div', { class: 'gui-menu', role: 'menu', style: { left: x + 'px', top: y + 'px', zIndex: String(++z) } });
      items.forEach(it => {
        if (it === '-') { menu.append(h('div', { class: 'gui-menu-sep' })); return; }
        const b = h('button', { type: 'button', role: 'menuitem', class: 'gui-menu-item' + (it.danger ? ' danger' : ''), disabled: it.disabled ? true : false },
          h('span', { text: it.label }),
          it.right ? h('span', { class: 'gui-menu-right', text: it.right }) : '');
        b.addEventListener('click', (e) => { e.stopPropagation(); close(); it.action && it.action(); });
        menu.append(b);
      });
      gui.append(menu);
      const w = menu.offsetWidth, hgt = menu.offsetHeight;
      menu.style.left = Math.max(6, Math.min(x, 960 - w - 6)) + 'px';
      menu.style.top = Math.max(6, Math.min(y, 540 - hgt - 6)) + 'px';
      const off = (e) => { if (!menu.contains(e.target)) close(); };
      setTimeout(() => document.addEventListener('pointerdown', off), 0);
      function close() { document.removeEventListener('pointerdown', off); menu.remove(); const i = layers.indexOf(entry); if (i >= 0) layers.splice(i, 1); }
      const entry = { el: menu, menu: true, close };
      layers.push(entry);
      const prev = layers.filter(l => l.menu);
      if (prev.length > 1) prev[0].close();
      return close;
    };

    host.escape = () => {
      for (let i = layers.length - 1; i >= 0; i--) {
        if (!layers[i].el.isConnected) { layers.splice(i, 1); continue; }
        layers[i].close();
        return true;
      }
      return false;
    };

    function deliver(code) {
      if (!keyCapture) return;
      if (code === 'M1') { host.notify('Левая кнопка занята — выберите другую'); return; }
      const fn = keyCapture; keyCapture = null; fn(code);
    }
    // bind capture: listen in the capture phase so the click never reaches the interface
    gui.addEventListener('mousedown', (e) => { if (keyCapture) { e.preventDefault(); e.stopPropagation(); deliver('M' + (e.button + 1)); } }, true);
    document.addEventListener('mousedown', (e) => {
      // a click outside the window during capture also counts as a mouse button
      if (!keyCapture) return;
      e.preventDefault(); e.stopPropagation(); deliver('M' + (e.button + 1));
    }, true);

    document.addEventListener('keydown', (e) => {
      if (keyCapture) {
        // the bind is mouse-only: Esc cancels the capture, every other key is ignored
        e.preventDefault();
        if (e.key === 'Escape') {
          const fn = keyCapture; keyCapture = null;
          host.escape();
          fn(null);
        }
        return;
      }
      if (e.key === 'Escape') { if (host.escape()) e.preventDefault(); return; }
      const tag = (e.target && e.target.tagName) || '';
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
      if ((e.ctrlKey || e.metaKey) && e.key.toLowerCase() === 'f') { e.preventDefault(); host.focusSearch && host.focusSearch(); return; }
      host.onKey && host.onKey(e);
    });

    // bind is a mouse button: pressing the assigned button inside the window toggles the module
    gui.addEventListener('mousedown', (e) => {
      if (keyCapture || e.button === 0) return;
      if (e.target.closest('.gui-modal-scrim, .gui-menu, .mt-row, input, select')) return;
      const code = 'M' + (e.button + 1);
      const key = Object.keys(S.bind).find(k => S.bind[k] === code);
      const mod = key && D.modules.find(m => (m.cls || m.name) === key);
      if (!mod || mod.name === 'Interface') return;
      e.preventDefault();
      Core.toggle(mod, host);
      host.reload && host.reload();
      host.notify(mod.name + (Core.isOn(mod) ? ' включён' : ' выключен'));
    });

    return host;
  };

  // ------------------------------------------------------------------ shared dialogs
  /** Bind capture: only a mouse button is bound, Esc cancels and leaves the bind untouched. */
  Core.captureBind = (m, host, done) => {
    let closed = false;
    const close = host.modal({
      title: 'Кнопка мыши для «' + m.name + '»',
      width: 320,
      body: h('div', { class: 'txt' }, 'Нажмите ', h('b', { text: 'среднюю кнопку мыши' }), ' — или любую другую кнопку, кроме левой. ', h('b', { text: 'Esc' }), ' — отмена.'),
      actions: [{ label: 'Снять бинд', action: () => { if (closed) return; closed = true; Core.setBind(m, ''); close(); done && done(); host.notify(m.name + ': бинд снят'); } },
        { label: 'Отмена', action: () => { if (closed) return; closed = true; close(); } }],
      onClose: () => { closed = true; },
    });
    host.captureKey((code) => {
      if (code === null || closed) return;
      closed = true;
      Core.setBind(m, code);
      close();
      done && done();
      host.notify(m.name + ' → ' + Core.bindName(code));
    });
  };

  Core.resetState = () => { init(); Core.resetTheme && Core.resetTheme(); };
})();
