/* Columns — the live ClickGUI: six category columns on the dark backdrop, the settings sheet
   unfolding right under the module row (down near the top of a column, up near the bottom),
   the page rail in the settings modal and the burn-in sheet that covers every column on open. */
window.LAYOUTS.push({
  id: 'columns', letter: 'A', title: 'Колонки',
  about: 'Живой ClickGUI: вертикальные колонки по категориям, лист настроек под строкой модуля и шесть страниц в окне настроек.',
  parts: [['E', 'screen 960×540'], ['C', 'category columns'], ['S', 'settings sheet under the row'], ['M', 'settings modal with page pills']],
  meta: 'click a row — toggle + sheet<br>click ⌄ — open · RMB — module menu · RMB on a header — column menu<br>/ — search · digits 1–6 — pages in the modal · Esc — close',
  mount(host) {
    const { h, W } = window.Core;
    const Core = window.Core;
    const P = window.P;
    const D = window.ZOMBIE_DATA;

    const PANEL_W = 148, PANEL_GAP = 12, PANEL_TOP = 14, PANEL_HEAD = 26, PANEL_ROW = 20;
    const SEARCH_W = 112;
    const SCREEN_W = 960, SCREEN_H = 540;

    const COLUMNS = ['SEARCH', 'COMBAT', 'MOVEMENT', 'VISUALS', 'PLAYER', 'CLIENT'];
    const inFolder = (m) => m.name !== 'Interface';

    const state = { q: '', open: Core.open() || '', openDown: {}, scroll: {}, unfolded: new Set() };
    let burned = false;
    const root = h('div', { class: 'col' });
    const top = h('div', { class: 'col-top' });
    const searchInput = h('input', { type: 'search', placeholder: 'Поиск...', 'aria-label': 'Поиск', autocomplete: 'off', spellcheck: 'false' });
    const searchField = h('label', { class: 'col-search' }, searchInput);
    const gear = h('button', { class: 'icon-btn col-gear', type: 'button', title: 'Настройки', 'aria-label': 'Настройки', text: '⚙' });
    top.append(searchField, h('div', { class: 'col-brand' }, h('span', { class: 'col-mark', 'aria-hidden': 'true' }), h('b', { text: 'Zombie' })), gear);
    const cols = h('div', { class: 'col-cols' });
    root.append(top, cols);
    host.gui.append(root);

    // a column is a vertical panel: a header with the category name and the rows of modules
    const colOf = (key) => D.modules.filter(m => (key === 'SEARCH' ? false : m.cat === key) && inFolder(m) && Core.visible(m));

    function matches(m, q) {
      if (!q) return true;
      return m.name.toLowerCase().includes(q)
        || m.desc.toLowerCase().includes(q)
        || m.settings.some(s => s.n.toLowerCase().includes(q));
    }
    function searchHits(q) {
      if (!q) return [];
      return D.modules.filter(m => inFolder(m) && Core.visible(m) && matches(m, q));
    }

    function sheetSettings(m) {
      // Ambience is tuned on its own page: its sheet is empty, the row is only the switch
      return m.page ? [] : m.settings;
    }

    function build() {
      const q = state.q.trim().toLowerCase();
      const hits = searchHits(q);
      cols.replaceChildren();
      const keys = COLUMNS;
      keys.forEach((cat, ci) => {
        // short names on top, longer ones below; the search panel keeps the same order
        const byLen = (a, b) => a.name.length - b.name.length || a.name.localeCompare(b.name);
        const list = (cat === 'SEARCH' ? hits : colOf(cat).filter(m => matches(m, q))).slice().sort(byLen);
        // an empty category column keeps just its header while a search is on, like the client
        const emptyNow = cat !== 'SEARCH' && !list.length && !!q;
        const panel = h('section', {
          class: 'col-panel' + (cat === 'SEARCH' ? ' is-search' : '') + (emptyNow ? ' is-empty' : ''),
          'data-cat': cat,
        });
        // columns further from the middle drift a little more with the pointer
        panel.style.setProperty('--depth', String((ci / Math.max(1, keys.length - 1) - 0.5).toFixed(3)));
        // the burn-in on open: a theme sheet covers the column and is eaten away from one side;
        // it plays once per mount, not on every repaint of the list
        if (!burned) {
          panel.style.setProperty('--burn-delay', (ci * 0.06).toFixed(3) + 's');
          if (ci !== 0 && ci % 2 === 0) panel.classList.add('is-burning-rev');
          panel.classList.add('is-burning');
        }
        const head = h('div', { class: 'col-head' });
        const title = cat === 'SEARCH' ? 'Поиск' : D.cats[cat];
        if (cat === 'SEARCH') {
          head.append(h('span', { class: 'col-title', text: title }));
        } else {
          const all = colOf(cat);
          head.append(h('span', { class: 'col-title', text: title }));
          head.addEventListener('contextmenu', (e) => {
            const hidden = all.filter(m => Core.hidden(m)).length;
            if (!hidden) return;
            e.preventDefault();
            const r = host.gui.getBoundingClientRect(); const k = Core.scale || 1;
            host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
              { label: 'Показать скрытые', right: String(hidden), action: () => { all.forEach(m => Core.hide(m, false)); paint(); } },
            ]);
          });
        }
        panel.append(head);
        const rows = h('div', { class: 'col-rows' });
        if (!list.length) {
          rows.append(h('div', { class: 'col-empty', text: cat === 'SEARCH' ? (q ? 'Ничего не нашлось' : 'Введите запрос — поиск по всем колонкам') : 'Здесь пока нет модулей' }));
        }
        list.forEach((m) => {
          const on = Core.isOn(m);
          const opened = state.open === m.name;
          const bind = Core.bind(m);
          const arrow = h('button', { class: 'col-arrow' + (opened ? ' on' : ''), type: 'button', 'aria-label': opened ? 'Скрыть настройки' : 'Показать настройки', text: '⌄' });
          const row = h('div', { class: 'col-row' + (on ? ' is-on' : '') + (opened ? ' is-open' : ''), tabindex: '0', 'data-mod': m.name },
            bind ? h('span', { class: 'key sm', text: Core.bindName(bind) }) : '',
            h('span', { class: 'col-name ellipsis', text: m.name }),
            arrow);
          row.addEventListener('click', (e) => {
            if (e.target.closest('.col-arrow')) { toggleOpen(m); return; }
            Core.toggle(m, host);
            if (!Core.isOn(m)) closeSheet(m);
            else if (sheetSettings(m).length) openSheet(m);
            paint();
          });
          row.addEventListener('contextmenu', (e) => { e.preventDefault(); P.moduleMenu(host, m, e, () => paint()); });
          rows.append(row);
          const streaming = opened || state.unfolded.has(m.name);
          if (streaming && sheetSettings(m).length) rows.append(sheet(m, on, !opened));
        });
        panel.append(rows);
        cols.append(panel);
      });
    }

    function sheet(m, on, closing) {
      const block = h('div', { class: 'col-sheet' + (closing ? ' closing' : ''), 'data-mod': m.name });
      block.append(P.meters({ name: m.name, settings: sheetSettings(m) }, { host, onChange: () => {} }));
      return block;
    }

    function openSheet(m) {
      if (state.open === m.name) return;
      if (state.open) state.unfolded.add(state.open);
      state.unfolded.delete(m.name);
      state.open = m.name;
      Core.setOpen(state.open);
    }
    function closeSheet(m) {
      if (state.open !== m.name) return;
      if (m && sheetSettings(m).length && state.open) state.unfolded.add(state.open);
      state.open = '';
      Core.setOpen('');
    }
    function toggleOpen(m) {
      if (state.open === m.name) closeSheet(m); else openSheet(m);
      paint();
    }

    function paint() {
      build();
      if (!burned) {
        burned = true;
        // the classes stay until the sheet has burnt through, then they are dropped for good
        setTimeout(() => cols.querySelectorAll('.is-burning').forEach(el => {
          el.classList.remove('is-burning');
          el.classList.remove('is-burning-rev');
        }), 900);
      }
    }

    searchInput.addEventListener('input', () => { state.q = searchInput.value; paint(); });
    searchInput.addEventListener('keydown', (e) => { e.stopPropagation(); if (e.key === 'Escape') { searchInput.value = ''; state.q = ''; paint(); } });
    host.focusSearch = () => { searchInput.focus(); searchInput.select(); };
    gear.addEventListener('click', () => P.pagesModal(host, 'iface'));

    const onKey = (e) => {
      if (e.ctrlKey || e.metaKey || e.altKey) return;
      if (host.gui.querySelector('.gui-modal-scrim, .gui-menu')) return;
      const tag = (e.target && e.target.tagName) || '';
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
      if (e.key === '/') { e.preventDefault(); host.focusSearch(); return; }
    };
    document.addEventListener('keydown', onKey);

    paint();
    host.reload = () => { state.open = Core.open() || ''; paint(); };
    return () => { document.removeEventListener('keydown', onKey); };
  },
});
