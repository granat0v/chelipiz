/* Папки — единственный лаяут после отбора: папка-регистратор с язычками категорий,
   сеткой модулей-карточек и инспектором выбранного (шкалы). */
window.LAYOUTS.push({
  id: 'a-folders', letter: 'A', title: 'Папки',
  about: 'Регистратор: сверху язычки-папки по категориям, под ними сетка карточек модулей, справа инспектор выбранного модуля со шкалами. Язычок переключается кликом, цифрами 1–5 или колесом; поиск ищет по настройкам и сам открывает нужную папку.',
  parts: [['E', 'экран 960×540'], ['D', 'язычки-папки сверху'], ['C', 'сетка карточек'], ['F', 'инспектор и шкалы справа']],
  meta: 'клик по язычку или 1–5 — папка<br>клик по карточке — инспектор · двойной клик — вкл/выкл<br>ПКМ — меню модуля · Ctrl+F — поиск',
  mount(host) {
    const { h, W, D, iconEl, toggle, isOn, getBind, captureBind, resetModule } = window.Core;
    const { LW, U } = window;
    const state = { cat: 'VISUALS', sel: D.modules.find(m => m.name === 'ESP') || D.modules[0], query: '', onlyOn: false };

    const root = h('div', { class: 'fld', style: { position: 'absolute', inset: '0', display: 'flex', flexDirection: 'column', background: 'var(--bg)', zIndex: '5' } });
    const cycleCat = (dir) => {
      const i = D.catOrder.indexOf(state.cat);
      selectCat(D.catOrder[(i + dir + D.catOrder.length) % D.catOrder.length]);
    };

    // ------------------------------------------------ header: brand, search, sections
    const search = h('div', { class: 'field fld-search', style: { width: '250px', height: '28px' } },
      iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Модуль или настройка', 'aria-label': 'Поиск' }));
    const input = search.querySelector('input');
    const head = h('div', { class: 'fld-head' },
      h('span', { class: 'fld-mark' }),
      h('b', { class: 'fld-brand', text: 'Zombie' }),
      h('span', { class: 'fld-sub', text: 'Папки' }),
      h('div', { style: { flex: '1' } }),
      search,
      U.sectionsBtn(host, { height: '28px' }));

    // ------------------------------------------------ sheet: tabs + tools + body
    const tabsRow = h('div', { class: 'fld-tabs', role: 'tablist' });
    const tools = h('div', { class: 'fld-tools' });
    const grid = h('div', { class: 'scroll fld-grid' });
    const side = h('div', { class: 'fld-side' });
    const sheet = h('div', { class: 'fld-sheet' },
      tabsRow, tools,
      h('div', { class: 'fld-body' }, grid, side));
    const foot = h('div', { class: 'fld-foot' },
      h('span', { class: 'fld-foot-1' }),
      h('span', { style: { marginLeft: 'auto' }, text: 'язычки — категории · 1–5 · колесо' }));
    root.append(head, sheet, foot);
    host.gui.append(root);

    // ------------------------------------------------ helpers
    const catMods = (c) => D.modules.filter(m => m.cat === c && window.Core.showInList(m));
    const matches = (m, q) => !q || m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q) || m.settings.some(s => s.n.toLowerCase().includes(q));
    function visibleMods() {
      const q = state.query.trim().toLowerCase();
      let mods = catMods(state.cat);
      if (q) mods = mods.filter(m => matches(m, q));
      if (state.onlyOn) mods = mods.filter(m => isOn(m));
      return mods;
    }

    // ------------------------------------------------ tabs (folder tongues)
    function paintTabs() {
      tabsRow.replaceChildren();
      D.catOrder.forEach((c, i) => {
        const on = D.modules.filter(m => m.cat === c && isOn(m)).length;
        const total = D.modules.filter(m => m.cat === c).length;
        const active = state.cat === c;
        const tab = h('button', { class: 'fld-tab' + (active ? ' on' : '') + (on ? ' live' : ''), type: 'button', role: 'tab',
          'aria-selected': active ? 'true' : 'false', title: D.cats[c] + ' · цифра ' + (i + 1) },
          h('span', { class: 'fld-tab-name', text: D.cats[c] }),
          h('span', { class: 'fld-tab-n' }, h('b', { text: String(on) }), '/' + total));
        tab.addEventListener('click', () => selectCat(c));
        tab.addEventListener('contextmenu', (e) => {
          e.preventDefault();
          const r = host.gui.getBoundingClientRect(); const k = window.Core.scale || 1;
          const list = D.modules.filter(m => m.cat === c);
          host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
            { label: 'Включить всю папку', right: String(list.length), action: () => { list.forEach(m => toggle(m, host, true)); paint(); host.notify('Папка «' + D.cats[c] + '» включена'); } },
            { label: 'Выключить всю папку', disabled: !on, action: () => { list.forEach(m => toggle(m, host, false)); paint(); host.notify('Папка «' + D.cats[c] + '» выключена'); } },
          ]);
        });
        tabsRow.append(tab);
      });
      // right edge of the strip: quick state of the open folder
      const on = D.modules.filter(m => m.cat === state.cat && isOn(m)).length;
      const total = D.modules.filter(m => m.cat === state.cat).length;
      tabsRow.append(h('div', { class: 'fld-tabs-meta' },
        h('span', { class: 'fld-bar' }, h('span', { style: { width: (total ? (on / total) * 100 : 0) + '%' } })),
        h('span', { class: 'fld-tabs-meta-n mono', text: on + ' / ' + total })));
    }

    function selectCat(c, keepSel) {
      state.cat = c;
      side._scroll = 0;
      if (!keepSel) {
        const inCat = catMods(c);
        state.sel = inCat.find(m => isOn(m)) || inCat[0] || state.sel;
      }
      grid.scrollTop = 0;
      paint();
    }

    // ------------------------------------------------ tools row
    function paintTools() {
      tools.replaceChildren();
      const on = D.modules.filter(m => m.cat === state.cat && isOn(m)).length;
      const total = D.modules.filter(m => m.cat === state.cat).length;
      const q = state.query.trim();
      tools.append(
        h('div', { class: 'fld-title' },
          h('b', { text: D.cats[state.cat] }),
          h('span', { class: 'mono', text: total + ' модулей · ' + on + ' включено' })),
        q ? h('span', { class: 'fld-note', text: 'поиск: «' + q + '»' }) : '',
        h('div', { style: { flex: '1' } }));

      const seg = h('div', { class: 'fld-seg' });
      [['все', false], ['включённые', true]].forEach(([label, only]) => {
        const b = h('button', { type: 'button', class: state.onlyOn === only ? 'on' : '', text: label });
        b.addEventListener('click', () => { state.onlyOn = only; paint(); });
        seg.append(b);
      });
      tools.append(seg);
    }

    // ------------------------------------------------ grid of cards
    function paintGrid() {
      const keep = grid.scrollTop;
      const mods = visibleMods();
      grid.replaceChildren();
      const g = h('div', { class: 'fld-cards' });
      const q = state.query.trim().toLowerCase();
      mods.forEach(m => {
        const on = isOn(m), sel = state.sel === m, bind = getBind(m);
        const hitSetting = q && !(m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q))
          ? m.settings.find(st => st.n.toLowerCase().includes(q)) : null;
        const card = h('div', { class: 'fld-card' + (on ? ' on' : '') + (sel ? ' sel' : ''), tabindex: '-1', 'data-mod': m.name },
          h('div', { class: 'fld-card-top' },
            h('span', { class: 'ellipsis fld-card-name', text: m.name }),
            W.switchEl(on, (v) => { toggle(m, host, v); afterToggle(); }, 'sm')),
          h('span', { class: 'ellipsis fld-card-desc', text: m.desc }),
          h('div', { class: 'fld-card-foot' },
            hitSetting
              ? h('span', { class: 'fld-hit ellipsis', text: '↳ ' + hitSetting.n })
              : h('span', { class: 'mono', text: m.settings.length ? m.settings.length + ' настр.' : 'без настроек' }),
            bind ? h('span', { class: 'key', text: bind }) : ''));
        card.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; state.sel = m; side._scroll = 0; paint(); });
        card.addEventListener('dblclick', (e) => { if (e.target.closest('.sw')) return; toggle(m, host); afterToggle(); });
        card.addEventListener('keydown', (e) => {
          if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); toggle(m, host); afterToggle(); }
        });
        card.addEventListener('contextmenu', (e) => { e.preventDefault(); LW.moduleMenu(host, m, e, paint); });
        g.append(card);
      });
      grid.append(g);
      if (!mods.length) {
        grid.append(h('div', { class: 'fld-empty' },
          h('b', { text: state.onlyOn ? 'В этой папке ничего не включено' : (state.query ? 'Ничего не нашлось' : 'Папка пустая') }),
          h('span', { text: state.onlyOn && !state.query ? 'Снимите фильтр «включённые», чтобы увидеть все модули.' : (state.query ? 'Проверьте запрос или загляните в другую папку.' : 'Здесь пока нет модулей.') })));
      }
      grid.scrollTop = keep;
      if (grid.scrollTop > grid.scrollHeight) grid.scrollTop = 0;
      paintTabs();
    }

    // ------------------------------------------------ inspector
    function paintSide() {
      const m = state.sel;
      side.replaceChildren();
      if (!m) {
        side.append(h('div', { class: 'fld-side-empty', text: 'Выберите модуль — здесь появятся его шкалы.' }));
        return;
      }
      const bind = getBind(m);
      const headEl = h('div', { class: 'fld-side-head' },
        h('span', { class: 'fld-side-crumb', text: D.cats[m.cat] }),
        h('div', { class: 'fld-side-title' },
          h('b', { class: 'ellipsis', text: m.name }),
          W.switchEl(isOn(m), (v) => { toggle(m, host, v); afterToggle(); })),
        h('span', { class: 'fld-side-desc', text: m.desc }),
        h('div', { class: 'fld-side-row' },
          h('span', { class: 'fld-side-lbl', text: 'Бинд' }),
          h('div', { style: { flex: '1' } }),
          h('button', { class: 'btn ghost', type: 'button', style: { height: '22px', padding: '0 8px', fontSize: '11px' }, text: bind ? 'сменить' : 'назначить',
            onClick: () => captureBind(m, host, paint) }),
          h('button', { class: 'btn ghost', type: 'button', style: { height: '22px', padding: '0 8px', fontSize: '11px', color: 'var(--faint)' }, text: 'сброс',
            title: 'Вернуть настройки модуля к значениям по умолчанию',
            onClick: () => { resetModule(m); paint(); host.notify(m.name + ': настройки сброшены'); } }),
          (() => {
            const kc = W.keycap(bind);
            kc.classList.add('fld-bindkey');
            kc.title = bind ? 'Сменить бинд' : 'Назначить бинд';
            kc.addEventListener('click', () => captureBind(m, host, paint));
            return kc;
          })()));
      const keepScroll = side._for === m ? (side._scroll || 0) : 0;
      const sc = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto' } },
        U.meterSettings(m, { onChange: () => { refreshLists(); syncSideSwitch(); } }));
      side._for = m;
      sc.scrollTop = keepScroll;
      sc.addEventListener('scroll', () => { side._scroll = sc.scrollTop; }, { passive: true });
      side.append(headEl, sc);
    }

    function afterToggle() {
      refreshLists();
      paintSide();
    }

    // repaint everything around the inspector without rebuilding it — an open meter must keep its DOM while dragging
    function refreshLists() {
      const keep = grid.scrollTop;
      paintTabs(); paintTools(); paintGrid();
      grid.scrollTop = keep;
      foot.firstChild.textContent = LW.stats().on + ' / ' + D.modules.length + ' модулей включено · биндов ' + LW.stats().binds;
    }
    function syncSideSwitch() {
      const m = state.sel;
      if (!m) return;
      const sw = side.querySelector('.fld-side-title .sw');
      if (!sw) return;
      const on = isOn(m);
      sw.classList.toggle('on', on);
      sw.setAttribute('aria-checked', String(on));
    }

    function paint() {
      paintTabs(); paintTools(); paintGrid(); paintSide();
      foot.firstChild.textContent = LW.stats().on + ' / ' + D.modules.length + ' модулей включено · биндов ' + LW.stats().binds;
    }

    // ------------------------------------------------ search behaviour
    input.addEventListener('input', () => {
      state.query = input.value;
      const q = state.query.trim().toLowerCase();
      if (q) {
        // if the open folder has nothing for this query, jump to a folder that does
        const here = catMods(state.cat).filter(m => matches(m, q));
        if (!here.length) {
          const other = D.catOrder.find(c => catMods(c).some(m => matches(m, q)));
          if (other) {
            state.cat = other;
            const first = catMods(other).find(m => matches(m, q));
            if (first) state.sel = first;
            grid.scrollTop = 0;
          }
        } else if (!here.some(m => m === state.sel)) {
          state.sel = here[0];
        }
      }
      paint();
    });
    input.addEventListener('keydown', (e) => {
      if (e.key === 'Escape') { input.value = ''; state.query = ''; paint(); e.stopPropagation(); }
      else if (e.key === 'Enter') {
        const first = visibleMods()[0];
        if (first) { state.sel = first; paint(); host.notify('Модуль: ' + first.name); }
      }
      e.stopPropagation();
    });
    host.focusSearch = () => { input.focus(); input.select(); };

    // ------------------------------------------------ folder hotkeys 1..5 and "/"
    // move the selection inside the card grid (3 columns)
    function moveSel(dx, dy) {
      const mods = visibleMods();
      if (!mods.length) return;
      let i = mods.indexOf(state.sel);
      if (i < 0) i = 0;
      const cols = 3;
      if (dx) i += dx;
      if (dy) {
        const row = Math.floor(i / cols), col = i % cols;
        const next = row + dy;
        if (next < 0) i = col;
        else if (next * cols + col >= mods.length) i = mods.length - 1;
        else i = next * cols + col;
      }
      i = Math.max(0, Math.min(mods.length - 1, i));
      const m = mods[i];
      if (state.sel === m) return;
      state.sel = m;
      side._scroll = 0;
      paint();
      const el = grid.querySelector('.fld-card[data-mod="' + m.name.replace(/"/g, '\\"') + '"]');
      if (el && el.scrollIntoView) el.scrollIntoView({ block: 'nearest' });
    }

    const onKey = (e) => {
      const tag = (e.target && e.target.tagName) || '';
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
      if (host.gui.querySelector('.gui-modal-scrim')) return;
      if (e.ctrlKey || e.metaKey || e.altKey) return;
      const n = Number(e.key);
      if (n >= 1 && n <= D.catOrder.length) { e.preventDefault(); selectCat(D.catOrder[n - 1]); return; }
      if (e.key === '/') { e.preventDefault(); host.focusSearch(); return; }
      if (e.key === 'ArrowRight') { e.preventDefault(); moveSel(1, 0); return; }
      if (e.key === 'ArrowLeft') { e.preventDefault(); moveSel(-1, 0); return; }
      if (e.key === 'ArrowDown') { e.preventDefault(); moveSel(0, 1); return; }
      if (e.key === 'ArrowUp') { e.preventDefault(); moveSel(0, -1); return; }
      if (e.key === 'Enter' || e.key === ' ') {
        if (state.sel) { e.preventDefault(); toggle(state.sel, host); afterToggle(); }
      }
    };
    document.addEventListener('keydown', onKey);
    tabsRow.addEventListener('wheel', (e) => {
      if (Math.abs(e.deltaY) < 1) return;
      e.preventDefault();
      if (Date.now() - (tabsRow._w || 0) < 140) return;
      tabsRow._w = Date.now();
      cycleCat(e.deltaY > 0 ? 1 : -1);
    }, { passive: false });

    paint();
    host.reload = paint;
    return () => document.removeEventListener('keydown', onKey);
  },
});
