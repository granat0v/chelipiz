/* Folders — the ClickGUI window with category tabs and module cards; the settings of a module
   pop up next to the window, on the side of the card, and scroll inside themselves. */
window.LAYOUTS.push({
  id: 'folders', letter: 'A', title: 'Папки',
  about: 'Окно ClickGUI: язычки-папки категорий, карточки модулей в три колонки. Настройки модуля всплывают рядом с окном.',
  parts: [['E', 'screen 960×540'], ['W', 'ClickGUI window'], ['P', 'floating settings panel']],
  meta: '1–5 — folder<br>click a card — settings · double click — toggle<br>RMB — module menu · / — search · Esc — close the panel',
  mount(host) {
    const { h, W } = window.Core;
    const Core = window.Core;
    const P = window.P;
    const D = window.ZOMBIE_DATA;

    // a wide window (three columns) and the settings panel next to it: while the panel is
    // open the window gives it room and slides to the opposite side
    const WIN_W = 660, WIN_H = 504, WIN_TOP = 18;
    const WIN_CENTER = 150, WIN_LEFT_POP = 260, WIN_RIGHT_POP = 8;
    const POP_W = 244, POP_LEFT = 8, POP_RIGHT = 960 - 8 - POP_W, SCREEN_H = 540;
    const SCREEN_W = 960;

    // Interface lives in the gear, so it is not part of any folder
    const inFolder = (m) => m.name !== 'Interface';

    const state = { cat: 'VISUALS', q: '' };
    let pop = null;
    let openName = Core.open();

    const root = h('div', { class: 'fld' });
    const win = h('div', { class: 'fld-win' });

    const SV = (d, extra) => '<svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">' + d + (extra || '') + '</svg>';
    const ICON = {
      COMBAT: SV('<path d="M4 4l12 12"/><path d="M20 4L8 16"/><path d="M4.5 15.5l4 4"/><path d="M19.5 15.5l-4 4"/>'),
      MOVEMENT: SV('<path d="M5 6l6 6-6 6"/><path d="M13 6l6 6-6 6"/>'),
      VISUALS: SV('<path d="M2.2 12s3.6-6.5 9.8-6.5S21.8 12 21.8 12s-3.6 6.5-9.8 6.5S2.2 12 2.2 12z"/><circle cx="12" cy="12" r="2.9"/>'),
      PLAYER: SV('<circle cx="12" cy="8" r="3.6"/><path d="M4.6 20c.9-3.6 4-5.6 7.4-5.6s6.5 2 7.4 5.6"/>'),
      CLIENT: SV('<path d="M12 3l8 4.5v9L12 21l-8-4.5v-9L12 3z"/><path d="M4 7.5l8 4.5 8-4.5"/><path d="M12 12v9"/>'),
      SEARCH: SV('<circle cx="10.8" cy="10.8" r="6.4"/><path d="M15.6 15.6L20 20"/>'),
    };
    const input = h('input', { type: 'search', placeholder: 'Поиск...', 'aria-label': 'Поиск', autocomplete: 'off', spellcheck: 'false' });
    const search = h('label', { class: 'field fld-search' },
      h('span', { class: 'fld-search-ic', html: ICON.SEARCH }), input);
    const gear = h('button', {
      class: 'icon-btn fld-gear', type: 'button', title: 'Настройки', 'aria-label': 'Настройки',
      html: '<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><circle cx="12" cy="12" r="3.1"/><path d="M19.4 15a1.7 1.7 0 0 0 .34 1.87l.06.06a2 2 0 1 1-2.83 2.83l-.06-.06a1.7 1.7 0 0 0-1.87-.34 1.7 1.7 0 0 0-1 1.56V21a2 2 0 1 1-4 0v-.1a1.7 1.7 0 0 0-1.11-1.56 1.7 1.7 0 0 0-1.87.34l-.06.06a2 2 0 1 1-2.83-2.83l.06-.06a1.7 1.7 0 0 0 .34-1.87 1.7 1.7 0 0 0-1.56-1H3a2 2 0 1 1 0-4h.1A1.7 1.7 0 0 0 4.66 8.9a1.7 1.7 0 0 0-.34-1.87l-.06-.06a2 2 0 1 1 2.83-2.83l.06.06a1.7 1.7 0 0 0 1.87.34h.08A1.7 1.7 0 0 0 10.66 3V3a2 2 0 1 1 4 0v.1a1.7 1.7 0 0 0 1 1.56 1.7 1.7 0 0 0 1.87-.34l.06-.06a2 2 0 1 1 2.83 2.83l-.06.06a1.7 1.7 0 0 0-.34 1.87v.08a1.7 1.7 0 0 0 1.56 1H21a2 2 0 1 1 0 4h-.1a1.7 1.7 0 0 0-1.5 1z"/></svg>',
    });
    const top = h('div', { class: 'fld-top' },
      h('span', { class: 'fld-mark', 'aria-hidden': 'true' }),
      h('b', { class: 'fld-brand', text: 'Zombie' }),
      search, gear);

    const tabsRow = h('div', { class: 'fld-tabs', role: 'tablist', 'aria-label': 'Категории' });
    const tools = h('div', { class: 'fld-tools' });
    const grid = h('div', { class: 'scroll fld-grid' });
    win.append(top, tabsRow, tools, grid);
    root.append(win);
    host.gui.append(root);

    // ---------------------------------------------------------------- data
    const folderMods = (c) => D.modules.filter(m => m.cat === c && inFolder(m) && Core.visible(m));
    const hit = (m, q) => !q
      || m.name.toLowerCase().includes(q)
      || m.desc.toLowerCase().includes(q)
      || m.settings.some(s => s.n.toLowerCase().includes(q));
    function listed() {
      const q = state.q.trim().toLowerCase();
      return folderMods(state.cat).filter(m => hit(m, q));
    }
    const modByName = (name) => D.modules.find(m => m.name === name) || null;

    // ---------------------------------------------------------------- tabs
    function paintTabs() {
      tabsRow.replaceChildren();
      D.catOrder.forEach((c, i) => {
        const mods = D.modules.filter(m => m.cat === c && inFolder(m));
        const on = mods.filter(m => Core.isOn(m)).length;
        const active = state.cat === c;
        const tab = h('button', {
          class: 'fld-tab' + (active ? ' on' : '') + (on ? ' live' : ''), type: 'button', role: 'tab',
          'aria-selected': String(active), title: D.cats[c] + ' — key ' + (i + 1),
        },
          h('span', { class: 'fld-tab-ic', html: ICON[c] || '' }),
          h('span', { class: 'fld-tab-name ellipsis', text: D.cats[c] }));
        tab.addEventListener('click', () => selectCat(c));
        tab.addEventListener('contextmenu', (e) => {
          e.preventDefault();
          const r = host.gui.getBoundingClientRect(); const k = Core.scale || 1;
          host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
            { label: 'Включить всю папку', action: () => { mods.forEach(m => Core.toggle(m, host, true)); refresh(); host.notify('Папка «' + D.cats[c] + '» включена'); } },
            { label: 'Выключить всю папку', disabled: !on, action: () => { mods.forEach(m => Core.toggle(m, host, false)); refresh(); host.notify('Папка «' + D.cats[c] + '» выключена'); } },
          ]);
        });
        tabsRow.append(tab);
      });
    }

    function selectCat(c) {
      state.cat = c;
      closePop();
      grid.scrollTop = 0;
      paint();
    }

    // ---------------------------------------------------------------- the strip under the tabs
    function paintTools() {
      const q = state.q.trim();
      tools.classList.toggle('on', !!q);
      tools.replaceChildren(...(q ? [
        h('span', { class: 'fld-meta', text: 'найдено ' + listed().length }),
        h('button', { class: 'link', type: 'button', text: 'сбросить поиск', onClick: () => { input.value = ''; state.q = ''; paint(); } }),
      ] : []));
    }

    // ---------------------------------------------------------------- the card grid
    function paintGrid() {
      const q = state.q.trim().toLowerCase();
      const mods = listed();
      const cards = h('div', { class: 'fld-cards' });
      mods.forEach(m => {
        const on = Core.isOn(m);
        const bind = Core.bind(m);
        const settingHit = q && !(m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q))
          ? m.settings.find(s => s.n.toLowerCase().includes(q)) : null;
        const card = h('div', {
          class: 'fld-card' + (on ? ' is-on' : '') + (openName === m.name ? ' is-open' : ''), tabindex: '-1', 'data-mod': m.name,
        },
          h('div', { class: 'fld-card-top' },
            h('span', { class: 'fld-card-name ellipsis', text: m.name }),
            W.switchEl(on, (v) => { Core.toggle(m, host, v); refresh(); syncPopSwitch(); }, 'sm')),
          h('span', { class: 'fld-card-desc', text: m.desc }),
          h('div', { class: 'fld-card-foot' },
            h('span', { class: 'fld-card-meta' + (settingHit ? ' is-hit' : ''), text: settingHit ? settingHit.n : '' }),
            bind ? W.keycap(Core.bindName(bind)) : ''));
        card.addEventListener('click', (e) => {
          if (e.target.closest('.sw')) return;
          togglePop(m);
        });
        card.addEventListener('dblclick', (e) => { if (e.target.closest('.sw')) return; Core.toggle(m, host); refresh(); syncPopSwitch(); });
        card.addEventListener('contextmenu', (e) => { e.preventDefault(); P.moduleMenu(host, m, e, () => { refresh(); syncPopSwitch(); placePop(); }); });
        cards.append(card);
      });
      grid.replaceChildren();
      grid.append(cards);
      if (!mods.length) {
        grid.append(h('div', { class: 'fld-empty' },
          h('b', { text: q ? 'Ничего не нашлось' : 'В папке пусто' }),
          h('span', { text: q ? 'Проверьте запрос — или сбросьте его.' : 'Модули этой категории скрыты: верните их из меню модуля.' })));
      }
      placePop();
    }

    // ---------------------------------------------------------------- the floating settings panel
    function togglePop(m) {
      if (openName === m.name) { closePop(); return; }
      openName = m.name;
      Core.setOpen(openName);
      paintGrid();
      buildPop();
    }

    function buildPop() {
      if (pop) { pop.remove(); pop = null; }
      const m = modByName(openName);
      if (!m) return;
      const head = h('div', { class: 'fld-pop-head' },
        h('div', { class: 'fld-pop-top' },
          h('b', { class: 'fld-pop-name ellipsis', text: m.name }),
          W.switchEl(Core.isOn(m), (v) => { Core.toggle(m, host, v); refresh(); }, 'sm'),
          h('button', { class: 'icon-btn fld-pop-x', type: 'button', 'aria-label': 'Закрыть', title: 'Закрыть · Esc', text: '×', onClick: () => closePop() })),
        h('div', { class: 'fld-pop-acts' },
          h('button', { class: 'link', type: 'button', text: Core.bind(m) ? Core.bindName(Core.bind(m)) : 'назначить бинд', onClick: () => Core.captureBind(m, host, () => { buildPop(); paintGrid(); }) }),
          h('button', { class: 'link', type: 'button', text: 'сбросить', onClick: () => { Core.resetModule(m); buildPop(); host.notify(m.name + ': настройки сброшены'); } })));
      const body = h('div', { class: 'scroll fld-pop-body' }, P.meters(m, { host, onChange: () => {} }));
      pop = h('aside', { class: 'fld-pop', role: 'dialog', 'aria-label': m.name + ' — settings' }, head, body);
      root.append(pop);
      // the panel is placed right after paint: its height depends on the number of settings
      pop.style.top = '12px';
      pop.dataset.side = '';
      placePop();
      pop.classList.add('in');
    }

    function placePop() {
      if (!pop) return;
      const m = modByName(openName);
      const card = m ? grid.querySelector('.fld-card[data-mod="' + m.name + '"]') : null;
      const scr = host.gui.getBoundingClientRect();
      const k = Core.scale || 1;
      let side = 'right';
      let cardTop = WIN_TOP + 84;
      if (card) {
        const cr = card.getBoundingClientRect();
        const gr = grid.getBoundingClientRect();
        const visLeft = Math.max(cr.left, gr.left), visRight = Math.min(cr.right, gr.right);
        const cx = ((visLeft + visRight) / 2 - scr.left) / k;
        side = cx <= SCREEN_W / 2 ? 'left' : 'right';
        // a card scrolled past the edge of the grid drags the panel to that edge
        const top = Math.max(gr.top, Math.min(cr.top, gr.bottom - cr.height));
        cardTop = (top - scr.top) / k;
      }
      const hgt = Math.min(pop.offsetHeight || 220, SCREEN_H - 24);
      const top = Math.max(12, Math.min(cardTop, SCREEN_H - hgt - 12));
      pop.dataset.side = side;
      pop.style.top = top + 'px';
      pop.style.left = (side === 'left' ? POP_LEFT : POP_RIGHT) + 'px';
      root.dataset.pop = side;
    }

    function closePop(keepState) {
      if (pop) { pop.remove(); pop = null; }
      delete root.dataset.pop;
      if (!keepState) { openName = ''; Core.setOpen(''); }
      grid.querySelectorAll('.fld-card.is-open').forEach(c => c.classList.remove('is-open'));
    }

    function syncPopSwitch() {
      if (!pop) return;
      const m = modByName(openName);
      if (!m) return;
      const sw = pop.querySelector('.fld-pop-top .sw');
      if (!sw) return;
      const on = Core.isOn(m);
      sw.classList.toggle('on', on);
      sw.setAttribute('aria-checked', String(on));
    }

    // ---------------------------------------------------------------- refreshes
    function refresh() {
      const keep = grid.scrollTop;
      paintTabs(); paintTools(); paintGrid();
      grid.scrollTop = keep;
    }
    function paint() {
      // the panel stays only while its module is visible in the current folder and matches the query
      if (openName && !listed().some(m => m.name === openName)) closePop();
      paintTabs(); paintTools(); paintGrid();
      if (openName) buildPop();
    }

    // ---------------------------------------------------------------- search
    input.addEventListener('input', () => {
      state.q = input.value;
      const low = state.q.trim().toLowerCase();
      if (low) {
        const here = folderMods(state.cat).filter(m => hit(m, low));
        if (!here.length) {
          const other = D.catOrder.find(c => folderMods(c).some(m => hit(m, low)));
          if (other) { state.cat = other; grid.scrollTop = 0; closePop(); }
        }
      }
      paint();
    });
    input.addEventListener('keydown', (e) => {
      e.stopPropagation();
      if (e.key === 'Escape') { input.value = ''; state.q = ''; paint(); }
      if (e.key === 'Enter') { const first = listed()[0]; if (first) togglePop(first); }
    });
    host.focusSearch = () => { input.focus(); input.select(); };
    search.addEventListener('click', (e) => { if (e.target === search) input.focus(); });

    // ---------------------------------------------------------------- keyboard
    let cursor = '';
    function moveSel(dx, dy) {
      const mods = listed();
      if (!mods.length) return;
      const cols = 2;
      let i = mods.findIndex(m => m.name === (cursor || openName));
      if (i < 0) i = 0;
      let next = i;
      if (dx) next = i + dx;
      if (dy) {
        const r = Math.floor(i / cols), c = i % cols;
        const nr = r + dy;
        next = nr < 0 ? c : Math.min(mods.length - 1, nr * cols + c);
      }
      next = Math.max(0, Math.min(mods.length - 1, next));
      const m = mods[next];
      cursor = m.name;
      grid.querySelectorAll('.fld-card.is-cursor').forEach(c => c.classList.remove('is-cursor'));
      const el = grid.querySelector('.fld-card[data-mod="' + m.name + '"]');
      if (el) { el.classList.add('is-cursor'); if (el.scrollIntoView) el.scrollIntoView({ block: 'nearest' }); }
      if (openName) togglePopTo(m);
    }
    function togglePopTo(m) {
      if (openName === m.name) return;
      openName = m.name;
      Core.setOpen(openName);
      paintGrid();
      buildPop();
    }

    const onKey = (e) => {
      if (e.ctrlKey || e.metaKey || e.altKey) return;
      if (host.gui.querySelector('.gui-modal-scrim, .gui-menu')) return;
      const tag = (e.target && e.target.tagName) || '';
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
      const n = Number(e.key);
      if (n >= 1 && n <= D.catOrder.length) { e.preventDefault(); selectCat(D.catOrder[n - 1]); return; }
      if (e.key === '/') { e.preventDefault(); host.focusSearch(); return; }
      if (e.key === 'Escape') { if (pop) { e.preventDefault(); closePop(); } return; }
      if (e.key === 'ArrowRight') { e.preventDefault(); moveSel(1, 0); return; }
      if (e.key === 'ArrowLeft') { e.preventDefault(); moveSel(-1, 0); return; }
      if (e.key === 'ArrowDown') { e.preventDefault(); moveSel(0, 1); return; }
      if (e.key === 'ArrowUp') { e.preventDefault(); moveSel(0, -1); return; }
      if (e.key === 'Enter' || e.key === ' ') {
        const mods = listed();
        const m = modByName(openName) || mods.find(x => x.name === cursor) || mods[0];
        if (m) { e.preventDefault(); Core.toggle(m, host); refresh(); syncPopSwitch(); }
      }
    };
    document.addEventListener('keydown', onKey);

    let wheelAt = 0;
    tabsRow.addEventListener('wheel', (e) => {
      if (Math.abs(e.deltaY) < 1) return;
      e.preventDefault();
      if (Date.now() - wheelAt < 160) return;
      wheelAt = Date.now();
      const i = D.catOrder.indexOf(state.cat);
      selectCat(D.catOrder[(i + (e.deltaY > 0 ? 1 : -1) + D.catOrder.length) % D.catOrder.length]);
    }, { passive: false });

    // a click outside the cards and the panel closes the panel
    grid.addEventListener('mousedown', (e) => { if (pop && !e.target.closest('.fld-card')) closePop(); });

    gear.addEventListener('click', () => P.pagesModal(host, 'themes'));

    // ---------------------------------------------------------------- start-up
    // if the panel is still open from the previous run — show its folder
    const openMod = modByName(openName);
    if (openMod && inFolder(openMod)) { state.cat = openMod.cat; }
    paint();
    if (openMod && inFolder(openMod)) {
      const el = grid.querySelector('.fld-card[data-mod="' + openMod.name + '"]');
      if (el && el.scrollIntoView) el.scrollIntoView({ block: 'center' });
      placePop();
    }

    host.reload = () => { openName = Core.open(); paint(); };
    return () => { document.removeEventListener('keydown', onKey); };
  },
});
