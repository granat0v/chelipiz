/* Zombie ClickGUI — the details of the "Folders" interface: settings meters, the module menu, settings pages. */
(() => {
  const { h, W } = window.Core;
  const Core = window.Core;
  const D = window.ZOMBIE_DATA;
  const P = (window.P = {});

  // ---------------------------------------------------------------- settings meters
  /**
   * A setting as a "meter": the row itself is the value bar.
   *   num   — drag anywhere on the row, ↓/↑ for one step from the keyboard
   *   bool  — click the row
   *   mode  — click cycles the options, right click goes back; long lists open a menu
   *   multi — chips inside the row
   *   color — swatch and HEX
   */
  P.meters = (m, opts = {}) => {
    const box = h('div', { class: 'mt' });
    const onChange = opts.onChange || (() => {});
    if (!m.settings.length) {
      box.append(h('div', { class: 'mt-empty', text: m.name === 'Optimazer' ? 'This module has a single button — “Optimize” — and no settings of its own.' : 'This module has no settings.' }));
      return box;
    }
    m.settings.forEach((s, i) => {
      const last = i === m.settings.length - 1;
      const row = h('div', { class: 'mt-row' + (s.t === 'multi' ? ' is-multi' : '') + (last ? ' is-last' : ''), 'data-type': s.t, 'data-name': s.n, title: s.n });
      const fill = h('span', { class: 'mt-fill' });
      const name = h('span', { class: 'mt-name ellipsis', text: s.n });
      const val = h('span', { class: 'mt-val' });
      row.append(fill, name, val);

      if (s.t === 'num') {
        const paint = () => {
          const v = Core.get(m, s);
          fill.style.width = Core.pct(s, v) + '%';
          val.textContent = Core.fmt(s, v);
        };
        const fromX = (clientX) => {
          const r = row.getBoundingClientRect();
          const k = Math.max(0, Math.min(1, (clientX - r.left) / Math.max(1, r.width)));
          const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
          Core.set(m, s, Core.snap(s, lo + k * (hi - lo)));
          paint(); onChange();
        };
        let drag = false;
        row.addEventListener('pointerdown', (e) => {
          if (e.button !== 0) return;
          drag = true;
          row.setPointerCapture && row.setPointerCapture(e.pointerId);
          fromX(e.clientX);
        });
        row.addEventListener('pointermove', (e) => { if (drag) fromX(e.clientX); });
        row.addEventListener('pointerup', () => { drag = false; });
        row.addEventListener('pointercancel', () => { drag = false; });
        row.addEventListener('keydown', (e) => {
          if (e.key !== 'ArrowRight' && e.key !== 'ArrowLeft' && e.key !== 'ArrowDown' && e.key !== 'ArrowUp') return;
          e.preventDefault(); e.stopPropagation();
          const dir = (e.key === 'ArrowRight' || e.key === 'ArrowUp') ? 1 : -1;
          Core.set(m, s, Core.snap(s, Core.get(m, s) + dir * (s.step || 1)));
          paint(); onChange();
        });
        paint();
      } else if (s.t === 'bool') {
        const paint = () => {
          const v = Core.get(m, s);
          row.classList.toggle('on', v);
          fill.style.width = v ? '100%' : '0%';
          val.textContent = v ? 'on' : 'off';
        };
        row.addEventListener('click', (e) => { e.stopPropagation(); Core.set(m, s, !Core.get(m, s)); paint(); onChange(); });
        paint();
      } else if (s.t === 'mode') {
        const many = s.opts.length > 4;
        const paint = () => {
          const v = Core.get(m, s);
          const idx = Math.max(0, s.opts.indexOf(v));
          fill.style.width = (s.opts.length > 1 ? (idx / (s.opts.length - 1)) * 100 : 100) + '%';
          val.textContent = String(v);
          row.classList.toggle('has-more', many);
        };
        const cycle = (dir) => {
          const idx = s.opts.indexOf(Core.get(m, s));
          Core.set(m, s, s.opts[(idx + dir + s.opts.length) % s.opts.length]);
          paint(); onChange();
        };
        row.addEventListener('click', (e) => {
          e.stopPropagation();
          if (!many) { cycle(1); return; }
          const host = opts.host;
          if (!host || !row.isConnected) { cycle(1); return; }
          const r = row.getBoundingClientRect(), scr = host.gui.getBoundingClientRect();
          const k = window.Core.scale || 1;
          const cur = Core.get(m, s);
          host.menu((r.left - scr.left) / k, (r.bottom - scr.top) / k + 2,
            s.opts.map(o => ({ label: o, right: o === cur ? '✓' : '', action: () => { Core.set(m, s, o); paint(); onChange(); } })));
        });
        row.addEventListener('contextmenu', (e) => { e.preventDefault(); e.stopPropagation(); if (!many) cycle(-1); });
        paint();
      } else if (s.t === 'multi') {
        const chips = h('div', { class: 'mt-chips' });
        const paint = () => {
          const v = Core.get(m, s);
          chips.replaceChildren(...s.opts.map((o, k) => {
            const c = h('button', { type: 'button', class: 'chip' + (v[k] ? ' on' : ''), text: o });
            c.addEventListener('click', (e) => { e.stopPropagation(); v[k] = !v[k]; Core.set(m, s, v.slice()); paint(); onChange(); });
            return c;
          }));
        };
        fill.style.display = 'none';
        val.style.display = 'none';
        name.classList.add('mt-name-top');
        row.append(chips);
        paint();
      } else if (s.t === 'color') {
        const sw = h('span', { class: 'mt-swatch' });
        const input = h('input', { type: 'color', 'aria-label': s.n, tabindex: '-1' });
        const paint = () => {
          const v = Core.get(m, s);
          sw.style.background = v;
          input.value = v;
          fill.style.width = '100%';
          fill.style.background = v;
          fill.style.opacity = '.16';
          val.textContent = String(v).toUpperCase();
        };
        input.addEventListener('input', () => { Core.set(m, s, input.value); paint(); onChange(); });
        row.addEventListener('click', (e) => { e.stopPropagation(); input.click(); });
        val.before(sw, input);
        paint();
      } else {
        fill.style.display = 'none';
        val.textContent = String(Core.get(m, s));
      }
      box.append(row);
    });
    return box;
  };

  // ---------------------------------------------------------------- module menu
  P.moduleMenu = (host, m, e, done) => {
    const r = host.gui.getBoundingClientRect(); const k = window.Core.scale || 1;
    const items = [
      { label: 'Assign bind', right: Core.bindName(Core.bind(m)), action: () => Core.captureBind(m, host, done) },
      { label: 'Reset settings', action: () => { Core.resetModule(m); done && done(); host.notify(m.name + ': settings reset'); } },
      '-',
      Core.isOn(m) ? { label: 'Disable', action: () => { Core.toggle(m, host, false); done && done(); } } : null,
      Core.hidden(m) ? { label: 'Show in folder', action: () => { Core.hide(m, false); done && done(); } }
        : { label: 'Hide from folder', action: () => { Core.hide(m, true); done && done(); host.notify(m.name + ' hidden from the folder'); } },
    ].filter(Boolean);
    host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, items);
  };

  // ---------------------------------------------------------------- the settings pages: interface, themes, ambience, configs, accounts, keys
  const cfgSeq = { v: 100 };
  const configs = () => {
    if (!D.configs) {
      D.configs = [
        { id: 1, name: 'Default', folder: 'pvp', size: '2.4', when: 'today' },
        { id: 2, name: 'Practice', folder: 'pvp', size: '1.9', when: 'yesterday' },
        { id: 3, name: 'Raids', folder: 'pvp', size: '3.1', when: '27 Dec' },
        { id: 4, name: 'Bedwars', folder: 'mini', size: '2.2', when: '26 Dec' },
        { id: 5, name: 'Cinematics', folder: 'visuals', size: '4.0', when: '24 Dec' },
        { id: 6, name: 'No extras', folder: '—', size: '0.8', when: '19 Dec' },
      ];
    }
    return D.configs;
  };
  const snapshot = () => JSON.parse(JSON.stringify({ on: Core.S.on, val: Core.S.val, bind: Core.S.bind }));
  const restore = (snap) => { Object.assign(Core.S.on, snap.on); Object.assign(Core.S.val, snap.val); Object.assign(Core.S.bind, snap.bind); };

  P.pagesModal = (host, start = 'themes') => {
    const TABS = [['iface', 'Interface'], ['themes', 'Themes'], ['ambience', 'Ambience'], ['configs', 'Configs'], ['accounts', 'Accounts'], ['keys', 'Keys']];
    let page = start;
    const tabs = h('div', { class: 'pm-tabs', role: 'tablist' });
    const body = h('div', { class: 'pm-body scroll' });
    const paint = () => {
      tabs.replaceChildren(...TABS.map(([id, label]) => {
        const b = h('button', { type: 'button', role: 'tab', class: 'chip' + (id === page ? ' on' : ''), text: label, 'aria-selected': String(id === page) });
        b.addEventListener('click', () => { page = id; paint(); });
        return b;
      }));
      body.replaceChildren(
        page === 'iface' ? ifaceBlock(host)
          : page === 'themes' ? themes(host)
            : page === 'ambience' ? ambienceBlock(host)
              : page === 'configs' ? configsBlock(host, paint)
                : page === 'accounts' ? accountsBlock(host, paint)
                  : keysBlock(host, paint));
    };
    paint();
    host.modal({ title: 'Settings', width: 540, body: h('div', { class: 'pm' }, tabs, body) });
  };

  function ifaceBlock(host) {
    const m = D.modules.find(x => x.name === 'Interface');
    if (!m) return h('div', { class: 'pm-hint', text: 'The Interface module is missing from the data.' });
    return h('div', { class: 'pm-block' },
      h('div', { class: 'pm-hint', text: 'Menu and HUD material. These settings are always on and never show up in a folder.' }),
      P.meters(m, { host, onChange: () => { host.reload && host.reload(); } }));
  }

  function themes(host) {
    const grid = h('div', { class: 'th-grid' });
    const paint = () => {
      grid.replaceChildren(...D.themes.map((t, i) => {
        const on = t.name === host.getTheme();
        const card = h('button', { type: 'button', class: 'th' + (on ? ' on' : ''), title: t.name, 'aria-pressed': String(on) },
          h('span', { class: 'th-prev', style: { background: t.bg } },
            h('i', { style: { background: t.text, width: '54%', top: '8px' } }),
            h('i', { style: { background: t.a2, width: '34%', top: '17px' } }),
            h('i', { style: { background: t.a1, width: '16px', height: '10px', top: 'auto', bottom: '8px', borderRadius: '3px' } })),
          h('span', { class: 'th-name ellipsis', text: t.name }));
        card.addEventListener('click', () => { host.setTheme(i); paint(); host.notify('Theme: ' + t.name); });
        return card;
      }));
    };
    paint();
    return grid;
  }

  // The Ambience module is tuned on its own page: a master switch and one collapsible block per layer.
  function ambienceBlock(host) {
    const amb = D.modules.find(x => x.cls === 'Ambience');
    const layers = D.ambience || [];
    if (!amb || !layers.length) return h('div', { class: 'pm-hint', text: 'The Ambience layers are missing from the data.' });
    const open = new Set();
    const wrap = h('div', { class: 'pm-block' });
    const paint = () => {
      const on = Core.isOn(amb);
      const hero = h('div', { class: 'amb-hero' + (on ? ' on' : '') },
        h('span', { class: 'amb-ic', html: '<svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><circle cx="12" cy="12" r="9"/><path d="M3.2 9.5h17.6M3.2 14.5h17.6"/><path d="M12 3c-2.6 3-2.6 15 0 18M12 3c2.6 3 2.6 15 0 18"/></svg>' }),
        h('span', { class: 'amb-hero-main' },
          h('b', { text: 'World ambience' }),
          h('span', { class: 'amb-hero-sub', text: amb.desc })),
        W.switchEl(on, (v) => { Core.toggle(amb, host, v); paint(); }));
      const rows = layers.map(layer => {
        const sw = layer.switch ? layer.settings.find(s => s.n === layer.switch) : null;
        const layerOn = sw ? !!Core.get(amb, sw) : on;
        const expanded = open.has(layer.key);
        const hasBlock = layer.settings.length > 0;
        const head = h('div', { class: 'amb-row' + (layerOn ? ' on' : '') + (hasBlock ? '' : ' is-leaf') },
          h('span', { class: 'amb-name ellipsis', text: layer.title }),
          hasBlock ? h('span', { class: 'amb-count', text: String(layer.settings.length) }) : '',
          W.switchEl(layerOn, (v) => {
            if (sw) { Core.set(amb, sw, v); paint(); }
            else { Core.toggle(amb, host, v); paint(); }
          }, 'sm'),
          hasBlock ? h('span', { class: 'amb-chev' + (expanded ? ' on' : ''), text: '⌄' }) : '');
        if (hasBlock) {
          head.addEventListener('click', (e) => {
            if (e.target.closest('.sw')) return;
            if (open.has(layer.key)) open.delete(layer.key); else open.add(layer.key);
            paint();
          });
        }
        const block = hasBlock
          ? h('div', { class: 'amb-block' + (expanded ? ' on' : '') },
            h('div', { class: 'amb-block-in' }, P.meters({ name: amb.name, settings: layer.settings }, { host, onChange: () => {} })))
          : '';
        return h('div', { class: 'amb-layer' }, head, block);
      });
      wrap.replaceChildren(hero, ...rows);
    };
    paint();
    return wrap;
  }

  function configsBlock(host, refresh) {
    const list = h('div', { class: 'rows' });
    const paint = () => {
      list.replaceChildren(...configs().map(c => {
        const row = h('div', { class: 'row', tabindex: '0' },
          h('span', { class: 'row-main' }, h('b', { class: 'ellipsis', text: c.name }), h('span', { class: 'row-sub', text: c.folder + ' · ' + c.size + ' KB · ' + c.when })),
          h('button', { type: 'button', class: 'btn sm', text: 'Load', onClick: (e) => { e.stopPropagation(); if (c.snap) restore(JSON.parse(JSON.stringify(c.snap))); host.reload && host.reload(); host.notify('Config loaded: ' + c.name); } }),
          h('button', { type: 'button', class: 'icon-btn', title: 'Actions', text: '⋯', onClick: (e) => {
            e.stopPropagation();
            const r = host.gui.getBoundingClientRect(); const k = window.Core.scale || 1;
            host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
              { label: 'Save here', action: () => { c.snap = snapshot(); c.when = 'just now'; paint(); host.notify('Config saved: ' + c.name); } },
              { label: 'Duplicate', action: () => { const copy = Object.assign({}, c, { id: ++cfgSeq.v, name: c.name + ' (copy)', when: 'just now' }); configs().splice(configs().indexOf(c) + 1, 0, copy); paint(); } },
              '-',
              { label: 'Delete', danger: true, action: () => { const l = configs(); l.splice(l.indexOf(c), 1); paint(); host.notify('Config deleted: ' + c.name); } },
            ]);
          } }));
        row.addEventListener('click', () => { if (c.snap) restore(JSON.parse(JSON.stringify(c.snap))); host.reload && host.reload(); host.notify('Config loaded: ' + c.name); });
        return row;
      }));
    };
    paint();
    const name = h('input', { class: 'field', placeholder: 'Config name', 'aria-label': 'Config name' });
    const folder = h('select', { class: 'field' });
    ['pvp', 'mini', 'visuals', '—'].forEach(f => folder.append(h('option', { value: f, text: f === '—' ? 'no folder' : f })));
    const add = h('button', { type: 'button', class: 'btn on', text: 'Create', onClick: () => {
      const c = { id: ++cfgSeq.v, name: name.value.trim() || 'New config', folder: folder.value, size: '0.4', when: 'just now', snap: snapshot() };
      configs().unshift(c); name.value = ''; paint(); host.notify('Config created: ' + c.name);
    } });
    const newRow = h('div', { class: 'pm-new' }, name, folder, add);
    return h('div', { class: 'pm-block' }, h('div', { class: 'pm-hint', text: 'A config stores the enabled modules, every value and every bind.' }), newRow, list);
  }

  function accountsBlock(host, refresh) {
    if (!D.accounts) {
      D.accounts = [
        { id: 1, name: 'zombie_main', kind: 'Microsoft', when: 'now' },
        { id: 2, name: 'DeadInside_', kind: 'Microsoft', when: 'yesterday' },
        { id: 3, name: 'KartoshkaPvP', kind: 'Offline', when: '27 Dec' },
        { id: 4, name: 'milkdrop', kind: 'Microsoft', when: '19 Dec' },
      ];
    }
    if (!D.activeAccount) D.activeAccount = 'zombie_main';
    const seq = { v: 10 };
    const list = h('div', { class: 'rows' });
    const paint = () => list.replaceChildren(...D.accounts.map(a => {
      const on = D.activeAccount === a.name;
      return h('div', { class: 'row' + (on ? ' is-on' : ''), tabindex: '0', onClick: () => { D.activeAccount = a.name; paint(); host.notify('Account: ' + a.name); } },
        h('span', { class: 'row-main' }, h('b', { class: 'ellipsis', text: a.name }), h('span', { class: 'row-sub', text: a.kind + ' · ' + a.when })),
        on ? h('span', { class: 'tag', text: 'active' }) : '',
        h('button', { type: 'button', class: 'icon-btn', title: 'Delete', text: '×', onClick: (e) => { e.stopPropagation(); D.accounts.splice(D.accounts.indexOf(a), 1); paint(); } }));
    }));
    paint();
    const nick = h('input', { class: 'field', placeholder: 'Nickname', 'aria-label': 'Nickname' });
    const kind = h('select', { class: 'field' });
    ['Microsoft', 'Offline'].forEach(k => kind.append(h('option', { value: k, text: k })));
    const add = h('button', { type: 'button', class: 'btn on', text: 'Add', onClick: () => {
      const a = { id: ++seq.v, name: nick.value.trim() || 'New account', kind: kind.value, when: 'just now' };
      D.accounts.unshift(a); nick.value = ''; paint(); host.notify('Account added: ' + a.name);
    } });
    return h('div', { class: 'pm-block' }, h('div', { class: 'pm-new' }, nick, kind, add), list);
  }

  function keysBlock(host, refresh) {
    const list = h('div', { class: 'rows' });
    const paint = () => {
      const bound = D.modules.filter(m => Core.bind(m));
      if (!bound.length) { list.replaceChildren(h('div', { class: 'pm-hint', text: 'No binds yet — assign a mouse button from the module menu.' })); return; }
      list.replaceChildren(...bound.map(m => {
        const row = h('div', { class: 'row', tabindex: '0' },
          h('span', { class: 'row-main' }, h('b', { class: 'ellipsis', text: m.name }), h('span', { class: 'row-sub', text: D.cats[m.cat] })),
          W.keycap(Core.bindName(Core.bind(m))));
        row.addEventListener('click', () => Core.captureBind(m, host, () => { paint(); host.reload && host.reload(); }));
        return row;
      }));
    };
    paint();
    return h('div', { class: 'pm-block' }, h('div', { class: 'pm-hint', text: 'Only a mouse button can be bound, the middle one by default. Click a row to rebind it.' }), list);
  }
})();
