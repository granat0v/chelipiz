/* E · Доска — бито-панель: экран собран из карточек-виджетов разного размера в сетке 12×8.
   Карточки можно тащить за заголовок и менять местами. Interaction: drag-reorder blocks. */
window.LAYOUTS.push({
  id: 'e-board', letter: 'E', title: 'Доска',
  about: 'Экран-борд из карточек: что включено, материал интерфейса, бинды, аккаунт, конфиг. Карточки разного размера, их можно перетаскивать за заголовок и менять местами.',
  parts: [['E', 'доска 960×540'], ['C', 'карточки-виджеты'], ['F', 'чипы включённых модулей'], ['B', 'карточка конфига'], ['D', 'карточка аккаунта']],
  meta: 'тяни карточку за заголовок — поменять местами<br>клик по чипу — выключить модуль<br>ПКМ по бинду — переназначить',
  mount(host) {
    const { h, W, D, iconEl, ic, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const scrim = h('div', { class: 'scrim soft' });
    host.gui.append(scrim);

    // board order (card ids), reorderable
    const order = ['on', 'material', 'binds', 'account', 'config', 'quick', 'themes'];
    const SPOTS = [[1, 5, 1, 7], [8, 1, 1, 5], [6, 3, 8, 5], [4, 5, 8, 5], [6, 2, 1, 4], [8, 2, 6, 3], [6, 9, 3, 4]]; // row, col, rowSpan, colSpan
    let dragId = null;

    const board = h('div', { style: {
      position: 'absolute', left: '16px', top: '16px', width: '928px', height: '508px', display: 'grid',
      gridTemplateColumns: 'repeat(12, 1fr)', gridTemplateRows: 'repeat(8, 1fr)', gap: '10px', zIndex: '5',
    } });

    const defs = {
      on: { title: 'Включено', icon: 'POWER', paint: paintOn },
      material: { title: 'Материал интерфейса', icon: 'LAYERS', paint: paintMaterial },
      binds: { title: 'Бинды', icon: 'KEYBOARD', paint: paintBinds },
      account: { title: 'Аккаунт', icon: 'USER', paint: paintAccount },
      config: { title: 'Конфиг', icon: 'FILE', paint: paintConfig },
      quick: { title: 'Быстрое включение', icon: 'BOLT', paint: paintQuick },
      themes: { title: 'Тема', icon: 'PALETTE', paint: paintThemes },
    };

    function card(id, title, icon, contentEl, extra) {
      const [r, c, rs, cs] = SPOTS[order.indexOf(id)];
      const el = h('section', { 'aria-label': title, style: {
        gridRow: `${r} / span ${rs}`, gridColumn: `${c} / span ${cs}`, display: 'flex', flexDirection: 'column', minHeight: '0',
        background: 'var(--panel)', border: '1px solid var(--line)', borderRadius: '8px', overflow: 'hidden',
        boxShadow: '0 18px 40px -24px var(--shadow)', transition: 'border-color .14s, opacity .14s',
      } });
      const head = h('div', { style: {
        display: 'flex', alignItems: 'center', gap: '8px', height: '34px', flex: '0 0 auto', padding: '0 10px 0 12px',
        borderBottom: '1px solid var(--line)', cursor: 'grab', userSelect: 'none',
      } }, iconEl(icon, 12), h('b', { style: { fontWeight: '500', fontSize: '12px', flex: '1' }, text: title }), extra || '');
      const bodyEl = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto', padding: '8px 12px 12px' } }, contentEl);
      el.append(head, bodyEl);

      // drag to swap spots
      head.addEventListener('dragstart', (e) => { dragId = id; e.dataTransfer.effectAllowed = 'move'; try { e.dataTransfer.setData('text/plain', id); } catch (err) {} el.style.opacity = '.45'; });
      head.addEventListener('dragend', () => { dragId = null; el.style.opacity = '1'; });
      el.addEventListener('dragover', (e) => { if (dragId && dragId !== id) { e.preventDefault(); el.style.borderColor = 'var(--accent)'; } });
      el.addEventListener('dragleave', () => { el.style.borderColor = 'var(--line)'; });
      el.addEventListener('drop', (e) => {
        e.preventDefault(); el.style.borderColor = 'var(--line)';
        if (!dragId || dragId === id) return;
        const a = order.indexOf(dragId), b = order.indexOf(id);
        [order[a], order[b]] = [order[b], order[a]];
        paintBoard();
        host.notify('Карточки поменялись местами');
      });
      return el;
    }

    // ---------- card painters
    function paintOn() {
      const on = D.modules.filter(m => isOn(m));
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px', height: '100%' } });
      box.append(h('div', { style: { display: 'flex', alignItems: 'baseline', gap: '8px' } },
        h('span', { style: { fontSize: '26px', fontWeight: '500', lineHeight: '1', letterSpacing: '-.02em' }, text: String(on.length) }),
        h('span', { style: { color: 'var(--faint)', fontSize: '12px' }, text: 'из ' + D.modules.length + ' модулей' })));
      const chips = h('div', { style: { display: 'flex', flexWrap: 'wrap', gap: '6px' } });
      if (!on.length) chips.append(h('span', { style: { color: 'var(--faint)', fontSize: '12px' }, text: 'Пока ничего не включено — загляни в «Быстрое включение».' }));
      on.forEach(m => {
        const chip = h('button', { class: 'chip on', type: 'button', title: 'Клик — выключить', text: m.name });
        chip.style.background = 'var(--panel-2)'; chip.style.color = 'var(--text)';
        chip.addEventListener('click', () => { toggle(m, host, false); paintBoard(); });
        chips.append(chip);
      });
      box.append(chips);
      const addBtn = h('button', { class: 'btn', type: 'button', style: { alignSelf: 'flex-start', marginTop: 'auto' } }, '+ Включить модуль…');
      addBtn.addEventListener('click', () => openPicker());
      box.append(addBtn);
      return box;
    }
    function openPicker() {
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
      D.modules.filter(m => !isOn(m)).slice(0, 40).forEach(m => {
        const row = h('button', { type: 'button', style: { display: 'flex', alignItems: 'center', gap: '10px', height: '32px', border: '0', borderRadius: '5px', background: 'transparent', color: 'var(--text)', cursor: 'pointer', padding: '0 8px', textAlign: 'left' } },
          h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px' }, text: m.name }),
          h('span', { class: 'count', text: D.cats[m.cat] || m.cat }));
        row.addEventListener('click', () => { toggle(m, host, true); close(); paintBoard(); });
        box.append(row);
      });
      const close = host.modal({ title: 'Включить модуль', width: 300, body: box });
    }

    function paintMaterial() {
      const m = LW.clientModule();
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px' } });
      if (!m) return box;
      const names = ['Материал меню', 'Сила размытия', 'Ширина кромки', 'Плотность дымки'];
      names.forEach(n => {
        const s = m.settings.find(x => x.n === n);
        if (!s) return;
        if (s.t === 'mode') {
          box.append(h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } },
            h('span', { style: { fontSize: '12px', color: 'var(--dim)', flex: '1' }, text: s.n }), W.modeCycle(s, m)));
        } else if (s.t === 'num') {
          const v = window.Core.getVal(m, s);
          const lo = Math.min(s.min, s.max), hi = Math.max(s.max, s.min);
          const valEl = h('span', { class: 'val', style: { minWidth: '38px', textAlign: 'right' }, text: window.Core.fmt(s, v) });
          const inp = h('input', { class: 'range', type: 'range', min: lo, max: hi, step: s.step || 1, value: v, 'aria-label': s.n });
          inp.style.setProperty('--p', (((v - lo) / (hi - lo || 1)) * 100) + '%');
          inp.addEventListener('input', () => { const nv = window.Core.clampNum(s, Number(inp.value)); window.Core.setVal(m, s, nv); inp.style.setProperty('--p', (((nv - lo) / (hi - lo || 1)) * 100) + '%'); valEl.textContent = window.Core.fmt(s, nv); });
          box.append(h('div', { style: { display: 'flex', flexDirection: 'column', gap: '4px' } },
            h('div', { style: { display: 'flex', alignItems: 'center' } }, h('span', { style: { fontSize: '12px', color: 'var(--dim)', flex: '1' }, text: s.n }), valEl), inp));
        }
      });
      return box;
    }

    function paintBinds() {
      const bound = D.modules.filter(m => getBind(m));
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
      if (!bound.length) box.append(h('span', { style: { color: 'var(--faint)', fontSize: '12px' }, text: 'Биндов пока нет. ПКМ по модулю в списке — «Назначить бинд».' }));
      bound.forEach(m => {
        const row = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: '28px' } },
          h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px', color: isOn(m) ? 'var(--text)' : 'var(--dim)' }, text: m.name }), W.keycap(getBind(m)));
        row.addEventListener('click', () => window.Core.captureBind(m, host, () => paintBoard()));
        row.addEventListener('contextmenu', (e) => { e.preventDefault(); window.Core.setBind(m, ''); paintBoard(); host.notify('Бинд «' + m.name + '» снят'); });
        row.style.cursor = 'pointer';
        box.append(row);
      });
      return box;
    }

    function paintAccount() {
      const a = LW.acc.list().find(x => x.name === LW.acc.active) || LW.acc.list()[0];
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px', height: '100%' } });
      if (!a) return box;
      box.append(
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px' } },
          h('span', { style: { width: '34px', height: '34px', borderRadius: '50%', background: 'var(--panel-2)', border: '1px solid var(--line-strong)', display: 'flex', alignItems: 'center', justifyContent: 'center' } }, h('span', { class: 'ic' })),
          h('div', { style: { minWidth: '0', display: 'flex', flexDirection: 'column', gap: '2px' } },
            h('b', { class: 'ellipsis', style: { fontWeight: '500', fontSize: '13px' }, text: a.name }),
            h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--faint)' }, text: a.kind + ' · ' + a.when }))));
      const btns = h('div', { style: { display: 'flex', gap: '6px', marginTop: 'auto' } });
      const sw = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: 'Сменить' });
      sw.addEventListener('click', () => {
        const list = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
        const paint = () => list.replaceChildren(...LW.acc.list().map(x => LW.accRow(host, x, () => { paint(); paintBoard(); })));
        paint();
        host.modal({ title: 'Аккаунты', width: 320, body: list });
      });
      const add = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: '+ Добавить' });
      add.addEventListener('click', () => LW.newAccModal(host, () => paintBoard()));
      btns.append(sw, add);
      box.append(btns);
      return box;
    }

    function paintConfig() {
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px', height: '100%' } });
      const c = LW.cfg.list().find(x => x.name === LW.cfg.active) || LW.cfg.list()[0];
      box.append(
        h('b', { class: 'ellipsis', style: { fontWeight: '500', fontSize: '13px' }, text: c ? c.name : 'Нет конфига' }),
        h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--faint)' }, text: c ? c.folder + ' · ' + c.on + ' мод. · ' + c.size + ' КБ' : '' }));
      const row = h('div', { style: { display: 'flex', gap: '6px', marginTop: 'auto' } });
      const load = h('button', { class: 'btn', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: 'Загрузить' });
      load.addEventListener('click', () => { if (c) { LW.cfg.load(c.id, host); paintBoard(); } });
      const save = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: 'Сохранить' });
      save.addEventListener('click', () => { if (c) LW.cfg.save(c.id); paintBoard(); host.notify('Конфиг «' + c.name + '» обновлён'); });
      const all = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, title: 'Все конфиги' }, iconEl('MORE', 14));
      all.addEventListener('click', () => { const lb = LW.cfgList(host, {}); host.modal({ title: 'Конфиги', width: 380, body: lb }); });
      row.append(load, save, all);
      box.append(row);
      return box;
    }

    function paintQuick() {
      const names = ['Sprint', 'FullBright', 'Zoom', 'FreeLook'];
      const box = h('div', { style: { display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '8px' } });
      names.forEach(n => {
        const m = window.Core.mod(n);
        if (!m) return;
        const on = isOn(m);
        const t = h('button', { type: 'button', style: {
          display: 'flex', alignItems: 'center', gap: '8px', height: '40px', padding: '0 10px', borderRadius: '6px', cursor: 'pointer',
          border: '1px solid ' + (on ? 'var(--accent)' : 'var(--line)'), background: on ? 'var(--panel-2)' : 'transparent', color: 'var(--text)',
          fontSize: '12px', fontWeight: '500', transition: 'border-color .14s, background .14s',
        } });
        t.append(h('span', { class: 'ic sm', style: { color: on ? 'var(--accent)' : 'var(--faint)' } }), h('span', { class: 'ellipsis', style: { flex: '1', textAlign: 'left' }, text: m.name }), h('span', { class: 'key', text: getBind(m) || '—' }));
        t.addEventListener('click', () => { toggle(m, host); paintBoard(); });
        box.append(t);
      });
      return box;
    }

    function paintThemes() {
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px', height: '100%' } });
      box.append(h('span', { class: 'mono', style: { fontSize: '10px', color: 'var(--faint)' }, text: 'нажми на тему — меню перекрасится' }));
      const grid = window.R.themeGrid(host, { cols: 2, h: '34px', gap: '8px', onChange: () => paintBoard() });
      const sc = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', overflowY: 'auto' } }, grid);
      box.append(sc);
      return box;
    }

    // ---------- paint
    function paintBoard() {
      board.replaceChildren();
      order.forEach(id => {
        const d = defs[id];
        board.append(card(id, d.title, d.icon, d.paint()));
      });
    }
    host.gui.append(board);
    paintBoard();
    host.reload = paintBoard;
    host.openModule = (m) => { if (m) { host.notify(m.name + ': настройки — в лаяутах B, C, D'); } };
  },
});
