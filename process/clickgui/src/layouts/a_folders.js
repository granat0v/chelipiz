/* Папки — единственный лаяут: регистратор с язычками категорий, сеткой карточек и инспектором модуля. */
window.LAYOUTS.push({
  id: 'folders', letter: 'A', title: 'Папки',
  about: 'Язычки-папки категорий, сетка карточек модулей и карточка выбранного модуля со шкалами справа.',
  parts: [['E', 'экран 960×540'], ['D', 'язычки-папки'], ['C', 'сетка карточек'], ['F', 'инспектор со шкалами']],
  meta: '1–5 — папка<br>клик по карточке — выбрать · двойной клик — включить<br>ПКМ — меню модуля · / — поиск',
  mount(host) {
    const { h, W } = window.Core;
    const Core = window.Core;
    const D = window.ZOMBIE_DATA;
    const { P } = window;
    const state = {
      cat: 'VISUALS',
      sel: D.modules.find(m => m.name === 'ESP') || D.modules[0],
      q: '',
      sideScroll: 0,
    };

    const root = h('div', { class: 'fld' });
    const search = h('div', { class: 'field fld-search' },
      h('input', { type: 'search', placeholder: 'Модуль или настройка', 'aria-label': 'Поиск', autocomplete: 'off', spellcheck: 'false' }));
    const input = search.querySelector('input');
    const sectionsBtn = h('button', { class: 'btn', type: 'button', text: 'Разделы' });
    const head = h('div', { class: 'fld-head' },
      h('span', { class: 'fld-mark', 'aria-hidden': 'true' }),
      h('b', { class: 'fld-brand', text: 'Zombie' }),
      h('div', { class: 'fld-gap' }),
      search,
      sectionsBtn);

    const tabsRow = h('div', { class: 'fld-tabs', role: 'tablist', 'aria-label': 'Категории' });
    const tools = h('div', { class: 'fld-tools' });
    const grid = h('div', { class: 'scroll fld-grid' });
    const side = h('div', { class: 'fld-side' });
    const sheet = h('div', { class: 'fld-sheet' }, tabsRow, tools, h('div', { class: 'fld-body' }, grid, side));
    const foot = h('div', { class: 'fld-foot' });
    root.append(head, sheet, foot);
    host.gui.append(root);

    // ---------------------------------------------------------------- данные
    const inCat = (c) => D.modules.filter(m => m.cat === c && Core.visible(m));
    const hit = (m, q) => !q
      || m.name.toLowerCase().includes(q)
      || m.desc.toLowerCase().includes(q)
      || m.settings.some(s => s.n.toLowerCase().includes(q));
    function listMods() {
      const q = state.q.trim().toLowerCase();
      return inCat(state.cat).filter(m => hit(m, q));
    }

    // ---------------------------------------------------------------- язычки
    function paintTabs() {
      tabsRow.replaceChildren();
      D.catOrder.forEach((c, i) => {
        const mods = D.modules.filter(m => m.cat === c);
        const on = mods.filter(m => Core.isOn(m)).length;
        const active = state.cat === c;
        const tab = h('button', {
          class: 'fld-tab' + (active ? ' on' : '') + (on ? ' live' : ''), type: 'button', role: 'tab',
          'aria-selected': String(active), title: D.cats[c] + ' — клавиша ' + (i + 1),
        },
          h('span', { class: 'fld-tab-name', text: D.cats[c] }),
          h('span', { class: 'fld-tab-n', text: on + '/' + mods.length }));
        tab.addEventListener('click', () => selectCat(c));
        tab.addEventListener('contextmenu', (e) => {
          e.preventDefault();
          const mods2 = D.modules.filter(m => m.cat === c);
          const r = host.gui.getBoundingClientRect(); const k = Core.scale || 1;
          host.menu((e.clientX - r.left) / k, (e.clientY - r.top) / k, [
            { label: 'Включить всю папку', action: () => { mods2.forEach(m => Core.toggle(m, host, true)); paint(); host.notify('Папка «' + D.cats[c] + '» включена'); } },
            { label: 'Выключить всю папку', disabled: !on, action: () => { mods2.forEach(m => Core.toggle(m, host, false)); paint(); host.notify('Папка «' + D.cats[c] + '» выключена'); } },
          ]);
        });
        tabsRow.append(tab);
      });
    }

    function selectCat(c) {
      state.cat = c;
      state.sideScroll = 0;
      const mods = inCat(c);
      state.sel = mods.find(m => Core.isOn(m)) || mods[0] || state.sel;
      grid.scrollTop = 0;
      paint();
    }

    // ---------------------------------------------------------------- строка под язычками
    function paintTools() {
      const q = state.q.trim();
      const mods = D.modules.filter(m => m.cat === state.cat);
      const on = mods.filter(m => Core.isOn(m)).length;
      const shown = listMods().length;
      tools.replaceChildren(
        h('span', { class: 'fld-meta', text: (q ? 'найдено ' + shown + ' из ' + mods.length : mods.length + ' модулей · ' + on + ' включено') }),
        q ? h('button', { class: 'link', type: 'button', text: 'сбросить поиск', onClick: () => { input.value = ''; state.q = ''; paint(); } }) : '');
    }

    // ---------------------------------------------------------------- сетка карточек
    function paintGrid() {
      const keepTop = grid.scrollTop;
      const q = state.q.trim().toLowerCase();
      const mods = listMods();
      const cards = h('div', { class: 'fld-cards' });
      mods.forEach(m => {
        const on = Core.isOn(m);
        const sel = state.sel === m;
        const bind = Core.bind(m);
        const settingHit = q && !(m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q))
          ? m.settings.find(s => s.n.toLowerCase().includes(q)) : null;
        const card = h('div', { class: 'fld-card' + (on ? ' is-on' : '') + (sel ? ' is-sel' : ''), tabindex: '-1', 'data-mod': m.name },
          h('div', { class: 'fld-card-top' },
            h('span', { class: 'fld-card-name ellipsis', text: m.name }),
            W.switchEl(on, (v) => { Core.toggle(m, host, v); refresh(); }, 'sm')),
          h('span', { class: 'fld-card-desc', text: m.desc }),
          h('div', { class: 'fld-card-foot' },
            h('span', { class: 'fld-card-meta' + (settingHit ? ' is-hit' : ''), text: settingHit ? settingHit.n : (m.settings.length ? m.settings.length + ' настр.' : 'без настроек') }),
            bind ? W.keycap(bind) : ''));
        card.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; state.sel = m; state.sideScroll = 0; paint(); });
        card.addEventListener('dblclick', (e) => { if (e.target.closest('.sw')) return; Core.toggle(m, host); refresh(); });
        card.addEventListener('contextmenu', (e) => { e.preventDefault(); P.moduleMenu(host, m, e, paint); });
        cards.append(card);
      });
      grid.replaceChildren();
      grid.append(cards);
      if (!mods.length) {
        grid.append(h('div', { class: 'fld-empty' },
          h('b', { text: q ? 'Ничего не нашлось' : 'В папке пусто' }),
          h('span', { text: q ? 'Проверьте запрос — или сбросьте его, чтобы увидеть всю папку.' : 'Модули этой категории пока скрыты: снимите фильтр в меню модуля.' })));
      }
      grid.scrollTop = keepTop;
      if (grid.scrollTop > grid.scrollHeight - grid.clientHeight) grid.scrollTop = Math.max(0, grid.scrollHeight - grid.clientHeight);
    }

    // ---------------------------------------------------------------- инспектор
    function paintSide() {
      const m = state.sel;
      side.replaceChildren();
      if (!m) {
        side.append(h('div', { class: 'fld-empty', text: 'Выберите модуль — здесь появятся его шкалы.' }));
        return;
      }
      const bind = Core.bind(m);
      const headEl = h('div', { class: 'fld-side-head' },
        h('div', { class: 'fld-side-top' },
          h('span', { class: 'fld-side-cat', text: D.cats[m.cat] }),
          W.switchEl(Core.isOn(m), (v) => { Core.toggle(m, host, v); refresh(); })),
        h('b', { class: 'fld-side-name', text: m.name }),
        h('p', { class: 'fld-side-desc', text: m.desc }),
        h('div', { class: 'fld-side-acts' },
          h('button', { class: 'link', type: 'button', text: bind ? 'клавиша: ' + bind : 'назначить клавишу', onClick: () => Core.captureBind(m, host, paint) }),
          h('button', { class: 'link', type: 'button', text: 'сбросить', onClick: () => { Core.resetModule(m); paint(); host.notify(m.name + ': настройки сброшены'); } })));
      const sc = h('div', { class: 'scroll fld-side-scroll' }, P.meters(m, { host, onChange: () => refresh() }));
      side.append(headEl, sc);
      sc.scrollTop = state.sideScroll;
      sc.addEventListener('scroll', () => { state.sideScroll = sc.scrollTop; }, { passive: true });
    }

    function syncSideSwitch() {
      const m = state.sel;
      if (!m) return;
      const sw = side.querySelector('.fld-side-top .sw');
      if (!sw) return;
      const on = Core.isOn(m);
      sw.classList.toggle('on', on);
      sw.setAttribute('aria-checked', String(on));
    }

    // ---------------------------------------------------------------- обновления
    // перерисовывает всё вокруг инспектора, не трогая его: открытая шкала должна дожить до pointerup
    function refresh() {
      paintTabs(); paintTools(); paintGrid();
      const s = Core.stats();
      foot.textContent = s.on + ' из ' + s.total + ' модулей включено · биндов ' + s.binds;
      syncSideSwitch();
    }
    function paint() {
      paintTabs(); paintTools(); paintGrid(); paintSide();
      const s = Core.stats();
      foot.textContent = s.on + ' из ' + s.total + ' модулей включено · биндов ' + s.binds;
    }

    // ---------------------------------------------------------------- поиск
    input.addEventListener('input', () => {
      const q = input.value;
      state.q = q;
      const low = q.trim().toLowerCase();
      if (low) {
        const here = inCat(state.cat).filter(m => hit(m, low));
        if (!here.length) {
          const other = D.catOrder.find(c => inCat(c).some(m => hit(m, low)));
          if (other) {
            state.cat = other;
            state.sel = inCat(other).find(m => hit(m, low)) || state.sel;
            state.sideScroll = 0;
            grid.scrollTop = 0;
          }
        } else if (!here.includes(state.sel)) {
          state.sel = here[0]; state.sideScroll = 0;
        }
      }
      paint();
    });
    input.addEventListener('keydown', (e) => {
      e.stopPropagation();
      if (e.key === 'Escape') { input.value = ''; state.q = ''; paint(); }
      if (e.key === 'Enter') { const first = listMods()[0]; if (first) { state.sel = first; state.sideScroll = 0; paint(); } }
    });
    host.focusSearch = () => { input.focus(); input.select(); };

    search.addEventListener('click', (e) => { if (e.target === search) input.focus(); });

    // ---------------------------------------------------------------- клавиатура
    function moveSel(dx, dy) {
      const mods = listMods();
      if (!mods.length) return;
      const cols = 3;
      let i = Math.max(0, mods.indexOf(state.sel));
      if (dx) i += dx;
      if (dy) {
        const row = Math.floor(i / cols), col = i % cols;
        const next = row + dy;
        i = next < 0 ? col : Math.min(mods.length - 1, next * cols + col);
      }
      i = Math.max(0, Math.min(mods.length - 1, i));
      const m = mods[i];
      if (m === state.sel) return;
      state.sel = m; state.sideScroll = 0;
      paint();
      const el = grid.querySelector('.fld-card.is-sel');
      if (el && el.scrollIntoView) el.scrollIntoView({ block: 'nearest' });
    }

    const onKey = (e) => {
      if (e.ctrlKey || e.metaKey || e.altKey) return;
      if (host.gui.querySelector('.gui-modal-scrim, .gui-menu')) return;
      const tag = (e.target && e.target.tagName) || '';
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
      const n = Number(e.key);
      if (n >= 1 && n <= D.catOrder.length) { e.preventDefault(); selectCat(D.catOrder[n - 1]); return; }
      if (e.key === '/') { e.preventDefault(); host.focusSearch(); return; }
      if (e.key === 'ArrowRight') { e.preventDefault(); moveSel(1, 0); return; }
      if (e.key === 'ArrowLeft') { e.preventDefault(); moveSel(-1, 0); return; }
      if (e.key === 'ArrowDown') { e.preventDefault(); moveSel(0, 1); return; }
      if (e.key === 'ArrowUp') { e.preventDefault(); moveSel(0, -1); return; }
      if (e.key === 'Enter' || e.key === ' ') {
        if (state.sel) { e.preventDefault(); Core.toggle(state.sel, host); refresh(); paintSide(); }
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

    sectionsBtn.addEventListener('click', () => P.pagesModal(host, 'themes'));

    paint();
    host.reload = paint;
    return () => document.removeEventListener('keydown', onKey);
  },
});
