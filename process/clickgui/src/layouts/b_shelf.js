/* B · Полка — полноэкранная витрина: слева узкая рейка категорий, в центре карточки модулей в 4 колонки,
   справа панель выбранного модуля с настройками. Interaction: click card = select, switch = toggle. */
window.LAYOUTS.push({
  id: 'b-shelf', letter: 'B', title: 'Полка',
  about: 'Полный экран: рейка категорий слева, карточки модулей в четыре колонки, справа — выбранный модуль с настройками. Клик по карточке выбирает, переключатель включает.',
  parts: [['E', 'во весь экран 960×540'], ['C', 'рейка категорий'], ['F', 'карточки в 4 колонки'], ['F', 'панель модуля'], ['D', 'шапка с поиском']],
  meta: 'клик по карточке — выбрать<br>переключатель — включить<br>двойной клик — включить',
  mount(host) {
    const { h, W, D, iconEl, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const state = { cat: 'ALL', query: '', selected: D.modules.find(m => m.name === 'ESP') || D.modules[0] };
    host.focusSearch = () => searchInput.focus();

    const root = h('div', { style: { position: 'absolute', inset: '0', display: 'flex', flexDirection: 'row', background: 'var(--bg)', zIndex: '5' } });

    // ---------- rail
    const rail = h('div', { style: { width: '56px', flex: '0 0 auto', borderRight: '1px solid var(--line)', display: 'flex', flexDirection: 'column', alignItems: 'center', gap: '4px', padding: '10px 0' } });
    rail.append(h('span', { class: 'ic lg', style: { background: 'var(--accent)', marginBottom: '10px' } }));
    const railBtns = [];
    const CAT_ICONS = { COMBAT: 'SWORD', MOVEMENT: 'RUN', VISUALS: 'EYE', PLAYER: 'USER', CLIENT: 'SETTINGS' };
    [['ALL', 'GRID', 'Все модули']].concat(D.catOrder.map(c => [c, CAT_ICONS[c] || 'LAYERS', D.cats[c]])).forEach(([id, icon, title]) => {
      const b = h('button', { type: 'button', title, 'aria-label': title, style: {
        position: 'relative', width: '36px', height: '36px', border: '0', borderRadius: '6px', background: 'transparent', cursor: 'pointer',
        display: 'flex', alignItems: 'center', justifyContent: 'center', color: 'var(--faint)', transition: 'background .14s, color .14s',
      } }, iconEl(icon, 16));
      b.dataset.id = id;
      b.addEventListener('click', () => { state.cat = id; paintRail(); paintGrid(); });
      railBtns.push(b); rail.append(b);
    });
    rail.append(h('div', { style: { flex: '1' } }), h('span', { class: 'mono', style: { fontSize: '9px', color: 'var(--faint)', writingMode: 'vertical-rl', transform: 'rotate(180deg)', letterSpacing: '.08em' }, text: 'ZH2.4' }));

    // ---------- top
    const top = h('div', { style: { height: '48px', flex: '0 0 auto', display: 'flex', alignItems: 'center', gap: '12px', padding: '0 14px', borderBottom: '1px solid var(--line)' } });
    const titleEl = h('b', { style: { fontSize: '16px', fontWeight: '500', letterSpacing: '.01em', whiteSpace: 'nowrap' } });
    const countEl = h('span', { class: 'count', style: { paddingTop: '3px' } });
    const searchWrap = h('div', { class: 'field', style: { width: '190px', marginLeft: 'auto', height: '28px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Поиск модуля', 'aria-label': 'Поиск' }));
    const searchInput = searchWrap.querySelector('input');
    searchInput.addEventListener('input', () => { state.query = searchInput.value; paintGrid(); });
    searchInput.addEventListener('keydown', e => { if (e.key === 'Escape') { searchInput.value = ''; state.query = ''; paintGrid(); } e.stopPropagation(); });
    const clientBtn = h('button', { class: 'btn ghost', type: 'button', title: 'Материал интерфейса', style: { height: '28px', gap: '6px' } }, iconEl('SETTINGS', 12), 'Интерфейс');
    clientBtn.addEventListener('click', () => { window.R.pagesModal(host, 'settings'); });
    const closeBtn = h('button', { class: 'btn ghost', type: 'button', 'aria-label': 'Закрыть', style: { width: '28px', height: '28px', padding: '0', color: 'var(--faint)' }, text: '×' });
    closeBtn.addEventListener('click', () => host.notify('RShift — открыть/закрыть ClickGUI'));
    top.append(titleEl, countEl, searchWrap, clientBtn, closeBtn);

    // ---------- centre grid
    const gridWrap = h('div', { class: 'scroll', style: { flex: '1', minWidth: '0', overflowY: 'auto', padding: '14px' } });
    const grid = h('div', { style: { display: 'grid', gridTemplateColumns: 'repeat(4, minmax(0, 1fr))', gap: '10px' } });
    gridWrap.append(grid);

    // ---------- detail
    const detail = h('div', { style: { width: '300px', flex: '0 0 auto', borderLeft: '1px solid var(--line)', display: 'flex', flexDirection: 'column', minHeight: '0' } });

    // ---------- footer
    const foot = h('div', { style: { height: '28px', flex: '0 0 auto', display: 'flex', alignItems: 'center', gap: '16px', padding: '0 14px', borderTop: '1px solid var(--line)', color: 'var(--faint)', fontFamily: '"Plex Mono", monospace', fontSize: '10px' } });
    const footStats = h('span');
    foot.append(footStats, h('span', { style: { marginLeft: 'auto' }, text: 'ПКМ по карточке — меню модуля' }));

    const main = h('div', { style: { flex: '1', minHeight: '0', display: 'flex' } },
      h('div', { style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column' } }, top, gridWrap, foot),
      detail);
    root.append(rail, main);
    host.gui.append(root);

    function paintRail() {
      railBtns.forEach(b => {
        const on = b.dataset.id === state.cat;
        b.style.background = on ? 'var(--panel-2)' : 'transparent';
        b.style.color = on ? 'var(--text)' : 'var(--faint)';
        b.style.boxShadow = on ? 'inset 2px 0 0 var(--accent)' : 'none';
      });
    }

    function card(m) {
      const on = isOn(m);
      const bind = getBind(m);
      const c = h('button', { type: 'button', class: 'b-card', style: {
        display: 'flex', flexDirection: 'column', gap: '6px', height: '76px', minWidth: '0', padding: '10px 10px 8px', textAlign: 'left',
        border: '1px solid ' + (state.selected === m ? 'var(--line-strong)' : 'var(--line)'), borderRadius: '6px',
        background: state.selected === m ? 'var(--panel-2)' : 'var(--panel)', cursor: 'pointer', transition: 'background .14s, border-color .14s',
      } });
      const nameRow = h('div', { style: { display: 'flex', alignItems: 'center', gap: '6px', width: '100%' } },
        h('span', { class: 'ellipsis', style: { flex: '1', fontWeight: '500', fontSize: '12px', color: on ? 'var(--text)' : 'var(--dim)' }, text: m.name }),
        W.switchEl(on, (v) => { toggle(m, host, v); paintGrid(); paintDetail(); paintFoot(); }, 'sm'));
      const descEl = h('span', { class: 'ellipsis', style: { width: '100%', color: 'var(--faint)', fontSize: '10px', lineHeight: '1.3' }, text: m.desc });
      const metaRow = h('div', { style: { display: 'flex', alignItems: 'center', gap: '6px', marginTop: 'auto', width: '100%' } },
        bind ? W.keycap(bind) : '', h('span', { class: 'count', style: { marginLeft: 'auto' }, text: m.settings.length ? m.settings.length + ' настр.' : '' }));
      c.append(nameRow, descEl, metaRow);
      c.addEventListener('click', (e) => {
        if (e.target.closest('.sw')) { e.stopPropagation(); return; }
        state.selected = m; paintGrid(); paintDetail();
      });
      c.addEventListener('dblclick', () => { toggle(m, host); paintGrid(); paintDetail(); });
      c.addEventListener('contextmenu', (e) => {
        e.preventDefault(); e.stopPropagation();
        const r = host.gui.getBoundingClientRect(); const k = window.Core.scale || 1;
        host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
          { label: on ? 'Выключить' : 'Включить', action: () => { toggle(m, host); paintGrid(); paintDetail(); paintFoot(); } },
          { label: 'Назначить бинд', right: bind || '', action: () => window.Core.captureBind(m, host, () => paintGrid()) },
          { label: 'Открыть настройки', action: () => { state.selected = m; paintGrid(); paintDetail(); } },
        ]);
      });
      return c;
    }

    function paintGrid() {
      const q = state.query.trim().toLowerCase();
      let mods = D.modules.filter(m => (state.cat === 'ALL' || m.cat === state.cat) && window.Core.showInList(m));
      if (q) mods = mods.filter(m => m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q) || m.settings.some(s => s.n.toLowerCase().includes(q)));
      grid.replaceChildren(...mods.map(card));
      if (!mods.length) grid.append(h('div', { style: { gridColumn: '1 / -1', padding: '24px 4px', color: 'var(--faint)' }, text: 'Пусто. Попробуй другой запрос или категорию.' }));
      titleEl.textContent = state.cat === 'ALL' ? 'Все модули' : D.cats[state.cat];
      const totalCat = state.cat === 'ALL' ? D.modules.length : D.modules.filter(m => m.cat === state.cat).length;
      countEl.textContent = mods.length + ' из ' + totalCat + ' · включено ' + window.Core.enabledCount(state.cat === 'ALL' ? null : state.cat);
      paintFoot();
    }

    function paintDetail() {
      detail.replaceChildren();
      const m = state.selected;
      if (!m) {
        detail.append(h('div', { style: { padding: '20px 16px', color: 'var(--faint)', fontSize: '12px' }, text: 'Выбери модуль слева — здесь появятся его настройки.' }));
        return;
      }
      const on = isOn(m);
      const headBlock = h('div', { style: { padding: '14px 16px 12px', borderBottom: '1px solid var(--line)', flex: '0 0 auto' } });
      headBlock.append(
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } },
          h('span', { class: 'ic' }),
          h('b', { style: { flex: '1', fontSize: '14px', fontWeight: '500' }, text: m.name }),
          W.switchEl(on, (v) => { toggle(m, host, v); paintGrid(); paintDetail(); })),
        h('div', { style: { color: 'var(--dim)', fontSize: '11px', lineHeight: '1.5', marginTop: '8px' }, text: m.desc }),
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', marginTop: '10px' } },
          h('span', { class: 'count', text: D.cats[m.cat] || m.cat }),
          h('span', { class: 'count', text: m.settings.length + ' настр.' }),
          h('span', { style: { marginLeft: 'auto' }, class: 'count', text: 'бинd:' }),
          W.keycap(getBind(m))));
      const bindRow = headBlock.lastChild;
      bindRow.addEventListener('click', () => window.Core.captureBind(m, host, () => { paintGrid(); paintDetail(); }));
      bindRow.style.cursor = 'pointer';
      const scroll = h('div', { class: 'scroll', style: { flex: '1', overflowY: 'auto', padding: '4px 16px 14px', minHeight: '0' } },
        m.settings.length ? W.settings(m, { modeChips: true, stacked: true }) : LW.hint('У модуля нет отдельных настроек.'));
      detail.append(headBlock, scroll);
    }

    function paintFoot() {
      const st = LW.stats();
      footStats.textContent = st.on + ' / ' + st.total + ' модулей включено · биндов ' + st.binds;
    }

    // keyboard: Enter opens the selected module in the detail pane (from the grid)
    host.onKey = (e) => {
      if (e.key === 'Enter' && document.activeElement && document.activeElement.tagName !== 'INPUT') {
        state.selected && (paintDetail());
      }
    };

    paintRail(); paintGrid(); paintDetail();
    host.reload = () => { paintGrid(); paintDetail(); };
  },
});
