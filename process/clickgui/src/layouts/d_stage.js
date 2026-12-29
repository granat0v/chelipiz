/* D · Витрина — двухпанельный экран: слева упорядоченный список модулей с фильтрами,
   справа большая витрина выбранного модуля и его настроек. */
window.LAYOUTS.push({
  id: 'd-stage', letter: 'D', title: 'Витрина',
  about: 'Слева — плотный список модулей с фильтрами «все / включено / с биндом», справа — большая карточка выбранного модуля: описание, бинд и все настройки.',
  parts: [['E', 'окно 912×500'], ['D', 'фильтры-сегменты'], ['F', 'список с переключателями'], ['F', 'карточка модуля'], ['D', 'низ со статистикой']],
  meta: 'список слева, карточка справа<br>↑ ↓ — перебор модулей<br>ПКМ по модулю — бинд и скрытие',
  mount(host) {
    const { h, W, D, iconEl, ic, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const state = { query: '', cat: 'ALL', filter: 'all', index: 0 };
    host.focusSearch = () => searchInput.focus();

    const scrim = h('div', { class: 'scrim soft' });
    host.gui.append(scrim);

    const win = h('div', { style: {
      position: 'absolute', left: '24px', top: '20px', width: '912px', height: '500px', display: 'flex', flexDirection: 'column',
      background: 'var(--panel)', border: '1px solid var(--line-strong)', borderRadius: '8px', overflow: 'hidden',
      boxShadow: '0 30px 80px -30px var(--shadow)', zIndex: '5',
    } });

    // header
    const searchWrap = h('div', { class: 'field', style: { flex: '1', height: '30px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Поиск по названию, описанию или настройке', 'aria-label': 'Поиск' }));
    const searchInput = searchWrap.querySelector('input');
    searchInput.addEventListener('input', () => { state.query = searchInput.value; state.index = 0; paintList(); });
    searchInput.addEventListener('keydown', e => { if (e.key === 'Escape') { searchInput.value = ''; state.query = ''; paintList(); } e.stopPropagation(); });
    const head = h('div', { style: { display: 'flex', alignItems: 'center', gap: '12px', height: '48px', flex: '0 0 auto', padding: '0 14px', borderBottom: '1px solid var(--line)' } },
      h('span', { class: 'ic lg', style: { background: 'var(--accent)' } }),
      h('b', { style: { fontSize: '14px', fontWeight: '500' }, text: 'Модули' }),
      searchWrap,
      h('span', { class: 'key', text: 'Ctrl F' }));

    // left column
    const cats = h('div', { style: { display: 'flex', gap: '4px', padding: '10px 10px 6px', flexWrap: 'wrap' } });
    const filters = h('div', { style: { display: 'flex', gap: '4px', padding: '0 10px 8px', borderBottom: '1px solid var(--line)' } });
    const listEl = h('div', { class: 'scroll', style: { flex: '1', overflowY: 'auto', padding: '6px' } });
    const left = h('div', { style: { width: '300px', flex: '0 0 auto', display: 'flex', flexDirection: 'column', borderRight: '1px solid var(--line)', minHeight: '0' } }, cats, filters, listEl);

    // right column
    const right = h('div', { style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column', minHeight: '0' } });
    const body = h('div', { style: { flex: '1', minHeight: '0', display: 'flex' } }, left, right);
    const foot = h('div', { style: { height: '30px', flex: '0 0 auto', display: 'flex', alignItems: 'center', gap: '16px', padding: '0 14px', borderTop: '1px solid var(--line)', color: 'var(--faint)', fontFamily: '"Plex Mono", monospace', fontSize: '10px' } });
    const footStats = h('span'); foot.append(footStats, h('span', { style: { marginLeft: 'auto' }, text: '↑ ↓ — перебор · ПКМ — бинд/скрыть · RShift — закрыть' }));

    win.append(head, body, foot);
    host.gui.append(win);

    // ---------- left paints
    const FILTERS = [['all', 'Все'], ['on', 'Включено'], ['bind', 'С биндом']];
    function paintFilters() {
      cats.replaceChildren();
      [['ALL', 'Все категории']].concat(D.catOrder.map(c => [c, D.cats[c]])).forEach(([id, label]) => {
        const b = h('button', { class: 'chip' + (state.cat === id ? ' on' : ''), type: 'button', text: label });
        b.addEventListener('click', () => { state.cat = id; state.index = 0; paintFilters(); paintList(); });
        cats.append(b);
      });
      filters.replaceChildren();
      FILTERS.forEach(([id, label]) => {
        const b = h('button', { class: 'chip' + (state.filter === id ? ' on' : ''), type: 'button', text: label });
        b.addEventListener('click', () => { state.filter = id; state.index = 0; paintFilters(); paintList(); });
        filters.append(b);
      });
    }

    function visible() {
      return window.Core.filterSort(state.query, state.cat, state.filter === 'all' ? null : state.filter).filter(m => window.Core.showInList(m));
    }

    function rowEl(m, i, on) {
      const row = h('div', { role: 'option', 'aria-selected': String(on), style: {
        display: 'flex', alignItems: 'center', gap: '8px', minHeight: '34px', padding: '4px 8px', borderRadius: '5px', cursor: 'pointer',
        background: on ? 'var(--panel-2)' : 'transparent', transition: 'background .12s',
      } });
      row.append(h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px', fontWeight: '500', color: isOn(m) ? 'var(--text)' : 'var(--dim)' }, text: m.name }));
      if (getBind(m)) row.append(W.keycap(getBind(m)));
      row.append(W.switchEl(isOn(m), (v) => { toggle(m, host, v); paintRowState(row, m); paintDetail(); paintFoot(); }, 'sm'));
      row.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; state.index = i; paintList(); paintDetail(); });
      row.addEventListener('contextmenu', (e) => {
        e.preventDefault();
        LW.moduleMenu(host, m, e, () => { paintList(); paintDetail(); paintFoot(); });
      });
      return row;
    }
    function paintRowState(row, m) {
      row.querySelector('span.ellipsis').style.color = isOn(m) ? 'var(--text)' : 'var(--dim)';
    }

    function paintList() {
      const mods = visible();
      if (state.index >= mods.length) state.index = Math.max(0, mods.length - 1);
      listEl.replaceChildren();
      mods.forEach((m, i) => listEl.append(rowEl(m, i, i === state.index)));
      if (!mods.length) listEl.append(h('div', { style: { padding: '20px 8px', color: 'var(--faint)', fontSize: '12px' }, text: 'Под эти условия модули не попадают.' }));
      paintFoot();
    }

    // ---------- right paint
    function paintDetail() {
      const mods = visible();
      const m = mods[state.index];
      right.replaceChildren();
      if (!m) {
        right.append(h('div', { style: { padding: '30px', color: 'var(--faint)', fontSize: '12px' }, text: 'Выбери модуль в списке — здесь появятся его настройки.' }));
        return;
      }
      const on = isOn(m);
      const headBlock = h('div', { style: { padding: '16px 18px 14px', flex: '0 0 auto', borderBottom: '1px solid var(--line)' } });
      const bindBtn = h('button', { type: 'button', style: { display: 'inline-flex', alignItems: 'center', gap: '6px', border: '0', background: 'transparent', padding: '4px 6px 4px 0', cursor: 'pointer', color: 'var(--dim)', fontSize: '11px' } },
        h('span', { text: 'Бинд' }), W.keycap(getBind(m)));
      bindBtn.addEventListener('click', () => window.Core.captureBind(m, host, () => { paintList(); paintDetail(); paintFoot(); }));
      headBlock.append(
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px' } },
          h('span', { class: 'ic lg' }),
          h('div', { style: { flex: '1', minWidth: '0' } },
            h('b', { style: { display: 'block', fontSize: '16px', fontWeight: '500', lineHeight: '1.2' }, text: m.name }),
            h('span', { class: 'count', style: { marginTop: '3px' }, text: (D.cats[m.cat] || m.cat) + ' · ' + m.settings.length + ' настр. · ' + (on ? 'включён' : 'выключен') })),
          W.switchEl(on, (v) => { toggle(m, host, v); paintList(); paintDetail(); paintFoot(); })),
        h('div', { style: { color: 'var(--dim)', fontSize: '12px', lineHeight: '1.55', marginTop: '10px' }, text: m.desc }),
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', marginTop: '8px' } }, bindBtn,
          h('span', { style: { color: 'var(--faint)', fontSize: '10px', fontFamily: '"Plex Mono", monospace' }, text: 'включение: ЛКМ по переключателю' })));
      const scroll = h('div', { class: 'scroll', style: { flex: '1', overflowY: 'auto', padding: '14px 18px 30px', minHeight: '0' } },
        m.settings.length ? W.settings(m, { modeChips: true, stacked: true, cols: 2 }) : LW.hint('У модуля нет отдельных настроек.'));
      right.append(headBlock, scroll);
    }

    function paintFoot() {
      const st = LW.stats();
      const mods = visible();
      footStats.textContent = st.on + ' / ' + st.total + ' включено · показано ' + mods.length + ' · биндов ' + st.binds;
    }

    host.onKey = (e) => {
      if (e.key === 'ArrowDown' || e.key === 'ArrowUp') {
        const mods = visible();
        if (!mods.length) return;
        state.index = Math.max(0, Math.min(mods.length - 1, state.index + (e.key === 'ArrowDown' ? 1 : -1)));
        e.preventDefault();
        paintList(); paintDetail();
        const active = listEl.children[state.index];
        active && active.scrollIntoView && active.scrollIntoView({ block: 'nearest' });
      }
    };

    paintFilters(); paintList(); paintDetail();
    host.reload = () => { paintList(); paintDetail(); };
  },
});
