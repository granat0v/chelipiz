/* I · Плитка — мозаика плиток по категориям: плитка раскрывается прямо в потоке и показывает настройки,
   соседние плитки перестраиваются вокруг. Interaction: expand-in-place accordion, no separate settings pane. */
window.LAYOUTS.push({
  id: 'i-tiles', letter: 'I', title: 'Плитка',
  about: 'Мозаика: каждая категория — ряд плиток разной ширины. Клик по плитке раскрывает её прямо в потоке с настройками, остальные плитки сами перестраиваются вокруг.',
  parts: [['E', 'экран 960×540'], ['C', 'плитки-модули'], ['F', 'раскрытие в потоке'], ['F', 'настройки внутри плитки'], ['D', 'шапка-строка состояния']],
  meta: 'клик по плитке — раскрыть/свернуть<br>переключатель на плитке — включить<br>стрелки ← → — соседняя плитка',
  mount(host) {
    const { h, W, D, iconEl, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const state = { open: 'ESP', query: '', cat: null };
    host.focusSearch = () => searchInput.focus();

    const scrim = h('div', { class: 'scrim' });
    host.gui.append(scrim);

    const win = h('div', { style: {
      position: 'absolute', left: '14px', top: '14px', width: '932px', height: '512px', display: 'flex', flexDirection: 'column',
      background: 'var(--panel)', border: '1px solid var(--line-strong)', borderRadius: '8px', overflow: 'hidden',
      boxShadow: '0 30px 80px -30px var(--shadow)', zIndex: '5',
    } });

    // header
    const searchWrap = h('div', { class: 'field', style: { width: '210px', height: '28px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Поиск по плитке', 'aria-label': 'Поиск' }));
    const searchInput = searchWrap.querySelector('input');
    searchInput.addEventListener('input', () => { state.query = searchInput.value; paint(); });
    searchInput.addEventListener('keydown', e => { if (e.key === 'Escape') { searchInput.value = ''; state.query = ''; paint(); } e.stopPropagation(); });
    const stateEl = h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--faint)' } });
    const head = h('div', { style: { display: 'flex', alignItems: 'center', gap: '12px', height: '46px', flex: '0 0 auto', padding: '0 14px', borderBottom: '1px solid var(--line)' } },
      h('span', { class: 'ic lg', style: { background: 'var(--accent)' } }),
      h('b', { style: { fontSize: '14px', fontWeight: '500' }, text: 'Модули плиткой' }),
      stateEl, h('div', { style: { flex: '1' } }), searchWrap,
      h('span', { class: 'key', text: 'RShift' }));

    const scroll = h('div', { class: 'scroll', style: { flex: '1', overflowY: 'auto', padding: '12px 14px 16px', minHeight: '0' } });
    const foot = h('div', { style: { height: '30px', flex: '0 0 auto', display: 'flex', alignItems: 'center', gap: '14px', padding: '0 14px', borderTop: '1px solid var(--line)', color: 'var(--faint)', font: '400 10px/1 "Plex Mono", monospace' } });
    foot.append(h('span', { text: 'клик — раскрыть плитку' }), h('span', { text: 'переключатель — включить' }), h('span', { style: { marginLeft: 'auto' }, text: 'ПКМ — бинд' }));

    win.append(head, scroll, foot);
    host.gui.append(win);

    function tileWidth(m, inCat, catSize) {
      if (catSize <= 1) return 6;
      if (catSize === 2) return 3;
      if (catSize === 3) return 2;
      // wider tiles for the first ones so rows tend to fill the 6-column rhythm
      return inCat % 4 === 0 ? 3 : inCat % 4 === 3 ? 3 : 2;
    }

    function tile(m, inCat, catSize) {
      const on = isOn(m);
      const open = state.open === m.name;
      const span = open ? 6 : tileWidth(m, inCat, catSize);
      const el = h('div', { class: 'tile' + (open ? ' open' : ''), style: {
        gridColumn: 'span ' + span, display: 'flex', flexDirection: 'column', minHeight: '0',
        background: open ? 'var(--panel-2)' : 'var(--well)', border: '1px solid ' + (open ? 'var(--line-strong)' : 'var(--line)'),
        borderRadius: '7px', overflow: 'hidden', transition: 'border-color .14s, background .14s',
      } });
      const top = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: '40px', padding: '0 10px 0 12px', cursor: 'pointer', flex: '0 0 auto' } });
      top.append(
        h('span', { class: 'ic', style: { color: on ? 'var(--accent)' : 'var(--faint)' } }),
        h('span', { class: 'ellipsis', style: { flex: '1', fontWeight: '500', fontSize: '12px', color: on ? 'var(--text)' : 'var(--dim)' }, text: m.name }),
        getBind(m) ? W.keycap(getBind(m)) : '',
        W.switchEl(on, (v) => { toggle(m, host, v); paint(); }),
      );
      top.addEventListener('click', (e) => {
        if (e.target.closest('.sw')) return;
        state.open = state.open === m.name ? null : m.name;
        paint();
      });
      top.addEventListener('contextmenu', (e) => { e.preventDefault(); LW.moduleMenu(host, m, e, () => paint()); });
      el.append(top);
      if (open) {
        const bodyEl = h('div', { class: 'scroll', style: { maxHeight: '260px', overflowY: 'auto', padding: '2px 14px 14px', borderTop: '1px solid var(--line)' } });
        bodyEl.append(
          h('div', { style: { color: 'var(--dim)', fontSize: '11px', lineHeight: '1.5', padding: '10px 0 2px' }, text: m.desc }),
          m.settings.length ? W.settings(m, { modeChips: true, stacked: true, cols: 2, gap: 22 }) : LW.hint('У модуля нет отдельных настроек.'));
        el.append(bodyEl);
      }
      return el;
    }

    function paint() {
      const q = state.query.trim().toLowerCase();
      scroll.replaceChildren();
      D.catOrder.forEach(cat => {
        let mods = D.modules.filter(m => m.cat === cat && window.Core.showInList(m));
        if (q) mods = mods.filter(m => m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q));
        if (!mods.length) return;
        const sec = h('section', { style: { marginBottom: '14px' } });
        const catRow = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', padding: '0 2px 8px' } });
        catRow.append(h('span', { class: 'ic sm' }), h('b', { style: { fontWeight: '500', fontSize: '12px' }, text: D.cats[cat] }),
          h('span', { class: 'count', text: mods.length + ' / ' + D.modules.filter(m => m.cat === cat).length + ' вкл. ' + mods.filter(isOn).length }));
        const grid = h('div', { style: { display: 'grid', gridTemplateColumns: 'repeat(6, minmax(0, 1fr))', gap: '8px', alignItems: 'start' } });
        mods.forEach((m, i) => grid.append(tile(m, i, mods.length)));
        sec.append(catRow, grid);
        scroll.append(sec);
      });
      if (!scroll.children.length) scroll.append(h('div', { style: { padding: '24px 4px', color: 'var(--faint)', fontSize: '12px' }, text: 'По запросу «' + state.query + '» ничего нет.' }));
      const st = LW.stats();
      stateEl.textContent = st.on + ' / ' + st.total + ' включено' + (state.open ? ' · открыт ' + state.open : '');
    }

    host.onKey = (e) => {
      if (e.key !== 'ArrowRight' && e.key !== 'ArrowLeft') return;
      const flat = window.Core.filterSort(state.query, null, null).filter(m => window.Core.showInList(m));
      if (!flat.length) return;
      const i = flat.findIndex(m => m.name === state.open);
      const next = flat[(i + (e.key === 'ArrowRight' ? 1 : -1) + flat.length) % flat.length];
      state.open = next.name; paint(); e.preventDefault();
    };

    paint();
    host.reload = paint;
  },
});
