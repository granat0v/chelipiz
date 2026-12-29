/* A · Hub — одна панель с вкладками-разделами: модули сеткой по категориям, конфиги, темы, аккаунты, настройки.
   Interaction: tabs in the header, flush-left rows, right-click for module window. */
window.LAYOUTS.push({
  id: 'a-hub', letter: 'A', title: 'Хаб',
  about: 'Одно окно, пять разделов в шапке. Модули — тремя колонками по категориям, остальные разделы на месте, без открытия новых окон.',
  parts: [['E', 'окно 928×504'], ['D', 'вкладки-разделы'], ['F', 'список модулей'], ['B', 'конфиги'], ['C', 'темы'], ['D', 'аккаунты и настройки']],
  meta: 'верх — разделы<br>низ — статистика и подсказки<br>ПКМ по модулю — окно настроек',
  mount(host) {
    const { h, W, D, iconEl, catIcon, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const scrim = h('div', { class: 'scrim' });
    host.gui.append(scrim);

    const state = { tab: 'mods', query: '' };
    const win = h('div', { class: 'a-win', style: {
      position: 'absolute', left: '16px', top: '18px', width: '928px', height: '504px', display: 'flex', flexDirection: 'column',
      background: 'var(--panel)', border: '1px solid var(--line-strong)', borderRadius: '8px', overflow: 'hidden',
      boxShadow: '0 30px 80px -30px var(--shadow)', zIndex: '5',
    } });

    // ---------- header
    const head = h('div', { style: { display: 'flex', alignItems: 'center', gap: '14px', height: '44px', flex: '0 0 auto', padding: '0 12px 0 14px', borderBottom: '1px solid var(--line)' } });
    const logo = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } },
      h('span', { class: 'ic lg', style: { background: 'var(--accent)' } }),
      h('b', { style: { fontSize: '14px', fontWeight: '500', letterSpacing: '.01em' }, text: 'Zombie' }),
      h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--faint)' }, text: '2.4.0' }));
    const tabs = h('div', { style: { display: 'flex', alignItems: 'stretch', height: '44px', gap: '2px' } });
    const TABS = [['mods', 'Модули'], ['configs', 'Конфиги'], ['themes', 'Темы'], ['accounts', 'Аккаунты'], ['settings', 'Настройки']];
    TABS.forEach(([id, label]) => {
      const b = h('button', { class: 'a-tab', type: 'button', style: {
        position: 'relative', border: '0', background: 'transparent', padding: '0 12px', cursor: 'pointer', font: '500 12px/1 "Plex Sans", sans-serif', color: 'var(--faint)',
        transition: 'color .14s',
      }, text: label });
      b.dataset.tab = id;
      b.addEventListener('click', () => { state.tab = id; state.query = ''; paint(); });
      tabs.append(b);
    });
    host.focusSearch = () => searchInput && searchInput.focus();
    let searchInput = null;
    const searchWrap = h('div', { class: 'field', style: { width: '190px', flex: '0 0 auto', height: '28px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Поиск по модулям', autocomplete: 'off', 'aria-label': 'Поиск' }));
    searchInput = searchWrap.querySelector('input');
    searchInput.addEventListener('input', () => { state.query = searchInput.value; paintBody(); });
    searchInput.addEventListener('keydown', e => { if (e.key === 'Escape') { searchInput.value = ''; state.query = ''; paintBody(); } e.stopPropagation(); });
    const close = h('button', { class: 'btn ghost', type: 'button', 'aria-label': 'Закрыть', style: { width: '28px', height: '28px', padding: '0', color: 'var(--faint)' }, text: '×' });
    close.addEventListener('click', () => host.notify('RShift — открыть/закрыть ClickGUI'));
    head.append(logo, tabs, h('div', { style: { flex: '1' } }), searchWrap, close);

    // ---------- footer
    const foot = h('div', { style: { display: 'flex', alignItems: 'center', gap: '14px', height: '34px', flex: '0 0 auto', padding: '0 14px', borderTop: '1px solid var(--line)', color: 'var(--faint)', fontSize: '11px' } });
    const footLeft = h('div', { class: 'mono', style: { fontSize: '10px', display: 'flex', gap: '14px' } });
    const footRight = h('div', { class: 'mono', style: { fontSize: '10px', marginLeft: 'auto' }, text: 'ЛКМ — включить · ПКМ — настроить · СКМ — бинд' });
    foot.append(footLeft, footRight);

    const body = h('div', { style: { flex: '1', minHeight: '0', display: 'flex', overflow: 'hidden' } });

    // ---------- module settings window (context: right-click a module)
    host.openModule = (m) => {
      if (host._mw) { host._mw.close(); host._mw = null; }
      const content = h('div', { class: 'scroll', style: { flex: '1', padding: '4px 14px 12px', overflowY: 'auto' } },
        h('div', { style: { color: 'var(--dim)', fontSize: '11px', padding: '10px 0 6px', lineHeight: '1.5' }, text: m.desc }),
        W.settings(m, { modeChips: true, stacked: true }));
      const mw = host.win({ title: m.name, icon: W.ic(), x: 644, y: 72, w: 280, h: 372, bodyEl: content,
        headExtra: W.switchEl(isOn(m), (v) => { toggle(m, host, v); paintBody(); }), onClose: () => { host._mw = null; } });
      host._mw = mw;
    };

    // ---------- pages
    function paintTabs() {
      tabs.querySelectorAll('.a-tab').forEach(b => {
        const on = b.dataset.tab === state.tab;
        b.style.color = on ? 'var(--text)' : 'var(--faint)';
        b.style.boxShadow = on ? 'inset 0 -2px 0 var(--accent)' : 'none';
      });
    }

    function modsPage() {
      const q = state.query.trim().toLowerCase();
      const CAT_ICONS = { COMBAT: 'SWORD', MOVEMENT: 'RUN', VISUALS: 'EYE', PLAYER: 'USER', CLIENT: 'SETTINGS' };
      const HEAD = 40, ROW = 34, GAP = 10;

      // flat list of render units with heights
      const units = [];
      D.catOrder.forEach(cat => {
        let mods = D.modules.filter(m => m.cat === cat && window.Core.showInList(m));
        const total = mods.length;
        if (q) mods = mods.filter(m => m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q) || m.settings.some(x => x.n.toLowerCase().includes(q)));
        if (!mods.length) return;
        units.push({ type: 'head', cat, count: mods.length, total, h: HEAD });
        mods.forEach(m => units.push({ type: 'row', m, cat, h: ROW }));
        units.push({ type: 'gap', h: GAP });
      });
      if (!units.length) {
        return h('div', { style: { flex: '1', padding: '24px 16px', color: 'var(--faint)' } }, 'Ничего не нашлось по запросу «' + state.query + '»');
      }
      // distribute into 3 columns of equal budget; a heading always keeps its first row
      const totalH = units.reduce((a, u) => a + u.h, 0);
      const cap = totalH / 3;
      const cols = [[], [], []];
      let ci = 0, acc = 0;
      units.forEach((u, i) => {
        const next = units[i + 1];
        if (u.type === 'row' && ci < 2 && acc + u.h > cap) { ci++; acc = 0; }
        if (u.type === 'head' && ci < 2 && acc > 0 && acc + u.h + (next ? next.h : 0) > cap + 10) { ci++; acc = 0; }
        if (u.type === 'gap' && ci < 2 && acc > cap - u.h) { ci++; acc = 0; }
        cols[ci].push(u);
        acc += u.h;
      });

      const wrap = h('div', { class: 'scroll', style: { flex: '1', display: 'flex', gap: '16px', padding: '2px 14px 14px', overflowY: 'auto', minHeight: '0', alignItems: 'flex-start' } });
      cols.forEach((col, cIdx) => {
        const colEl = h('div', { style: { flex: '1 1 0', minWidth: '0', display: 'flex', flexDirection: 'column' } });
        let lastName = null;
        col.forEach((u, i) => {
          if (u.type === 'gap') { colEl.append(h('div', { style: { height: GAP + 'px' } })); return; }
          if (u.type === 'head') {
            colEl.append(h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: HEAD + 'px', padding: '10px 4px 6px', borderBottom: '1px solid var(--line)', flex: '0 0 auto' } },
              iconEl(CAT_ICONS[u.cat] || 'LAYERS', 12),
              h('b', { style: { fontWeight: '500', fontSize: '12px' }, text: D.cats[u.cat] }),
              h('span', { class: 'count', style: { marginLeft: 'auto' }, text: u.count + ' / ' + u.total })));
            lastName = u.cat;
            return;
          }
          if (u.cat !== lastName) {
            colEl.append(h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: '28px', padding: '8px 4px 0', color: 'var(--faint)', fontSize: '10px', fontFamily: '"Plex Mono", monospace', flex: '0 0 auto' } },
              h('span', { text: D.cats[u.cat] + ' · продолжение' })));
          }
          lastName = u.cat;
          colEl.append(LW.moduleRow(host, u.m, { onChange: paintFoot }));
        });
        wrap.append(colEl);
      });
      return wrap;
    }

    function configsPage() {
      const folders = ['ALL', 'NONE'].concat(LW.cfg.folders());
      const counts = LW.cfg.counts();
      let filter = 'ALL';
      const left = h('div', { style: { width: '192px', flex: '0 0 auto', borderRight: '1px solid var(--line)', padding: '14px', display: 'flex', flexDirection: 'column', gap: '2px' } });
      left.append(h('div', { style: { color: 'var(--faint)', fontSize: '11px', marginBottom: '8px' }, text: 'Папки' }));
      const right = h('div', { style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column', padding: '14px 14px 10px' } });
      const tool = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', marginBottom: '10px' } });
      const listBox = h('div', { class: 'scroll', style: { flex: '1', overflowY: 'auto', minHeight: '0' } });
      const paintList = () => { const lb = LW.cfgList(host, { folderFilter: filter }); listBox.replaceChildren(lb); paintFoot(); };
      folders.forEach(f => {
        const label = f === 'ALL' ? 'Все конфиги' : f === 'NONE' ? 'Без папки' : f;
        const n = f === 'ALL' ? LW.cfg.list().length : f === 'NONE' ? LW.cfg.list().filter(c => c.folder === '—').length : (counts[f] || 0);
        const b = h('button', { type: 'button', style: { display: 'flex', alignItems: 'center', gap: '8px', height: '30px', padding: '0 10px', border: '0', borderRadius: '5px', background: f === filter ? 'var(--panel-2)' : 'transparent', color: f === filter ? 'var(--text)' : 'var(--dim)', font: '500 12px/1 "Plex Sans", sans-serif', cursor: 'pointer' } },
          f === 'ALL' ? W.ic('ic sm') : W.ic('ic sm'), h('span', { class: 'ellipsis', style: { flex: '1', textAlign: 'left' }, text: label }), h('span', { class: 'count', text: n }));
        b.addEventListener('click', () => { filter = f; left.querySelectorAll('button').forEach(x => { x.style.background = 'transparent'; x.style.color = 'var(--dim)'; }); b.style.background = 'var(--panel-2)'; b.style.color = 'var(--text)'; paintList(); });
        left.append(b);
      });
      tool.append(
        h('button', { class: 'btn on', type: 'button', onClick: () => LW.newCfgModal(host, () => paintList()) }, '+ Создать конфиг'),
        h('span', { style: { color: 'var(--faint)', fontSize: '11px' }, text: 'ЛКМ — загрузить, ⋯ — меню конфига' }));
      right.append(tool, listBox);
      paintList();
      return h('div', { style: { flex: '1', minWidth: '0', display: 'flex', minHeight: '0' } }, left, right);
    }

    function themesPage() {
      let applied = D.themes.findIndex(t => t.name === host.getTheme())
      const wrap = h('div', { class: 'scroll', style: { flex: '1', padding: '14px', overflowY: 'auto' } });
      const grid = h('div', { style: { display: 'grid', gridTemplateColumns: 'repeat(6, 1fr)', gap: '12px' } });
      const q = state.query.trim().toLowerCase();
      let idx = 0;
      D.themes.forEach((t, i) => {
        if (q && !t.name.toLowerCase().includes(q)) return;
        const on = i === applied;
        const card = h('button', { type: 'button', title: t.name, style: {
          display: 'flex', flexDirection: 'column', gap: '8px', padding: '6px', border: '1px solid ' + (on ? 'var(--accent)' : 'var(--line)'), borderRadius: '6px', background: 'var(--panel)', cursor: 'pointer', textAlign: 'left',
        } });
        const prev = h('div', { style: { height: '54px', borderRadius: '4px', background: t.bg, position: 'relative', overflow: 'hidden', border: '1px solid var(--line)' } });
        prev.innerHTML = `<span style="position:absolute;left:8px;top:8px;width:44%;height:5px;border-radius:2px;background:${t.text};opacity:.85"></span>
          <span style="position:absolute;left:8px;top:18px;width:60%;height:4px;border-radius:2px;background:${t.a2};opacity:.7"></span>
          <span style="position:absolute;left:8px;bottom:8px;width:22px;height:12px;border-radius:3px;background:${t.a1}"></span>
          <span style="position:absolute;right:8px;bottom:8px;width:18px;height:9px;border-radius:5px;background:${t.a1};opacity:.5"></span>`;
        card.append(prev, h('div', { style: { display: 'flex', alignItems: 'center', gap: '6px', padding: '0 2px 2px' } },
          h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '11px', fontWeight: '500', textAlign: 'left' }, text: t.name }),
          h('span', { class: 'mono', style: { fontSize: '9px', color: on ? 'var(--accent)' : 'var(--faint)' }, text: on ? '✓' : (t.dark ? 'тёмная' : 'светлая') })));
        card.addEventListener('click', () => { applied = i; host.setTheme(i); wrap.replaceWith(themesPage()); });
        grid.append(card);
        idx++;
      });
      wrap.append(grid);
      return wrap;
    }

    function accountsPage() {
      const wrap = h('div', { style: { flex: '1', padding: '14px', overflowY: 'auto', display: 'flex', flexDirection: 'column', gap: '10px' }, class: 'scroll' });
      const bar = h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px' } },
        h('b', { style: { fontWeight: '500', fontSize: '13px' }, text: 'Аккаунты' }),
        h('span', { class: 'count', text: LW.acc.list().length + ' шт.' }),
        h('span', { style: { marginLeft: 'auto', color: 'var(--faint)', fontSize: '11px' }, text: 'ЛКМ — войти, ПКМ — меню' }),
        h('button', { class: 'btn', type: 'button', onClick: () => LW.newAccModal(host, () => body.replaceChildren(accountsPage())) }, '+ Добавить'));
      const list = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px', maxWidth: '560px' } });
      const paint = () => { list.replaceChildren(...LW.acc.list().map(a => LW.accRow(host, a, () => list.replaceChildren(...LW.acc.list().map(x => LW.accRow(host, x, paint)))))); };
      paint();
      wrap.append(bar, list, LW.hint('Информация под ником: тип входа и когда аккаунт использовался последний раз.'));
      return wrap;
    }

    function settingsPage() {
      const wrap = h('div', { style: { flex: '1', display: 'grid', gridTemplateColumns: '1fr 320px', gap: '0', minHeight: '0' } });
      const left = h('div', { class: 'scroll', style: { padding: '14px 14px 10px', overflowY: 'auto', borderRight: '1px solid var(--line)' } },
        h('b', { style: { display: 'block', fontWeight: '500', fontSize: '13px', marginBottom: '4px' }, text: 'Материал интерфейса' }),
        LW.hint('Общий материал меню и HUD: жидкое стекло или обычное размытие.'),
        LW.clientSettings(host, { limit: 8 }));
      const right = h('div', { class: 'scroll', style: { padding: '14px', overflowY: 'auto' } });
      right.append(h('b', { style: { display: 'block', fontWeight: '500', fontSize: '13px', marginBottom: '8px' }, text: 'Бинды' }));
      const binds = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
      D.modules.filter(m => getBind(m)).forEach(m => {
        const row = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: '30px' } },
          h('span', { class: 'ellipsis', style: { flex: '1', paddingLeft: '2px' }, text: m.name }), W.keycap(getBind(m)));
        binds.append(row);
      });
      right.append(binds, h('div', { style: { marginTop: '16px', paddingTop: '12px', borderTop: '1px solid var(--line)', color: 'var(--faint)', fontSize: '11px', lineHeight: '1.7' } },
        h('div', {}, 'Открыть меню: ', h('span', { class: 'key', text: 'RShift' })),
        h('div', {}, 'Конфиги: ', h('span', { class: 'mono', style: { fontSize: '10px' }, text: '.minecraft/config/zombie/configs' })),
        h('div', {}, 'Версия: ', h('span', { class: 'mono', style: { fontSize: '10px' }, text: '2.4.0 · Fabric 1.21.11' }))));
      wrap.append(left, right);
      return wrap;
    }

    function paintBody() {
      const page = state.tab === 'mods' ? modsPage() : state.tab === 'configs' ? configsPage() : state.tab === 'themes' ? themesPage()
        : state.tab === 'accounts' ? accountsPage() : settingsPage();
      body.replaceChildren(page);
      paintFoot();
    }
    function paintFoot() {
      const st = LW.stats();
      footLeft.replaceChildren(
        h('span', { text: st.total + ' модулей · ' + st.on + ' включено' }),
        h('span', { text: 'конфиг: ' + LW.cfg.active }),
        h('span', { text: 'тема: ' + host.getTheme() }));
    }
    function paint() {
      const isMods = state.tab === 'mods';
      searchWrap.style.display = isMods || state.tab === 'themes' ? 'flex' : 'none';
      searchInput.placeholder = state.tab === 'themes' ? 'Поиск темы' : 'Поиск по модулям';
      searchInput.value = state.query;
      paintTabs(); paintBody();
    }

    win.append(head, body, foot);
    host.gui.append(win);
    paint();
    host.reload = paint;
    return () => { host._mw = null; };
  },
});
