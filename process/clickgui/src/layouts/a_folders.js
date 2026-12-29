/* Папки — окно ClickGUI с язычками категорий и карточками; настройки модуля всплывают рядом
   с окном, со стороны карточки, и листаются внутри себя. */
window.LAYOUTS.push({
  id: 'folders', letter: 'A', title: 'Папки',
  about: 'Окно ClickGUI: язычки-папки категорий, карточки модулей в две колонки. Настройки модуля всплывают рядом с окном.',
  parts: [['E', 'экран 960×540'], ['W', 'окно ClickGUI'], ['P', 'всплывающая панель настроек']],
  meta: '1–5 — папка<br>клик по карточке — настройки · двойной клик — включить<br>ПКМ — меню модуля · / — поиск · Esc — закрыть панель',
  mount(host) {
    const { h, W } = window.Core;
    const Core = window.Core;
    const P = window.P;
    const D = window.ZOMBIE_DATA;

    // геометрия окна внутри экрана 960×540: по бокам остаётся место для панели настроек
    const WIN_W = 460, WIN_LEFT = 250, WIN_TOP = 22, WIN_H = 496;
    const POP_W = 238;
    const SCREEN_H = 540;

    // «Интерфейс» живёт в шестерёнке, в папках его нет
    const inFolder = (m) => m.name !== 'Interface';

    const state = { cat: 'VISUALS', q: '' };
    let pop = null;
    let openName = Core.open();

    const root = h('div', { class: 'fld' });
    const win = h('div', { class: 'fld-win' });

    const input = h('input', { type: 'search', placeholder: 'Модуль или настройка', 'aria-label': 'Поиск', autocomplete: 'off', spellcheck: 'false' });
    const search = h('label', { class: 'field fld-search' }, input);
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
    const foot = h('div', { class: 'fld-foot' });
    win.append(top, tabsRow, tools, grid, foot);
    root.append(win);
    host.gui.append(root);

    // ---------------------------------------------------------------- данные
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

    // ---------------------------------------------------------------- язычки
    function paintTabs() {
      tabsRow.replaceChildren();
      D.catOrder.forEach((c, i) => {
        const mods = D.modules.filter(m => m.cat === c && inFolder(m));
        const on = mods.filter(m => Core.isOn(m)).length;
        const active = state.cat === c;
        const tab = h('button', {
          class: 'fld-tab' + (active ? ' on' : '') + (on ? ' live' : ''), type: 'button', role: 'tab',
          'aria-selected': String(active), title: D.cats[c] + ' — клавиша ' + (i + 1),
        },
          h('span', { class: 'fld-tab-name ellipsis', text: D.cats[c] }),
          h('span', { class: 'fld-tab-n', text: on + '/' + mods.length }));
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

    // ---------------------------------------------------------------- строка под язычками
    function paintTools() {
      const q = state.q.trim();
      const mods = D.modules.filter(m => m.cat === state.cat && inFolder(m));
      const on = mods.filter(m => Core.isOn(m)).length;
      const shown = listed().length;
      tools.replaceChildren(
        h('span', { class: 'fld-meta', text: q ? 'найдено ' + shown + ' из ' + mods.length : mods.length + ' модулей · ' + on + ' включено' }),
        q ? h('button', { class: 'link', type: 'button', text: 'сбросить поиск', onClick: () => { input.value = ''; state.q = ''; paint(); } }) : '');
    }

    // ---------------------------------------------------------------- сетка карточек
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
            bind ? W.keycap(bind) : ''));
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

    // ---------------------------------------------------------------- всплывающая панель настроек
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
          h('button', { class: 'link', type: 'button', text: Core.bind(m) ? 'клавиша: ' + Core.bind(m) : 'назначить клавишу', onClick: () => Core.captureBind(m, host, () => { buildPop(); paintGrid(); }) }),
          h('button', { class: 'link', type: 'button', text: 'сбросить', onClick: () => { Core.resetModule(m); buildPop(); host.notify(m.name + ': настройки сброшены'); } })));
      const body = h('div', { class: 'scroll fld-pop-body' }, P.meters(m, { host, onChange: () => {} }));
      pop = h('aside', { class: 'fld-pop', role: 'dialog', 'aria-label': m.name + ' — настройки' }, head, body);
      root.append(pop);
      // панель встаёт сразу после отрисовки: высота зависит от числа настроек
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
      let cardTop = WIN_TOP + 80;
      if (card) {
        const cr = card.getBoundingClientRect();
        const gr = grid.getBoundingClientRect();
        const midX = ((cr.left + cr.right) / 2 - scr.left) / k;
        side = midX < 480 ? 'left' : 'right';
        // если карточка прокручена за пределы сетки — панель прижимается к краю сетки
        const top = Math.max(gr.top, Math.min(cr.top, gr.bottom - cr.height));
        cardTop = (top - scr.top) / k;
      }
      const left = side === 'left' ? WIN_LEFT - 8 - POP_W : WIN_LEFT + WIN_W + 8;
      const hgt = Math.min(pop.offsetHeight || 200, SCREEN_H - 24);
      const top = Math.max(12, Math.min(cardTop, SCREEN_H - hgt - 12));
      pop.dataset.side = side;
      pop.style.left = left + 'px';
      pop.style.top = top + 'px';
    }

    function closePop(keepState) {
      if (!pop) { if (!keepState) { openName = ''; Core.setOpen(''); } return; }
      pop.remove();
      pop = null;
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

    // ---------------------------------------------------------------- обновления
    function refresh() {
      const keep = grid.scrollTop;
      paintTabs(); paintTools(); paintGrid();
      grid.scrollTop = keep;
      const s = Core.stats();
      foot.textContent = s.on + ' из ' + s.total + ' модулей включено · биндов ' + s.binds;
    }
    function paint() {
      // панель остаётся, только пока её модуль виден в текущей папке и подходит под поиск
      if (openName && !listed().some(m => m.name === openName)) closePop();
      paintTabs(); paintTools(); paintGrid();
      const s = Core.stats();
      foot.textContent = s.on + ' из ' + s.total + ' модулей включено · биндов ' + s.binds;
      if (openName) buildPop();
    }

    // ---------------------------------------------------------------- поиск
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

    // ---------------------------------------------------------------- клавиатура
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

    // клик мимо карточки и панели закрывает панель
    grid.addEventListener('mousedown', (e) => { if (pop && !e.target.closest('.fld-card')) closePop(); });

    gear.addEventListener('click', () => P.pagesModal(host, 'iface'));

    // ---------------------------------------------------------------- старт
    // если панель осталась открытой с прошлого раза — показываем её папку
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
