/* J · Постеры — полноэкранные карточки-постеры: каждый модуль — крупная карточка с большим именем,
   описанием и переключателем. Карточки листаются крупными страницами по 6 штук. */
window.LAYOUTS.push({
  id: 'j-posters', letter: 'J', title: 'Постеры',
  about: 'Полный экран, крупные карточки по три в ряд: имя модуля во весь размер, описание, бинд и переключатель. Внизу — страницы по шесть модулей. Клик по постеру открывает настройки.',
  parts: [['E', 'во весь экран'], ['C', 'постеры 3×2'], ['D', 'страницы листания'], ['F', 'карточка настроек'], ['D', 'строки категорий сверху']],
  meta: 'клик по постеру — настройки<br>‹ › или ← → — страницы<br>«Разделы» — конфиги и темы',
  mount(host) {
    const { h, W, D, iconEl, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const state = { cat: 'ALL', page: 0, query: '' };
    host.focusSearch = () => searchInput.focus();

    const root = h('div', { style: {
      position: 'absolute', inset: '0', display: 'flex', flexDirection: 'column', background: 'var(--bg)', zIndex: '5',
    } });

    // top bar
    const searchWrap = h('div', { class: 'field', style: { width: '200px', height: '28px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Поиск', 'aria-label': 'Поиск' }));
    const searchInput = searchWrap.querySelector('input');
    searchInput.addEventListener('input', () => { state.query = searchInput.value; state.page = 0; paint(); });
    searchInput.addEventListener('keydown', e => { if (e.key === 'Escape') { searchInput.value = ''; state.query = ''; paint(); } e.stopPropagation(); });
    const catsRow = h('div', { style: { display: 'flex', alignItems: 'center', gap: '4px' } });
    const top = h('div', { style: { display: 'flex', alignItems: 'center', gap: '14px', height: '50px', flex: '0 0 auto', padding: '0 18px', borderBottom: '1px solid var(--line)' } },
      h('span', { class: 'ic lg', style: { background: 'var(--accent)' } }),
      h('b', { style: { fontSize: '14px', fontWeight: '500', whiteSpace: 'nowrap' }, text: 'Каталог модулей' }),
      catsRow, h('div', { style: { flex: '1' } }),
      h('button', { class: 'btn ghost', type: 'button', style: { height: '28px' }, onClick: () => window.R.pagesModal(host, 'themes') }, 'Разделы'),
      searchWrap);

    // grid
    const gridWrap = h('div', { style: { flex: '1', minHeight: '0', padding: '16px 18px 8px', display: 'flex' } });
    const grid = h('div', { style: { flex: '1', display: 'grid', gridTemplateColumns: 'repeat(3, minmax(0, 1fr))', gridTemplateRows: 'repeat(2, 1fr)', gap: '12px', minHeight: '0' } });
    gridWrap.append(grid);

    // footer pagination
    const pager = h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', height: '44px', flex: '0 0 auto', padding: '0 18px', borderTop: '1px solid var(--line)' } });
    const pagerDots = h('div', { style: { display: 'flex', gap: '6px', flex: '1', justifyContent: 'center' } });
    const prev = h('button', { class: 'btn ghost', type: 'button', style: { height: '28px', width: '34px', padding: '0' }, 'aria-label': 'Назад' }, '‹');
    const next = h('button', { class: 'btn ghost', type: 'button', style: { height: '28px', width: '34px', padding: '0' }, 'aria-label': 'Вперёд' }, '›');
    prev.addEventListener('click', () => { if (state.page > 0) { state.page--; paint(); } });
    next.addEventListener('click', () => { if (state.page < pages().length - 1) { state.page++; paint(); } });
    pager.append(prev, pagerDots, next);

    root.append(top, gridWrap, pager);
    host.gui.append(root);

    function filtered() {
      const q = state.query.trim().toLowerCase();
      let mods = D.modules.filter(m => window.Core.showInList(m));
      if (state.cat !== 'ALL') mods = mods.filter(m => m.cat === state.cat);
      if (q) mods = mods.filter(m => m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q));
      return mods;
    }
    function pages() {
      const s = filtered(), out = [];
      for (let i = 0; i < s.length; i += 6) out.push(s.slice(i, i + 6));
      return out;
    }

    function poster(m) {
      const on = isOn(m);
      const el = h('article', { tabindex: '0', style: {
        display: 'flex', flexDirection: 'column', minHeight: '0', padding: '18px 18px 14px', cursor: 'pointer',
        background: 'var(--panel)', border: '1px solid var(--line)', borderRadius: '10px', overflow: 'hidden', position: 'relative',
        boxShadow: '0 24px 50px -30px var(--shadow)', transition: 'border-color .14s, background .14s',
      } });
      el.addEventListener('mouseenter', () => { el.style.borderColor = 'var(--line-strong)'; });
      el.addEventListener('mouseleave', () => { el.style.borderColor = 'var(--line)'; });
      // accent spine when enabled
      if (on) { const spine = h('span', { style: { position: 'absolute', left: '0', top: '18px', bottom: '18px', width: '3px', borderRadius: '0 2px 2px 0', background: 'var(--accent)' } }); el.append(spine); }

      el.append(
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } },
          h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--faint)' }, text: D.cats[m.cat] || m.cat }),
          h('span', { style: { flex: '1' } }),
          on ? h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--accent)' }, text: 'включён' }) : h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--faint)' }, text: 'выключен' })),
        h('div', { class: 'ellipsis', style: { marginTop: 'auto', fontSize: m.name.length > 11 ? '24px' : '30px', fontWeight: '500', lineHeight: '1.05', letterSpacing: '-.02em', color: on ? 'var(--text)' : 'var(--dim)' }, text: m.name }),
        h('div', { style: { marginTop: '8px', color: 'var(--dim)', fontSize: '12px', lineHeight: '1.5', maxHeight: '54px', overflow: 'hidden' }, text: m.desc }),
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', marginTop: '12px', paddingTop: '10px', borderTop: '1px solid var(--line)' } },
          getBind(m) ? W.keycap(getBind(m)) : '',
          h('span', { class: 'count', text: m.settings.length ? m.settings.length + ' настр.' : '' }),
          h('span', { style: { flex: '1' } }),
          W.switchEl(on, (v) => { toggle(m, host, v); paint(); })));
      el.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openModule(m); });
      el.addEventListener('contextmenu', (e) => { e.preventDefault(); LW.moduleMenu(host, m, e, () => paint()); });
      return el;
    }

    function openModule(m) {
      const bodyEl = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '6px 16px 14px' } });
      bodyEl.append(h('div', { style: { color: 'var(--dim)', fontSize: '11px', lineHeight: '1.5', padding: '10px 0 4px' }, text: m.desc }),
        m.settings.length ? W.settings(m, { modeChips: true, stacked: true }) : LW.hint('У модуля нет отдельных настроек.'));
      const bindEl = h('span', { class: 'count', style: { cursor: 'pointer' }, text: getBind(m) || 'нет бинда' });
      bindEl.addEventListener('click', () => window.Core.captureBind(m, host, () => { paint(); openModule(m); }));
      const w = host.win({ title: m.name, icon: W.ic(), x: 626, y: 70, w: 306, h: 388, bodyEl,
        headExtra: h('span', { style: { display: 'flex', alignItems: 'center', gap: '8px' } }, bindEl, W.switchEl(isOn(m), (v) => { toggle(m, host, v); paint(); openModule(m); })),
      });
      w.el.animate && w.el.animate([{ transform: 'translateY(10px)', opacity: 0 }, { transform: 'translateY(0)', opacity: 1 }], { duration: 180, easing: 'cubic-bezier(0.22,1,0.36,1)' });
    }

    function paint() {
      // cats row
      catsRow.replaceChildren();
      [['ALL', 'Все']].concat(D.catOrder.map(c => [c, D.cats[c]])).forEach(([id, label]) => {
        const total = id === 'ALL' ? D.modules.length : D.modules.filter(m => m.cat === id).length;
        const b = h('button', { class: 'chip' + (state.cat === id ? ' on' : ''), type: 'button' }, h('span', { text: label }), h('span', { class: 'mono', style: { fontSize: '9px', opacity: '.65', marginLeft: '5px' }, text: total }));
        b.addEventListener('click', () => { state.cat = id; state.page = 0; paint(); });
        catsRow.append(b);
      });
      const ps = pages();
      if (state.page >= ps.length) state.page = Math.max(0, ps.length - 1);
      const cur = ps[state.page] || [];
      grid.replaceChildren(...cur.map(poster));
      for (let i = cur.length; i < 6; i++) grid.append(h('div', { 'aria-hidden': 'true' }));
      if (!cur.length) grid.append(h('div', { style: { gridColumn: '1 / -1', padding: '24px 4px', color: 'var(--faint)', fontSize: '12px' }, text: 'Ничего не нашлось.' }));
      // pager
      pagerDots.replaceChildren();
      ps.forEach((_, i) => {
        const d = h('button', { type: 'button', 'aria-label': 'Страница ' + (i + 1), style: {
          width: i === state.page ? '20px' : '8px', height: '8px', padding: '0', border: '0', borderRadius: '4px', cursor: 'pointer',
          background: i === state.page ? 'var(--accent)' : 'var(--line-strong)', transition: 'width .18s cubic-bezier(0.22,1,0.36,1), background .14s',
        } });
        d.addEventListener('click', () => { state.page = i; paint(); });
        pagerDots.append(d);
      });
      if (!ps.length) pagerDots.append(h('span', { class: 'count', text: '0 страниц' }));
      prev.style.opacity = state.page > 0 ? '1' : '.35';
      next.style.opacity = state.page < ps.length - 1 ? '1' : '.35';
    }

    host.onKey = (e) => {
      if (e.key === 'ArrowRight' || e.key === 'PageDown') { if (state.page < pages().length - 1) { state.page++; paint(); e.preventDefault(); } }
      if (e.key === 'ArrowLeft' || e.key === 'PageUp') { if (state.page > 0) { state.page--; paint(); e.preventDefault(); } }
    };

    paint();
    host.reload = paint;
  },
});
