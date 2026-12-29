/* F · Окна — плавающие окна как в старом ClickGUI: категории отдельными окнами со списками модулей,
   поверх — окно настроек выбранного модуля. Окна таскаются за заголовок, стопкой, z-order по клику. */
window.LAYOUTS.push({
  id: 'f-windows', letter: 'F', title: 'Окна',
  about: 'Классика: каждая категория — своё плавающее окно с ползунком-заголовком. Клик по модулю открывает окно настроек поверх, с переключателем и биндом.',
  parts: [['E', 'экран 960×540'], ['C', 'окна категорий'], ['F', 'списки модулей в окнах'], ['F', 'окно настроек'], ['D', 'подсказка внизу']],
  meta: 'тяни окно за заголовок · клик — наверх<br>клик по модулю — окно настроек<br>RShift — открыть/закрыть',
  mount(host) {
    const { h, W, D, iconEl, ic, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const scrim = h('div', { class: 'scrim soft' });
    host.gui.append(scrim);

    const cols = [
      { cat: 'COMBAT', x: 40, y: 62, w: 200, h: 128 },
      { cat: 'MOVEMENT', x: 40, y: 200, w: 200, h: 112 },
      { cat: 'VISUALS', x: 256, y: 40, w: 220, h: 330 },
      { cat: 'PLAYER', x: 40, y: 324, w: 200, h: 168 },
      { cat: 'CLIENT', x: 492, y: 40, w: 200, h: 140 },
    ];
    const openWins = [];
    let settingsWin = null;

    function catWindow(c, idx) {
      const list = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '6px' } });
      D.modules.filter(m => m.cat === c.cat && window.Core.showInList(m)).forEach(m => {
        const row = h('div', { class: 'mrow' + (isOn(m) ? ' on' : ''), style: {
          display: 'flex', alignItems: 'center', gap: '8px', height: '28px', padding: '0 8px', borderRadius: '4px', cursor: 'pointer',
          background: settingsWin && settingsWin._mod === m ? 'var(--panel-2)' : 'transparent', transition: 'background .12s',
        } });
        row.append(h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px', fontWeight: '500', color: isOn(m) ? 'var(--text)' : 'var(--dim)' }, text: m.name }));
        if (getBind(m)) row.append(W.keycap(getBind(m)));
        row.append(W.switchEl(isOn(m), (v) => { toggle(m, host, v); paintRow(row, m); if (settingsWin && settingsWin._mod === m) openSettings(m); }, 'sm'));
        row.addEventListener('click', (e) => { if (e.target.closest('.sw')) return; openSettings(m); });
        row.addEventListener('contextmenu', (e) => { e.preventDefault(); LW.moduleMenu(host, m, e, () => { row.querySelector('span.ellipsis').style.color = isOn(m) ? 'var(--text)' : 'var(--dim)'; }); });
        row.addEventListener('mouseenter', () => { if (!settingsWin || settingsWin._mod !== m) row.style.background = 'var(--panel-2)'; });
        row.addEventListener('mouseleave', () => { if (!settingsWin || settingsWin._mod !== m) row.style.background = 'transparent'; });
        row._mod = m;
        list.append(row);
      });
      const win = host.win({
        title: D.cats[c.cat], icon: ic('ic'), x: c.x, y: c.y, w: c.w, h: Math.max(c.h, 34 + list.children.length * 28 + 12),
        bodyEl: list, ignoreClose: true,
        headExtra: h('span', { class: 'count', text: D.modules.filter(m => m.cat === c.cat).length }),
      });
      win._paint = () => list.querySelectorAll('.mrow').forEach(r => paintRow(r, r._mod));
      openWins.push(win);
      return win;
    }
    function paintRow(row, m) {
      row.querySelector('span.ellipsis').style.color = isOn(m) ? 'var(--text)' : 'var(--dim)';
      const k = row.querySelector('.key'); // bind may change
    }

    function openSettings(m) {
      openWins.forEach(w => w._paint && w._paint());
      if (settingsWin) { settingsWin.close(); settingsWin = null; }
      // position to the right of category windows, clamped
      const bodyEl = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '6px 14px 14px' } });
      bodyEl.append(h('div', { style: { color: 'var(--dim)', fontSize: '11px', lineHeight: '1.5', padding: '10px 0 4px' }, text: m.desc }));
      if (m.settings.length) bodyEl.append(W.settings(m, { modeChips: true, stacked: true }));
      else bodyEl.append(LW.hint('У модуля нет отдельных настроек.'));
      const bindBtn = h('button', { class: 'btn ghost', type: 'button', style: { height: '22px', padding: '0 6px', fontSize: '11px' }, text: 'бинд' });
      bindBtn.addEventListener('click', (e) => { e.stopPropagation(); window.Core.captureBind(m, host, () => openSettings(m)); });
      const w = host.win({
        title: m.name, icon: ic('ic'), x: 716, y: 40, w: 228, h: 420, bodyEl,
        headExtra: h('span', { style: { display: 'flex', alignItems: 'center', gap: '6px' } }, getBind(m) ? W.keycap(getBind(m)) : '', W.switchEl(isOn(m), (v) => { toggle(m, host, v); openSettings(m); })),
        onClose: () => { settingsWin = null; openWins.forEach(wn => wn._paint && wn._paint()); },
      });
      w._mod = m;
      settingsWin = w;
    }

    host.gui.append(h('div', { style: {
      position: 'absolute', left: '50%', top: '520px', transform: 'translateX(-50%)', padding: '6px 12px', borderRadius: '6px',
      background: 'rgba(12, 13, 16, .72)', color: '#c6cad2', font: '400 10px/1.4 "Plex Mono", monospace', zIndex: '4', whiteSpace: 'nowrap',
    }, text: 'Клик по модулю — настройки · ПКМ — меню · тяни окна за заголовок' }));

    cols.forEach((c, i) => catWindow(c, i));
    // extra floating windows: configs, themes, accounts — the other pages are real windows here
    const cfgBody = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '6px 8px' } });
    const paintCfg = () => cfgBody.replaceChildren(LW.cfgList(host, { onChanged: paintCfg }));
    paintCfg();
    const cfgWin = host.win({ title: 'Конфиги', icon: ic('ic'), x: 492, y: 196, w: 200, h: 170, bodyEl: cfgBody, ignoreClose: true,
      headExtra: (() => { const b = h('button', { class: 'btn ghost', type: 'button', style: { height: '20px', width: '20px', padding: '0', color: 'var(--faint)' }, title: 'Новый конфиг' }, '+');
        b.addEventListener('click', (e) => { e.stopPropagation(); LW.newCfgModal(host, () => paintCfg()); }); return b; })() });
    const accBody = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '6px 8px' } });
    const paintAcc = () => accBody.replaceChildren(...LW.acc.list().map(a => LW.accRow(host, a, () => paintAcc())));
    paintAcc();
    const accWin = host.win({ title: 'Аккаунты', icon: ic('ic'), x: 492, y: 376, w: 200, h: 132, bodyEl: accBody, ignoreClose: true,
      headExtra: (() => { const b = h('button', { class: 'btn ghost', type: 'button', style: { height: '20px', width: '20px', padding: '0', color: 'var(--faint)' }, title: 'Добавить аккаунт' }, '+');
        b.addEventListener('click', (e) => { e.stopPropagation(); LW.newAccModal(host, () => paintAcc()); }); return b; })() });
    const thBody = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '8px' } });
    const paintTh = () => thBody.replaceChildren(window.R.themeGrid(host, { cols: 2, h: '30px', gap: '6px', onChange: () => paintTh() }));
    paintTh();
    const thWin = host.win({ title: 'Темы', icon: ic('ic'), x: 256, y: 388, w: 220, h: 136, bodyEl: thBody, ignoreClose: true });
    openSettings(window.Core.mod('ESP'));
    host.reload = () => { openWins.forEach(w => w._paint && w._paint()); };
    return () => { settingsWin = null; };
  },
});
