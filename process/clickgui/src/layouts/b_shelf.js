/* B · Полка — полноэкранная витрина: слева узкая рейка категорий, в центре карточки модулей в 3 колонки,
   справа — инспектор выбранного модуля: переключатель, бинд и настройки полосами. */
window.LAYOUTS.push({
  id: 'b-shelf', letter: 'B', title: 'Полка',
  about: 'Полный экран: рейка категорий слева, карточки модулей в три колонки, справа инспектор выбранного модуля. Клик по карточке выбирает модуль, переключатель включает, настройки — чипы, выпадашки и полосы.',
  parts: [['E', 'во весь экран 960×540'], ['C', 'рейка категорий'], ['F', 'карточки в 3 колонки'], ['F', 'инспектор модуля'], ['D', 'шапка с поиском']],
  meta: 'клик по карточке — выбрать<br>переключатель — включить<br>ПКМ по карточке — меню',
  mount(host) {
    const { h, W, D, iconEl, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const state = { cat: 'ALL', query: '', selected: D.modules.find(m => m.name === 'ESP') || D.modules[0] };
    const CAT_ICONS = { COMBAT: 'SWORD', MOVEMENT: 'RUN', VISUALS: 'EYE', PLAYER: 'USER', CLIENT: 'SETTINGS' };

    const root = h('div', { style: { position: 'absolute', inset: '0', display: 'flex', flexDirection: 'row', background: 'var(--bg)', zIndex: '5' } });

    // ---------- rail
    const rail = h('div', { style: { width: '56px', flex: '0 0 auto', borderRight: '1px solid var(--line)', display: 'flex', flexDirection: 'column', alignItems: 'center', gap: '4px', padding: '10px 0' } });
    rail.append(h('span', { class: 'ic lg', style: { background: 'var(--accent)', marginBottom: '10px' } }));
    const railBtns = [];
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
    const top = h('div', { style: { height: '46px', flex: '0 0 auto', display: 'flex', alignItems: 'center', gap: '12px', padding: '0 14px', borderBottom: '1px solid var(--line)' } });
    const titleEl = h('b', { style: { fontSize: '16px', fontWeight: '500', letterSpacing: '.01em', whiteSpace: 'nowrap' } });
    const countEl = h('span', { class: 'count', style: { whiteSpace: 'nowrap' } });
    const searchWrap = h('div', { class: 'field', style: { width: '150px', marginLeft: 'auto', height: '28px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Поиск модуля', 'aria-label': 'Поиск' }));
    const searchInput = searchWrap.querySelector('input');
    searchInput.addEventListener('input', () => { state.query = searchInput.value; paintGrid(); });
    searchInput.addEventListener('keydown', e => { if (e.key === 'Escape') { searchInput.value = ''; state.query = ''; paintGrid(); } e.stopPropagation(); });
    host.focusSearch = () => searchInput.focus();
    const clientBtn = h('button', { class: 'btn ghost', type: 'button', title: 'Материал интерфейса и остальные разделы', 'aria-label': 'Материал интерфейса', style: { height: '28px', width: '28px', padding: '0' } }, iconEl('SETTINGS', 14));
    clientBtn.addEventListener('click', () => window.R.pagesModal(host, 'settings'));
    const closeBtn = h('button', { class: 'btn ghost', type: 'button', 'aria-label': 'Закрыть', style: { width: '28px', height: '28px', padding: '0', color: 'var(--faint)' }, text: '×' });
    closeBtn.addEventListener('click', () => host.notify('RShift — открыть/закрыть ClickGUI'));
    top.append(titleEl, countEl, searchWrap, clientBtn, closeBtn);

    // ---------- centre grid
    const gridWrap = h('div', { class: 'scroll', style: { flex: '1', minWidth: '0', overflowY: 'auto', padding: '14px' } });
    const grid = h('div', { style: { display: 'grid', gridTemplateColumns: 'repeat(3, minmax(0, 1fr))', gap: '10px' } });
    gridWrap.append(grid);

    // ---------- inspector
    const detail = h('div', { style: { width: '336px', flex: '0 0 auto', borderLeft: '1px solid var(--line)', display: 'flex', flexDirection: 'column', minHeight: '0', background: 'var(--panel)' } });

    // ---------- footer
    const foot = h('div', { style: { height: '28px', flex: '0 0 auto', display: 'flex', alignItems: 'center', gap: '16px', padding: '0 14px', borderTop: '1px solid var(--line)', color: 'var(--faint)', fontFamily: '"Plex Mono", monospace', fontSize: '10px' } });
    const footStats = h('span');
    foot.append(footStats, h('span', { style: { marginLeft: 'auto' }, text: 'ПКМ по карточке — меню модуля' }));

    const centre = h('div', { style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column' } }, top, gridWrap, foot);
    root.append(rail, centre, detail);
    host.gui.append(root);

    function paintRail() {
      railBtns.forEach(b => {
        const on = b.dataset.id === state.cat;
        b.style.background = on ? 'var(--panel-2)' : 'transparent';
        b.style.color = on ? 'var(--text)' : 'var(--faint)';
        b.style.boxShadow = on ? 'inset 2px 0 0 var(--accent)' : 'none';
      });
    }

    function paintFoot() {
      const st = LW.stats();
      footStats.textContent = st.on + ' / ' + st.total + ' модулей включено · биндов ' + st.binds;
    }

    function card(m) {
      const on = isOn(m);
      const bind = getBind(m);
      const selected = state.selected === m;
      const c = h('button', { type: 'button', class: 'b-card' + (selected ? ' sel' : '') + (on ? ' on' : ''), style: {
        position: 'relative', display: 'flex', flexDirection: 'column', gap: '5px', minWidth: '0', padding: '10px 12px 8px', textAlign: 'left',
        border: '1px solid ' + (selected ? 'var(--line-strong)' : 'var(--line)'), borderRadius: '7px',
        background: selected ? 'var(--panel-2)' : 'var(--panel)', cursor: 'pointer', transition: 'background .14s, border-color .14s',
      } });
      if (on) c.append(h('span', { style: { position: 'absolute', left: '0', top: '10px', bottom: '10px', width: '2px', borderRadius: '0 2px 2px 0', background: 'var(--accent)' } }));
      const nameRow = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', width: '100%' } },
        h('span', { class: 'ellipsis', style: { flex: '1', fontWeight: '500', fontSize: '12px', color: on ? 'var(--text)' : 'var(--dim)' }, text: m.name }),
        W.switchEl(on, (v) => { toggle(m, host, v); paintGrid(); paintDetail(); paintFoot(); }, 'sm'));
      const descEl = h('span', { class: 'ellipsis', style: { width: '100%', color: 'var(--faint)', fontSize: '11px', lineHeight: '1.35' }, text: m.desc });
      const metaRow = h('div', { style: { display: 'flex', alignItems: 'center', gap: '6px', marginTop: '2px', width: '100%', minHeight: '18px' } },
        bind ? W.keycap(bind) : '', h('span', { class: 'count', style: { marginLeft: 'auto' }, text: m.settings.length ? m.settings.length + ' настр.' : '' }));
      c.append(nameRow, descEl, metaRow);
      c.addEventListener('click', (e) => { if (e.target.closest('.sw')) { e.stopPropagation(); return; } state.selected = m; paintGrid(); paintDetail(); });
      c.addEventListener('contextmenu', (e) => {
        e.preventDefault(); e.stopPropagation();
        const r = host.gui.getBoundingClientRect(); const k = window.Core.scale || 1;
        host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
          { label: on ? 'Выключить' : 'Включить', action: () => { toggle(m, host); paintGrid(); paintDetail(); paintFoot(); } },
          { label: 'Назначить бинд', right: bind || '', action: () => window.Core.captureBind(m, host, () => paintGrid()) },
          { label: 'Открыть в инспекторе', action: () => { state.selected = m; paintGrid(); paintDetail(); } },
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
      countEl.textContent = mods.length + '/' + totalCat + ' · вкл. ' + window.Core.enabledCount(state.cat === 'ALL' ? null : state.cat);
      paintFoot();
    }

    // ---------- inspector -------------------------------------------------------------
    function swatch(hex) {
      return h('span', { style: { width: '22px', height: '22px', borderRadius: '5px', background: hex, border: '1px solid var(--line-strong)', flex: '0 0 22px' } });
    }

    function inspector(m) {
      const on = isOn(m);
      const total = m.settings.length;
      const long = total > 10;
      const state = { q: '' };

      // ---------- header
      const head = h('div', { style: { padding: '14px 16px 12px', borderBottom: '1px solid var(--line)', flex: '0 0 auto' } });
      head.append(h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px' } },
        h('span', { style: { width: '30px', height: '30px', borderRadius: '7px', background: 'var(--panel-2)', border: '1px solid var(--line)', display: 'flex', alignItems: 'center', justifyContent: 'center', flex: '0 0 auto', color: on ? 'var(--accent)' : 'var(--faint)' } }, iconEl('LAYERS', 14)),
        h('div', { style: { flex: '1', minWidth: '0' } },
          h('b', { class: 'ellipsis', style: { display: 'block', fontSize: '15px', fontWeight: '500', lineHeight: '1.2' }, text: m.name }),
          h('span', { class: 'count', text: (D.cats[m.cat] || m.cat) + ' · ' + total + ' настр.' })),
        W.switchEl(on, (v) => { toggle(m, host, v); paintGrid(); paintDetail(); paintFoot(); })));
      head.append(h('div', { style: { color: 'var(--dim)', fontSize: '11.5px', lineHeight: '1.5', marginTop: '10px' }, text: m.desc }));

      // ---------- bind + reset row
      const bindBtn = h('button', { type: 'button', title: 'Назначить бинд', style: {
        display: 'flex', alignItems: 'center', gap: '6px', height: '26px', padding: '0 6px 0 9px',
        background: 'transparent', border: '1px solid var(--line)', borderRadius: '6px', cursor: 'pointer', color: 'var(--dim)', fontSize: '11px',
      } }, h('span', { text: 'Клавиша' }), W.keycap(getBind(m) || '—'));
      bindBtn.addEventListener('click', () => window.Core.captureBind(m, host, () => { paintGrid(); paintDetail(); }));
      const resetBtn = h('button', { type: 'button', title: 'Сбросить настройки модуля', style: {
        marginLeft: 'auto', height: '26px', padding: '0 9px', background: 'transparent', border: '0', borderRadius: '6px',
        cursor: 'pointer', color: 'var(--faint)', fontSize: '11px',
      }, text: 'Сбросить' });
      resetBtn.addEventListener('click', () => { window.Core.resetModule(m); paintDetail(); host.notify('Настройки «' + m.name + '» сброшены'); });
      resetBtn.addEventListener('mouseenter', () => resetBtn.style.color = 'var(--text)');
      resetBtn.addEventListener('mouseleave', () => resetBtn.style.color = 'var(--faint)');
      head.append(h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', marginTop: '12px' } }, bindBtn, total ? resetBtn : ''));

      // ---------- list
      const list = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto' } });
      if (!total) {
        list.append(h('div', { style: { padding: '18px 16px', color: 'var(--faint)', fontSize: '12px', lineHeight: '1.5' },
          text: m.name === 'Optimazer' ? 'У этого модуля одна кнопка — «Оптимизировать», отдельных настроек нет.' : 'У этого модуля нет настроек: только включение и бинд.' }));
        return [head, list, null];
      }

      const body = h('div');
      const empty = h('div', { style: { display: 'none', padding: '18px 16px', color: 'var(--faint)', fontSize: '12px' }, text: 'В этом модуле ничего не нашлось.' });

      const rows = m.settings.map(s => {
        const row = settingRow(s, m);
        row._s = s;
        return row;
      });
      rows.forEach(r => body.append(r));

      const applyFilter = () => {
        const q = state.q.trim().toLowerCase();
        let shown = 0;
        rows.forEach(r => {
          const hit = !q || r._s.n.toLowerCase().includes(q);
          r.style.display = hit ? 'flex' : 'none';
          if (hit) shown++;
        });
        empty.style.display = shown ? 'none' : '';
      };

      if (long) {
        const field = h('div', { class: 'field', style: { height: '28px', margin: '10px 16px 2px' } }, iconEl('SEARCH', 12),
          h('input', { type: 'search', placeholder: 'Найти настройку в модуле', 'aria-label': 'Поиск по настройкам' }));
        const inp = field.querySelector('input');
        inp.addEventListener('input', () => { state.q = inp.value; applyFilter(); });
        inp.addEventListener('keydown', e => { if (e.key === 'Escape') { inp.value = ''; state.q = ''; applyFilter(); } e.stopPropagation(); });
        list.append(field);
      }
      list.append(body, empty);
      return [head, list, rows.length];
    }

    // one setting: a single aligned row, control on the right
    function settingRow(s, m) {
      const row = h('div', { style: {
        display: 'flex', alignItems: 'center', gap: '12px', minHeight: '34px', padding: '5px 16px',
        borderBottom: '1px solid var(--line)', cursor: 'default',
      } });
      const label = h('span', { class: 'ellipsis', title: s.n, style: { flex: '1', minWidth: '0', fontSize: '12px', color: 'var(--dim)' }, text: s.n });
      row.append(label);

      if (s.t === 'num') {
        const v = window.Core.getVal(m, s);
        const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
        const valEl = h('span', { class: 'mono ellipsis', style: { flex: '0 0 auto', minWidth: '46px', maxWidth: '84px', textAlign: 'right', fontSize: '11px', color: 'var(--text)' }, text: window.Core.fmt(s, v) });
        const input = h('input', { class: 'range', type: 'range', min: lo, max: hi, step: s.step || 1, value: v, 'aria-label': s.n });
        input.style.setProperty('--p', (((v - lo) / (hi - lo || 1)) * 100) + '%');
        input.style.flex = '0 0 124px';
        input.style.width = '124px';
        input.addEventListener('input', () => {
          const nv = window.Core.clampNum(s, Number(input.value));
          window.Core.setVal(m, s, nv);
          input.style.setProperty('--p', (((nv - lo) / (hi - lo || 1)) * 100) + '%');
          valEl.textContent = window.Core.fmt(s, nv);
        });
        row.append(input, valEl);
        return row;
      }
      if (s.t === 'bool') {
        const ctl = h('span', { style: { display: 'flex', alignItems: 'center', gap: '8px', flex: '0 0 auto' } });
        const paintSw = () => ctl.replaceChildren(W.switchEl(window.Core.getVal(m, s), (x) => { window.Core.setVal(m, s, x); label.style.color = x ? 'var(--text)' : 'var(--dim)'; }));
        paintSw();
        row.append(ctl);
        return row;
      }
      if (s.t === 'mode') {
        if (s.opts.length <= 3) {
          const seg = h('div', { style: { display: 'flex', flex: '0 0 auto', width: '152px', border: '1px solid var(--line)', borderRadius: '6px', overflow: 'hidden' } });
          const paintSeg = () => {
            seg.replaceChildren();
            s.opts.forEach(o => {
              const active = window.Core.getVal(m, s) === o;
              const b = h('button', { type: 'button', style: {
                flex: '1', height: '26px', border: '0', cursor: 'pointer', fontSize: '11px', fontWeight: '500', padding: '0 4px',
                background: active ? 'var(--text)' : 'transparent', color: active ? 'var(--bg)' : 'var(--dim)',
              }, text: o });
              b.addEventListener('click', () => { window.Core.setVal(m, s, o); paintSeg(); });
              seg.append(b);
            });
          };
          paintSeg();
          row.append(seg);
        } else {
          const sel = W.select(s, m, { host, width: '152px' });
          row.append(sel);
        }
        return row;
      }
      if (s.t === 'multi') {
        const val = window.Core.getVal(m, s);
        row.style.flexDirection = 'column';
        row.style.alignItems = 'stretch';
        row.style.gap = '6px';
        row.style.padding = '8px 16px 9px';
        label.style.flex = '0 0 auto';
        const chips = h('div', { style: { display: 'flex', flexWrap: 'wrap', gap: '5px', justifyContent: 'flex-start' } });
        const paint = () => {
          chips.replaceChildren();
          s.opts.forEach((o, i) => {
            const c = h('button', { class: 'chip' + (val[i] ? ' on' : ''), type: 'button', text: o, style: { height: '22px', fontSize: '11px', padding: '0 9px' } });
            c.addEventListener('click', () => { val[i] = !val[i]; window.Core.setVal(m, s, val); paint(); });
            chips.append(c);
          });
        };
        paint();
        row.append(chips);
        return row;
      }
      if (s.t === 'color') {
        const v = window.Core.getVal(m, s);
        const sw = swatch(v);
        const hex = h('span', { class: 'mono', style: { fontSize: '11px', color: 'var(--dim)' }, text: String(v).toUpperCase() });
        const inp = h('input', { type: 'color', value: v, 'aria-label': s.n, style: { position: 'absolute', opacity: '0', width: '1px', height: '1px', pointerEvents: 'none' } });
        inp.addEventListener('input', () => { window.Core.setVal(m, s, inp.value); sw.style.background = inp.value; hex.textContent = inp.value.toUpperCase(); });
        const pick = h('button', { type: 'button', title: 'Выбрать цвет', style: { width: '22px', height: '22px', border: '0', background: 'transparent', padding: '0', cursor: 'pointer', color: 'var(--faint)' } }, iconEl('EDIT', 12));
        pick.addEventListener('click', () => inp.click());
        row.append(sw, hex, inp, pick);
        return row;
      }
      row.append(h('span', { class: 'mono', style: { fontSize: '11px', color: 'var(--dim)' }, text: String(window.Core.getVal(m, s)) }));
      return row;
    }

    function paintDetail() {
      detail.replaceChildren();
      const m = state.selected;
      if (!m) {
        detail.append(h('div', { style: { padding: '20px 16px', color: 'var(--faint)', fontSize: '12px', lineHeight: '1.5' }, text: 'Выбери модуль слева — здесь появятся его настройки.' }));
        return;
      }
      const parts = inspector(m);
      detail.append(parts[0], parts[1]);
    }

    paintRail(); paintGrid(); paintDetail();
    host.reload = () => { paintGrid(); paintDetail(); };
  },
});
