/* F · Окна — плавающие окна как в старом ClickGUI: категории отдельными окнами,
   одно окно настроек выбранного модуля справа. Окна таскаются за заголовок, клик поднимает поверх. */
window.LAYOUTS.push({
  id: 'f-windows', letter: 'F', title: 'Окна',
  about: 'Классика: каждая категория — своё плавающее окно со списком модулей, рядом окна конфигов, аккаунтов и тем. Клик по модулю открывает справа окно его настроек. Окна таскаются за заголовок.',
  parts: [['E', 'экран 960×540'], ['C', 'окна категорий'], ['F', 'списки модулей'], ['F', 'окно настроек'], ['D', 'конфиги, аккаунты, темы']],
  meta: 'тяни окно за заголовок · клик — наверх<br>клик по модулю — настройки<br>ПКМ по модулю — меню',
  mount(host) {
    const { h, W, D, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const scrim = h('div', { class: 'scrim soft' });
    host.gui.append(scrim);

    const CW = 220, HEAD = 32, LIST_PAD = 6, ROW = 28;
    const catWins = [];
    let settingsWin = null;

    function paintRow(row, m) {
      const label = row.querySelector('.mrow-label');
      if (label) label.style.color = isOn(m) ? 'var(--text)' : 'var(--dim)';
      const sw = row.querySelector('.sw');
      if (sw) { sw.classList.toggle('on', isOn(m)); sw.setAttribute('aria-checked', String(isOn(m))); }
    }

    function catWindow(cat, x, y, boxH) {
      const mods = D.modules.filter(m => m.cat === cat && window.Core.showInList(m));
      const list = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: LIST_PAD + 'px' } });
      mods.forEach(m => {
        const row = h('div', { class: 'mrow', style: {
          display: 'flex', alignItems: 'center', gap: '8px', height: ROW + 'px', padding: '0 8px', borderRadius: '4px', cursor: 'pointer', transition: 'background .12s',
        } });
        const label = h('span', { class: 'mrow-label ellipsis', style: { flex: '1', fontSize: '12px', fontWeight: '500', color: isOn(m) ? 'var(--text)' : 'var(--dim)' }, text: m.name });
        const bind = getBind(m);
        row.append(label, bind ? W.keycap(bind) : '', W.switchEl(isOn(m), (v) => { toggle(m, host, v); paintRow(row, m); if (settingsWin && settingsWin._mod === m) openSettings(m); }, 'sm'));
        row.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openSettings(m); });
        row.addEventListener('contextmenu', (e) => { e.preventDefault(); e.stopPropagation(); LW.moduleMenu(host, m, e, () => paintRow(row, m)); });
        row.addEventListener('mouseenter', () => { if (!settingsWin || settingsWin._mod !== m) row.style.background = 'var(--panel-2)'; });
        row.addEventListener('mouseleave', () => { row.style.background = (settingsWin && settingsWin._mod === m) ? 'var(--panel-2)' : 'transparent'; });
        row._mod = m;
        list.append(row);
      });
      const natural = HEAD + LIST_PAD * 2 + mods.length * ROW + 2;
      const height = Math.min(natural, boxH || 600);
      const win = host.win({
        title: D.cats[cat], icon: W.ic(), x, y, w: CW, h: height, bodyEl: list, ignoreClose: true,
        headExtra: h('span', { class: 'count', text: String(mods.length) }),
      });
      win._list = list;
      win._paint = () => list.querySelectorAll('.mrow').forEach(r => paintRow(r, r._mod));
      catWins.push(win);
      return win;
    }

    function openSettings(m) {
      catWins.forEach(w => w._list.querySelectorAll('.mrow').forEach(r => { r.style.background = (r._mod === m) ? 'var(--panel-2)' : 'transparent'; }));
      if (settingsWin) { settingsWin.close(); settingsWin = null; }
      const bodyEl = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '4px 14px 14px' } });
      bodyEl.append(h('div', { style: { color: 'var(--dim)', fontSize: '11px', lineHeight: '1.5', padding: '10px 0 4px' }, text: m.desc }));
      bodyEl.append(m.settings.length ? W.settings(m, { modeChips: true, stacked: true }) : LW.hint('У модуля нет отдельных настроек.'));
      const bindPill = h('span', { class: 'count', style: { cursor: 'pointer', color: getBind(m) ? 'var(--dim)' : 'var(--faint)' }, title: 'Назначить бинд', text: getBind(m) || 'бинд' });
      bindPill.addEventListener('click', (e) => { e.stopPropagation(); window.Core.captureBind(m, host, () => { catWins.forEach(w => w._paint()); openSettings(m); }); });
      const w = host.win({
        title: m.name, icon: W.ic(), x: 720, y: 20, w: 220, h: 420, bodyEl,
        headExtra: h('span', { style: { display: 'flex', alignItems: 'center', gap: '6px' } }, bindPill, W.switchEl(isOn(m), (v) => { toggle(m, host, v); catWins.forEach(cw => cw._paint()); })),
        onClose: () => { settingsWin = null; catWins.forEach(cw => cw._paint()); },
      });
      w._mod = m;
      settingsWin = w;
    }

    // window layout: 2 columns on the left + utility column + settings column, no overlaps
    catWindow('COMBAT', 20, 20, 74);
    catWindow('MOVEMENT', 20, 104, 74);
    catWindow('PLAYER', 20, 188, 190);
    catWindow('CLIENT', 20, 388, 118);
    catWindow('VISUALS', 250, 20, 380);

    // col 3: configs (top) + accounts (bottom)
    const utilX = 480, utilW = 220;
    const cfgBody = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '6px 8px' } });
    const paintCfg = () => cfgBody.replaceChildren(LW.cfgList(host, { onChanged: paintCfg }));
    paintCfg();
    host.win({ title: 'Конфиги', icon: W.ic(), x: utilX, y: 20, w: utilW, h: 170, bodyEl: cfgBody, ignoreClose: true,
      headExtra: (() => { const b = h('button', { class: 'btn ghost', type: 'button', style: { height: '20px', width: '20px', padding: '0', color: 'var(--faint)', fontSize: '14px' }, title: 'Новый конфиг' }, '+');
        b.addEventListener('click', (e) => { e.stopPropagation(); LW.newCfgModal(host, () => paintCfg()); }); return b; })() });

    const accBody = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '6px 8px' } });
    const paintAcc = () => accBody.replaceChildren(...LW.acc.list().map(a => LW.accRow(host, a, () => paintAcc())));
    paintAcc();
    host.win({ title: 'Аккаунты', icon: W.ic(), x: utilX, y: 200, w: utilW, h: 154, bodyEl: accBody, ignoreClose: true,
      headExtra: (() => { const b = h('button', { class: 'btn ghost', type: 'button', style: { height: '20px', width: '20px', padding: '0', color: 'var(--faint)', fontSize: '14px' }, title: 'Добавить аккаунт' }, '+');
        b.addEventListener('click', (e) => { e.stopPropagation(); LW.newAccModal(host, () => paintAcc()); }); return b; })() });

    const thBody = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '8px' } });
    const paintTh = () => thBody.replaceChildren(window.R.themeGrid(host, { cols: 2, h: '28px', gap: '6px', onChange: () => paintTh() }));
    paintTh();
    host.win({ title: 'Темы', icon: W.ic(), x: utilX, y: 364, w: utilW, h: 142, bodyEl: thBody, ignoreClose: true });

    // hint strip under the first column
    host.gui.append(h('div', { style: {
      position: 'absolute', left: '20px', top: '514px', height: '22px', display: 'flex', alignItems: 'center', gap: '14px',
      color: '#c6cad2', font: '400 10px/1 "Plex Mono", monospace', zIndex: '4', whiteSpace: 'nowrap',
    } }, h('span', { text: 'клик по модулю — настройки' }), h('span', { text: 'ПКМ — меню' }), h('span', { text: 'тяни окна за заголовок' })));

    openSettings(window.Core.mod('ESP'));
    host.reload = () => { catWins.forEach(w => w._paint && w._paint()); };
    return () => { settingsWin = null; };
  },
});
