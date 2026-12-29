/* Zombie ClickGUI lab — shared core: state, widgets, host (toast / modal / context menu / windows). */
(() => {
  const D = window.ZOMBIE_DATA;
  const Core = (window.Core = {});
  Core.D = D;

  // ------------------------------------------------------------------ icons (Phosphor subset from Icons.java)
  const ICON = {
    SWORD: 0xE000, RUN: 0xE001, EYE: 0xE002, USER: 0xE003, GLOBE: 0xE004, SETTINGS: 0xE005,
    SEARCH: 0xE006, CHEVRON_DOWN: 0xE007, CHECK: 0xE008, CLOSE: 0xE009, KEYBOARD: 0xE00A,
    GAUGE: 0xE00B, CLOCK: 0xE00E, SUN: 0xE00F, MOON: 0xE010, HEART: 0xE011, SHIELD: 0xE012,
    WARNING: 0xE015, MOVE: 0xE016, GRID: 0xE017, BOLT: 0xE019, TARGET: 0xE01C,
    POWER: 0xE021, REFRESH: 0xE022, MAGNET: 0xE02A, PALETTE: 0xE02C, LAYERS: 0xE02D,
    STAR: 0xE02E, CROSSHAIR: 0xE030, LAYOUT: 0xE031, COPY: 0xE032, DELETE: 0xE033,
    DOWNLOAD: 0xE034, UPLOAD: 0xE035, ADD: 0xE036, EDIT: 0xE037, DROP: 0xE038,
    KEY: 0xE03A, LOGO: 0xE03B, FOLDER: 0xE03C, SAVE: 0xE03D, PLAY: 0xE03E, NEXT: 0xE040,
    PREV: 0xE041, FILE: 0xE047, MORE: 0xE04B, PASTE: 0xE04C,
  };
  Core.ICON = ICON;
  Core.icon = (name, size = 16) => `<i class="icon" aria-hidden="true" style="font-size:${size}px">&#x${ICON[name].toString(16).toUpperCase()};</i>`;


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
      else if (k === 'dataset') Object.assign(el.dataset, v);
      else el.setAttribute(k, v === true ? '' : v);
    }
    for (const kid of kids.flat(9)) {
      if (kid == null || kid === false) continue;
      el.append(kid.nodeType ? kid : document.createTextNode(String(kid)));
    }
    return el;
  };
  Core.el = h;
  Core.plain = (s) => String(s == null ? '' : s).replace(/[&<>"]/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' }[c]));

  // ------------------------------------------------------------------ state
  const store = { on: {}, value: {}, bind: {} };
  const S = Core.S = store;

  function normVal(s) {
    if (s.t === 'bool') return !!s.v;
    if (s.t === 'num') return Number(s.v);
    if (s.t === 'color') return String(s.v);
    if (s.t === 'multi') return s.opts.map(o => (s.v || []).includes(o));
    return String(s.v);
  }
  const key = (name, sName) => name + '\u0000' + sName;

  function initState() {
    for (const m of D.modules) {
      store.on[m.name] = !!m.on;
      for (const s of m.settings) store.value[key(m.name, s.n)] = normVal(s);
    }
    store.bind = Object.assign({}, D.binds);
  }
  Core.resetState = initState;
  initState();

  Core.getVal = (m, s) => store.value[key(m.name, s.n)];
  Core.setVal = (m, s, v) => { store.value[key(m.name, s.n)] = v; };
  Core.isOn = (m) => (m && m.name === 'Interface') ? true : !!(m && store.on[m.name]);
  Core.setBind = (m, b) => { store.bind[m.name] = b || ''; };
  Core.getBind = (m) => store.bind[m.name] || '';

  Core.resetModule = (m) => { for (const s of m.settings) store.value[key(m.name, s.n)] = normVal(s); };
  Core.mod = (name) => D.modules.find(m => m.name === name);
  Core.modules = () => D.modules;
  Core.catTitle = (c) => D.cats[c] || c;
  Core.catCount = (c) => D.modules.filter(m => m.cat === c).length;
  Core.enabledCount = (c) => D.modules.filter(m => (!c || m.cat === c) && Core.isOn(m)).length;
  Core.showInList = (m) => { const v = store.value[key(m.name, 'show')]; return v === undefined ? true : v; };
  Core.setShowInList = (m, v) => { store.value[key(m.name, 'show')] = v; };

  Core.fmt = (s, v) => {
    const step = s.step || 1;
    const dec = step >= 1 ? 0 : step >= 0.1 ? 1 : step >= 0.01 ? 2 : 3;
    let n = Number(v).toFixed(dec);
    if (dec > 0) n = n.replace(/0+$/, '').replace(/\.$/, '');
    return n + (s.s || '');
  };
  Core.clampNum = (s, v) => {
    const step = s.step || 1;
    const lo = Math.min(s.min, s.max), hi = Math.max(s.min, s.max);
    const r = Math.round((v - lo) / step) * step + lo;
    return Math.max(lo, Math.min(hi, Number(r.toFixed(4))));
  };

  // ------------------------------------------------------------------ widgets
  const W = Core.W = {};

  W.switchEl = (on, onToggle, cls = '') => {
    const b = h('button', { class: 'sw' + (on ? ' on' : '') + (cls ? ' ' + cls : ''), type: 'button', role: 'switch', 'aria-checked': String(!!on) },
      h('i'));
    b.addEventListener('click', (e) => {
      e.stopPropagation();
      const next = !b.classList.contains('on');
      b.classList.toggle('on', next);
      b.setAttribute('aria-checked', String(next));
      onToggle(next);
    });
    return b;
  };
  W.keycap = (label) => label ? h('span', { class: 'key', text: label }) : h('span', { class: 'key empty', text: '—' });
  W.ic = (cls = 'ic') => h('span', { class: cls, 'aria-hidden': 'true' });
  W.iconEl = (name, size = 16) => {
    const el = h('i', { class: 'icon', 'aria-hidden': 'true', style: { fontSize: size + 'px' } });
    el.innerHTML = '&#' + ICON[name] + ';';
    return el;
  };
  Core.iconEl = W.iconEl;

  W.slider = (s, m, opts = {}) => {
    const val = Core.getVal(m, s);
    const lo = Math.min(s.min, s.max), hi = Math.max(s.min, s.max);
    const pct = Math.max(0, Math.min(100, ((val - lo) / (hi - lo || 1)) * 100));
    const wrap = h('div', { class: 'setcontrol', style: { flex: '1', display: 'flex', alignItems: 'center', gap: '10px', minWidth: 0 } });
    const valEl = h('span', { class: 'val', text: Core.fmt(s, val) });
    const input = h('input', {
      class: 'range' + (opts.big ? ' big' : ''), type: 'range', min: lo, max: hi, step: s.step || 1, value: val,
      'aria-label': s.n,
    });
    input.style.setProperty('--p', pct + '%');
    input.addEventListener('input', () => {
      const v = Core.clampNum(s, Number(input.value));
      Core.setVal(m, s, v);
      input.style.setProperty('--p', (((v - lo) / (hi - lo || 1)) * 100) + '%');
      valEl.textContent = Core.fmt(s, v);
      opts.onChange && opts.onChange(v);
    });
    input.addEventListener('pointerdown', e => e.stopPropagation());
    input.addEventListener('keydown', e => e.stopPropagation());
    if (opts.valueFirst) wrap.append(valEl, input); else wrap.append(input, valEl);
    return wrap;
  };

  W.chips = (opts, current, onToggle, single = null) => {
    const row = h('div', { class: 'setcontrol', style: { display: 'flex', flexWrap: 'wrap', gap: '6px' } });
    opts.forEach((o, i) => {
      const on = single ? current === o : !!current[i];
      const c = h('button', { class: 'chip' + (on ? ' on' : ''), type: 'button', text: o });
      c.addEventListener('click', (e) => { e.stopPropagation(); onToggle(o, i); });
      row.append(c);
    });
    return row;
  };

  W.color = (s, m) => {
    const v = Core.getVal(m, s);
    const box = h('label', { class: 'colorbox', style: { cursor: 'pointer' } });
    const sw = h('span', { class: 'swatch', style: { background: v } });
    const hex = h('span', { text: v.toUpperCase() });
    const inp = h('input', { type: 'color', value: v, style: { position: 'absolute', opacity: '0', width: '1px', height: '1px', pointerEvents: 'none' } });
    inp.addEventListener('input', () => {
      Core.setVal(m, s, inp.value);
      sw.style.background = inp.value;
      hex.textContent = inp.value.toUpperCase();
    });
    inp.addEventListener('click', e => e.stopPropagation());
    box.addEventListener('click', () => inp.click());
    box.append(sw, hex, inp);
    return box;
  };

  /** Inline dropdown: options with a tick on the current value. */
  W.select = (s, m, opts = {}) => {
    const host = opts.host || Core._host;
    const wrap = h('div', { style: { position: 'relative', width: opts.width || '132px', flex: '0 0 auto' } });
    const paint = () => {
      wrap.replaceChildren();
      const cur = Core.getVal(m, s);
      const btn = h('button', { type: 'button', 'aria-haspopup': 'listbox', 'aria-expanded': 'false', style: {
        display: 'flex', alignItems: 'center', gap: '6px', width: '100%', height: '26px', padding: '0 8px', cursor: 'pointer',
        background: 'var(--panel-2)', border: '1px solid var(--line)', borderRadius: '5px', color: 'var(--text)', fontSize: '11px', textAlign: 'left',
      } }, h('span', { class: 'ellipsis', style: { flex: '1' }, text: cur }), W.iconEl('CHEVRON_DOWN', 8));
      btn.addEventListener('click', (e) => {
        e.stopPropagation();
        const r = btn.getBoundingClientRect(), scr = host.getBoundingClientRect();
        const k = Core.scale || 1;
        const x = (r.left - scr.left) / k, y = (r.bottom - scr.top) / k + 4;
        host.menu(x, y, s.opts.map(o => ({ label: o, right: o === cur ? '✓' : '', action: () => { Core.setVal(m, s, o); paint(); opts.onChange && opts.onChange(o); } })));
      });
      wrap.append(btn);
    };
    paint();
    return wrap;
  };

  W.modeCycle = (s, m) => {
    const v = Core.getVal(m, s);
    const b = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', gap: '6px' } },
      h('span', { text: v }), W.iconEl('CHEVRON_DOWN', 8));
    b.title = 'Следующий вариант: ' + s.opts.join(' → ');
    b.addEventListener('click', (e) => {
      e.stopPropagation();
      const i = s.opts.indexOf(Core.getVal(m, s));
      const next = s.opts[(i + 1) % s.opts.length];
      Core.setVal(m, s, next);
      b.firstChild.textContent = next;
    });
    return b;
  };

  /** One settings row. opts: {modeChips: bool} */
  W.settingRow = (m, s, opts = {}) => {
    const isWrap = s.t === 'multi' || (s.t === 'mode' && opts.modeChips);
    const row = h('div', { class: 'setrow' + (opts.stacked ? ' stacked' : '') + (isWrap ? ' wrap' : '') });
    const label = h('div', { class: 'setlabel' }, h('span', { class: 'ellipsis', text: s.n }));
    row.append(label);
    if (s.t === 'num') row.append(W.slider(s, m, opts));
    else if (s.t === 'bool') {
      const ctl = h('div', { class: 'setcontrol' });
      const paint = () => ctl.replaceChildren(W.switchEl(Core.getVal(m, s), (v) => { Core.setVal(m, s, v); paint(); }));
      paint();
      row.append(ctl);
    } else if (s.t === 'mode') {
      if (opts.modeChips) {
        row.append(W.chips(s.opts, Core.getVal(m, s), (o) => { Core.setVal(m, s, o); row.replaceWith(W.settingRow(m, s, opts)); }, true));
      } else {
        row.append(W.modeCycle(s, m));
      }
    } else if (s.t === 'multi') {
      const val = Core.getVal(m, s);
      row.append(W.chips(s.opts, val, (o, i) => {
        val[i] = !val[i];
        Core.setVal(m, s, val);
        row.replaceWith(W.settingRow(m, s, opts));
      }));
    } else if (s.t === 'color') {
      row.append(W.color(s, m));
    } else {
      row.append(h('span', { class: 'val', text: String(Core.getVal(m, s)) }));
    }
    return row;
  };

  /** Settings list for a module. opts: {modeChips, limit} */
  W.settings = (m, opts = {}) => {
    const box = h('div', { class: 'settings' });
    if (opts.cols) { box.style.columnCount = String(opts.cols); box.style.columnGap = (opts.gap || 24) + 'px'; }
    const list = m.settings.slice(0, opts.limit || m.settings.length);
    if (!list.length) {
      box.append(h('div', { class: 'setrow wrap', style: { color: 'var(--faint)' } }, h('div', { class: 'setlabel', text: m.name === 'Optimazer' ? 'Настройки модуля — в одном действии «Оптимизировать»' : 'У этого модуля нет настроек' })));
      return box;
    }
    list.forEach(s => { const r = W.settingRow(m, s, opts); if (opts.cols) r.style.breakInside = 'avoid'; box.append(r); });
    return box;
  };

  /** Settings for the client pages: the Interface material group first. */
  W.clientSettings = (opts = {}) => {
    const m = Core.mod('Interface');
    const box = h('div', { class: 'settings' });
    if (!m) return box;
    m.settings.slice(0, 8).forEach(s => box.append(W.settingRow(m, s, opts)));
    return box;
  };

  /** Toggle a module and notify. */
  Core.toggle = (m, host, force) => {
    if (m.name === 'Interface') { if (host && host.notify) host.notify('Interface — клиентский модуль, всегда включён'); return true; }
    const v = force === undefined ? !Core.isOn(m) : !!force;
    store.on[m.name] = v;
    if (host && host.notify) host.notify(m.name + (v ? ' включён' : ' выключен'));
    return v;
  };

  /** Bind capture overlay. */
  Core.captureBind = (m, host, onDone) => {
    const close = host.modal({
      title: 'Клавиша для «' + m.name + '»',
      width: 300,
      body: h('div', { style: { color: 'var(--dim)', fontSize: '12px' } },
        'Нажмите клавишу или кнопку мыши. ', h('b', { style: { color: 'var(--text)' }, text: 'Esc' }), ' — снять бинд.'),
      actions: [{ label: 'Отмена', action: () => close() }],
    });
    host.captureKey((code) => {
      Core.setBind(m, code);
      close();
      onDone && onDone();
      host.notify(code ? m.name + ' → ' + code : m.name + ': бинд снят');
    });
  };

  // ------------------------------------------------------------------ host: layers over the mock screen
  Core.createHost = (opts) => {
    const h = Core.h;
    const screenEl = opts.screen;
    const gui = h('div', { class: 'gui' });
    screenEl.append(gui);

    let z = 10;
    const layers = [];
    let keyCapture = null;

    const host = {
      gui, screen: screenEl, layout: opts.layout || {},
      notify(text) {
        let t = gui.querySelector('.toast');
        if (!t) { t = h('div', { class: 'toast' }); gui.append(t); }
        t.textContent = text;
        requestAnimationFrame(() => t.classList.add('on'));
        clearTimeout(t._h);
        t._h = setTimeout(() => t.classList.remove('on'), 2200);
      },
      zTop(el) { el.style.zIndex = String(++z); return el; },
      captureKey(fn) { keyCapture = fn; },
    };

    // ---- modal
    host.modal = ({ title, body, width = 320, actions = [], onClose, headExtra }) => {
      const scrim = h('div', { class: 'gui-modal-scrim', style: { position: 'absolute', inset: '0', background: 'rgba(4,5,8,.55)', zIndex: String(++z) } });
      const box = h('div', { class: 'gui-modal', role: 'dialog', 'aria-label': title, style: {
        position: 'absolute', left: '50%', top: '50%', transform: 'translate(-50%,-50%)', width: width + 'px',
        maxHeight: '86%', display: 'flex', flexDirection: 'column', background: 'var(--panel)', border: '1px solid var(--line-strong)',
        borderRadius: '8px', boxShadow: '0 24px 60px -20px var(--shadow)', overflow: 'hidden', fontSize: '12px',
      } });
      const head = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: '40px', padding: '0 14px', borderBottom: '1px solid var(--line)', flex: '0 0 auto' } },
        h('b', { style: { flex: '1', fontWeight: '500', fontSize: '13px' }, text: title }),
        headExtra || '',
        h('button', { class: 'btn ghost', type: 'button', style: { width: '24px', height: '24px', padding: '0', color: 'var(--faint)' }, onClick: () => close() }, '×'));
      const content = h('div', { class: 'scroll', style: { padding: '12px 14px', overflowY: 'auto', flex: '1', minHeight: '0' } });
      if (body) content.append(body);
      box.append(head, content);
      if (actions.length) {
        const foot = h('div', { style: { display: 'flex', justifyContent: 'flex-end', gap: '8px', padding: '10px 14px', borderTop: '1px solid var(--line)', flex: '0 0 auto' } });
        actions.forEach(a => foot.append(h('button', { class: 'btn' + (a.primary ? ' on' : ''), type: 'button', text: a.label, onClick: () => a.action && a.action() })));
        box.append(foot);
      }
      scrim.addEventListener('mousedown', (e) => { if (e.target === scrim) close(); });
      scrim.append(box);
      gui.append(scrim);
      function close() {
        if (!scrim.isConnected) return;
        scrim.remove();
        const i = layers.indexOf(entry); if (i >= 0) layers.splice(i, 1);
        onClose && onClose();
      }
      const entry = { el: scrim, close };
      layers.push(entry);
      return close;
    };

    // ---- context menu
    host.menu = (x, y, items) => {
      const menu = h('div', { class: 'gui-menu', role: 'menu', style: {
        position: 'absolute', left: x + 'px', top: y + 'px', minWidth: '172px', padding: '4px', background: 'var(--panel)',
        border: '1px solid var(--line-strong)', borderRadius: '6px', boxShadow: '0 16px 40px -12px var(--shadow)', zIndex: String(++z), fontSize: '12px',
      } });
      items.forEach(it => {
        if (it === '-') { menu.append(h('div', { style: { height: '1px', margin: '4px 0', background: 'var(--line)' } })); return; }
        const b = h('button', { class: 'btn ghost', type: 'button', style: {
          width: '100%', height: '26px', justifyContent: 'space-between', border: '0', padding: '0 8px',
          color: it.danger ? 'var(--accent)' : it.disabled ? 'var(--faint)' : 'var(--text)', pointerEvents: it.disabled ? 'none' : '',
        } }, h('span', { text: it.label }), it.right ? h('span', { class: 'count', text: it.right }) : '');
        b.addEventListener('click', (e) => { e.stopPropagation(); close(); it.action && it.action(); });
        menu.append(b);
      });
      gui.append(menu);
      const r = menu.getBoundingClientRect(), s = gui.getBoundingClientRect();
      if (r.right > s.right - 4) menu.style.left = Math.max(4, Math.min(x, 960 - r.width / (s.width / 960) - 4)) + 'px';
      if (r.bottom > s.bottom - 4) menu.style.top = 'auto', menu.style.bottom = (540 - y - 4) + 'px';
      const off = (e) => { if (!menu.contains(e.target)) close(); };
      setTimeout(() => document.addEventListener('pointerdown', off, { once: false }), 0);
      function close() { document.removeEventListener('pointerdown', off); menu.remove(); const i = layers.indexOf(entry); if (i >= 0) layers.splice(i, 1); }
      const entry = { el: menu, menu: true, close };
      layers.push(entry);
      const prev = layers.filter(l => l.menu);
      if (prev.length > 1) prev[0].close();
      return close;
    };

    // ---- draggable window
    host.win = ({ title, icon, x, y, w, h: hh, onClose, headExtra, bodyEl, ignoreClose }) => {
      const win = h('div', { class: 'gui-win', style: {
        position: 'absolute', left: x + 'px', top: y + 'px', width: w + 'px', height: hh + 'px', display: 'flex', flexDirection: 'column',
        background: 'var(--panel)', border: '1px solid var(--line-strong)', borderRadius: '8px', overflow: 'hidden',
        boxShadow: '0 20px 50px -18px var(--shadow)', zIndex: String(++z), fontSize: '12px',
      } });
      const headEl = h('div', { class: 'gui-win-head', style: {
        display: 'flex', alignItems: 'center', gap: '8px', height: '32px', flex: '0 0 auto', padding: '0 8px 0 12px',
        background: 'var(--panel-2)', borderBottom: '1px solid var(--line)', cursor: 'grab', userSelect: 'none',
      } }, icon || '', h('b', { style: { flex: '1', fontWeight: '500', fontSize: '12px' }, class: 'ellipsis', text: title }), headExtra || '');
      const closeBtn = ignoreClose ? null : h('button', { class: 'btn ghost', type: 'button', style: { width: '20px', height: '20px', padding: '0', color: 'var(--faint)' },
        onClick: (e) => { e.stopPropagation(); kill(); } }, '×');
      if (closeBtn) headEl.append(closeBtn);
      const content = h('div', { class: 'gui-win-body', style: { flex: '1', minHeight: '0', overflow: 'hidden', display: 'flex', flexDirection: 'column' } });
      if (bodyEl) content.append(bodyEl);
      win.append(headEl, content);
      win.addEventListener('pointerdown', () => host.zTop(win), true);
      let drag = null;
      headEl.addEventListener('pointerdown', (e) => {
        if (e.target.closest('button')) return;
        drag = { x: e.clientX, y: e.clientY, l: parseFloat(win.style.left), t: parseFloat(win.style.top) };
        headEl.style.cursor = 'grabbing';
        headEl.setPointerCapture(e.pointerId);
      });
      headEl.addEventListener('pointermove', (e) => {
        if (!drag) return;
        const k = Core.scale || 1;
        const nx = Math.max(0, Math.min(960 - parseFloat(win.style.width), drag.l + (e.clientX - drag.x) / k));
        const ny = Math.max(0, Math.min(540 - 32, drag.t + (e.clientY - drag.y) / k));
        win.style.left = nx + 'px';
        win.style.top = ny + 'px';
      });
      headEl.addEventListener('pointerup', () => { drag = null; headEl.style.cursor = 'grab'; });
      gui.append(win);
      function kill() { win.remove(); const i = layers.indexOf(entry); if (i >= 0) layers.splice(i, 1); onClose && onClose(); }
      const entry = { el: win, win: true, close: kill };
      layers.push(entry);
      return { el: win, body: content, head: headEl, close: kill };
    };

    host.escape = () => {
      for (let i = layers.length - 1; i >= 0; i--) {
        if (!layers[i].el.isConnected) { layers.splice(i, 1); continue; }
        layers[i].close();
        return true;
      }
      return false;
    };
    host.popLayer = (el) => { const i = layers.findIndex(l => l.el === el); if (i >= 0) layers.splice(i, 1); };

    // ---- key routing
    document.addEventListener('keydown', (e) => {
      if (keyCapture && !e.ctrlKey && !e.metaKey && !e.altKey) {
        e.preventDefault();
        const fn = keyCapture; keyCapture = null;
        fn(e.key === 'Escape' ? '' : (e.key.length === 1 ? e.key.toUpperCase() : e.key));
        return;
      }
      if (e.key === 'Escape') {
        if (host.escape()) e.preventDefault();
        return;
      }
      const tag = (e.target && e.target.tagName) || '';
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
      if ((e.ctrlKey || e.metaKey) && e.key.toLowerCase() === 'f') {
        e.preventDefault();
        host.focusSearch && host.focusSearch();
      }
      host.onKey && host.onKey(e);
    });
    // mouse binds for capture
    gui.addEventListener('mousedown', (e) => {
      if (keyCapture) {
        e.preventDefault(); e.stopPropagation();
        const fn = keyCapture; keyCapture = null;
        fn('M' + (e.button + 1));
      }
    }, true);

    return host;
  };

  // ------------------------------------------------------------------ list helpers (used by layouts)
  Core.filterSort = (query, cat, state) => {
    const q = (query || '').trim().toLowerCase();
    let list = D.modules.filter(m => {
      if (cat && cat !== 'ALL' && m.cat !== cat) return false;
      if (state === 'on' && !Core.isOn(m)) return false;
      if (state === 'bind' && !Core.getBind(m)) return false;
      if (!q) return true;
      return m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q) ||
        m.settings.some(s => s.n.toLowerCase().includes(q));
    });
    return list;
  };

  Core.W = W;
  Core.toast = (host, text) => host.notify(text);
})();
