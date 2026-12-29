/* E · Доска — борд из карточек-виджетов на сетке 12×8. Карточки не пересекаются,
   перетаскиваются за заголовок и меняются местами. */
window.LAYOUTS.push({
  id: 'e-board', letter: 'E', title: 'Доска',
  about: 'Экран-борд: что включено, материал интерфейса, тема, бинды, аккаунт, конфиг и быстрые переключатели — каждая область своей карточкой. Карточки можно тащить за заголовок и менять местами.',
  parts: [['E', 'доска 960×540'], ['C', 'карточки-области'], ['F', 'список включённых'], ['C', 'темы и материал'], ['D', 'аккаунт и конфиг']],
  meta: 'тяни карточку за заголовок — обмен местами<br>клик по модулю в «Включено» — выключить<br>клик по строке бинда — переназначить',
  mount(host) {
    const { h, W, D, iconEl, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const scrim = h('div', { class: 'scrim soft' });
    host.gui.append(scrim);

    // slots: [rowStart, rowSpan, colStart, colSpan] in a 8×12 grid; every cell belongs to one card
    const SLOTS = {
      on: [1, 5, 1, 5], material: [1, 5, 6, 4], themes: [1, 5, 10, 3],
      binds: [6, 3, 1, 4], account: [6, 3, 5, 3], config: [6, 3, 8, 3], quick: [6, 3, 11, 2],
    };
    let order = ['on', 'material', 'themes', 'binds', 'account', 'config', 'quick'];
    const pos = {}; // card id -> slot key
    order.forEach((id, i) => { pos[id] = Object.keys(SLOTS)[i]; });
    let dragId = null;

    const board = h('div', { style: {
      position: 'absolute', left: '16px', top: '16px', width: '928px', height: '508px', display: 'grid',
      gridTemplateColumns: 'repeat(12, 1fr)', gridTemplateRows: 'repeat(8, 1fr)', gap: '10px', zIndex: '5',
    } });

    const DEFS = {
      on: { title: 'Включено', icon: 'POWER', paint: paintOn },
      material: { title: 'Материал интерфейса', icon: 'LAYERS', paint: paintMaterial },
      themes: { title: 'Тема', icon: 'PALETTE', paint: paintThemes },
      binds: { title: 'Бинды', icon: 'KEYBOARD', paint: paintBinds },
      account: { title: 'Аккаунт', icon: 'USER', paint: paintAccount },
      config: { title: 'Конфиг', icon: 'FILE', paint: paintConfig },
      quick: { title: 'Быстро', icon: 'BOLT', paint: paintQuick },
    };

    function boardCard(id) {
      const d = DEFS[id];
      const [r, rs, c, cs] = SLOTS[pos[id]];
      const el = h('section', { 'aria-label': d.title, style: {
        gridRow: `${r} / span ${rs}`, gridColumn: `${c} / span ${cs}`, display: 'flex', flexDirection: 'column', minHeight: '0', minWidth: '0',
        background: 'var(--panel)', border: '1px solid var(--line)', borderRadius: '8px', overflow: 'hidden',
        boxShadow: '0 16px 36px -24px var(--shadow)', transition: 'border-color .14s, opacity .14s',
      } });
      const head = h('div', { style: {
        display: 'flex', alignItems: 'center', gap: '8px', height: '32px', flex: '0 0 auto', padding: '0 10px 0 12px',
        borderBottom: '1px solid var(--line)', cursor: 'grab', userSelect: 'none',
      } }, iconEl(d.icon, 12), h('b', { style: { fontWeight: '500', fontSize: '12px', flex: '1' }, text: d.title }));
      const body = h('div', { class: 'scroll', style: { flex: '1', minHeight: '0', minWidth: '0', overflowY: 'auto', padding: '8px 12px 12px' } }, d.paint());
      el.append(head, body);

      head.addEventListener('dragstart', (e) => { dragId = id; e.dataTransfer.effectAllowed = 'move'; try { e.dataTransfer.setData('text/plain', id); } catch (err) {} el.style.opacity = '.4'; });
      head.addEventListener('dragend', () => { dragId = null; el.style.opacity = '1'; });
      el.addEventListener('dragover', (e) => { if (dragId && dragId !== id) { e.preventDefault(); el.style.borderColor = 'var(--accent)'; } });
      el.addEventListener('dragleave', () => { el.style.borderColor = 'var(--line)'; });
      el.addEventListener('drop', (e) => {
        e.preventDefault(); el.style.borderColor = 'var(--line)';
        if (!dragId || dragId === id) return;
        const a = pos[dragId], b = pos[id];
        pos[dragId] = b; pos[id] = a;
        paintBoard();
        host.notify('«' + DEFS[dragId].title + '» и «' + DEFS[id].title + '» поменялись местами');
      });
      return el;
    }

    // ---------- painters -------------------------------------------------------------
    function paintOn() {
      const on = D.modules.filter(m => isOn(m) && m.name !== 'Interface');
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px', height: '100%', minHeight: '0' } });
      box.append(h('div', { style: { display: 'flex', alignItems: 'baseline', gap: '8px', flex: '0 0 auto' } },
        h('span', { style: { fontSize: '30px', fontWeight: '500', lineHeight: '1', letterSpacing: '-.02em' }, text: String(on.length) }),
        h('span', { style: { color: 'var(--faint)', fontSize: '12px' }, text: 'из ' + D.modules.length + ' модулей включено' })));
      const addBtn = h('button', { class: 'btn', type: 'button', style: { alignSelf: 'flex-start', flex: '0 0 auto' } }, '+ Включить модуль');
      addBtn.addEventListener('click', openPicker);
      box.append(addBtn);
      if (!on.length) {
        box.append(h('div', { style: { color: 'var(--faint)', fontSize: '12px', lineHeight: '1.5' }, text: 'Пока ничего не включено. Нажми «Включить модуль» или переключи что-нибудь в «Быстро».' }));
        return box;
      }
      const chips = h('div', { style: { display: 'flex', flexWrap: 'wrap', gap: '6px', alignContent: 'flex-start', overflowY: 'auto', minHeight: '0' } });
      on.forEach(m => {
        const chip = h('button', { class: 'chip', type: 'button', title: 'Клик — выключить', text: m.name });
        chip.style.background = 'var(--panel-2)'; chip.style.color = 'var(--text)'; chip.style.borderColor = 'var(--line-strong)';
        chip.addEventListener('click', () => { toggle(m, host, false); paintBoard(); });
        chips.append(chip);
      });
      box.append(chips);
      return box;
    }
    function openPicker() {
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '1px' } });
      const paint = () => {
        box.replaceChildren();
        D.modules.filter(m => !isOn(m)).forEach(m => {
          const row = h('button', { type: 'button', style: {
            display: 'flex', alignItems: 'center', gap: '10px', height: '30px', border: '0', borderRadius: '5px',
            background: 'transparent', color: 'var(--text)', cursor: 'pointer', padding: '0 8px', textAlign: 'left',
          } }, iconEl('LAYERS', 12), h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px' }, text: m.name }),
            h('span', { class: 'count', text: D.cats[m.cat] || m.cat }));
          row.addEventListener('mouseenter', () => row.style.background = 'var(--panel-2)');
          row.addEventListener('mouseleave', () => row.style.background = 'transparent');
          row.addEventListener('click', () => { toggle(m, host, true); close(); paintBoard(); });
          box.append(row);
        });
      };
      paint();
      const close = host.modal({ title: 'Включить модуль', width: 320, body: box });
    }

    function paintMaterial() {
      const m = LW.clientModule();
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px' } });
      if (!m) return box;
      ['Материал меню', 'Сила размытия', 'Преломление', 'Ширина кромки'].forEach(n => {
        const s = m.settings.find(x => x.n === n);
        if (!s) return;
        if (s.t === 'mode') {
          box.append(h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } },
            h('span', { style: { fontSize: '12px', color: 'var(--dim)', flex: '1' }, text: s.n }), W.modeCycle(s, m)));
        } else if (s.t === 'num') {
          const row = W.settingRow(m, s, { stacked: true });
          box.append(row);
        }
      });
      return box;
    }

    function paintThemes() {
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px', minHeight: '0' } });
      box.append(h('span', { style: { fontSize: '11px', color: 'var(--faint)', lineHeight: '1.4' }, text: 'Клик по теме — меню перекрасится.' }));
      box.append(window.R.themeStrip(host, { rows: 2 }));
      return box;
    }

    function paintBinds() {
      const bound = D.modules.filter(m => getBind(m));
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '1px' } });
      if (!bound.length) box.append(h('div', { style: { color: 'var(--faint)', fontSize: '11px', lineHeight: '1.5' }, text: 'Биндов нет.' }));
      bound.forEach(m => {
        const row = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: '27px', flex: '0 0 auto', cursor: 'pointer' } },
          h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px', color: isOn(m) ? 'var(--text)' : 'var(--dim)' }, text: m.name }), W.keycap(getBind(m)));
        row.addEventListener('click', () => window.Core.captureBind(m, host, () => paintBoard()));
        row.addEventListener('contextmenu', (e) => { e.preventDefault(); window.Core.setBind(m, ''); paintBoard(); host.notify('Бинд «' + m.name + '» снят'); });
        box.append(row);
      });
      return box;
    }

    function paintAccount() {
      const a = LW.acc.list().find(x => x.name === LW.acc.active) || LW.acc.list()[0];
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '10px', height: '100%', minHeight: '0' } });
      if (!a) return box;
      box.append(h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', flex: '0 0 auto' } },
        h('span', { style: { width: '32px', height: '32px', borderRadius: '50%', background: 'var(--panel-2)', border: '1px solid var(--line-strong)', display: 'flex', alignItems: 'center', justifyContent: 'center', flex: '0 0 auto' } }, iconEl('USER', 14)),
        h('div', { style: { minWidth: '0', display: 'flex', flexDirection: 'column', gap: '1px' } },
          h('b', { class: 'ellipsis', style: { fontWeight: '500', fontSize: '13px' }, text: a.name }),
          h('span', { class: 'mono ellipsis', style: { fontSize: '10px', color: 'var(--faint)' }, text: a.kind + ' · ' + a.when }))));
      const btns = h('div', { style: { display: 'flex', gap: '6px', marginTop: 'auto', flex: '0 0 auto' } });
      const sw = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: 'Сменить' });
      sw.addEventListener('click', () => {
        const list = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
        const paint = () => list.replaceChildren(...LW.acc.list().map(x => LW.accRow(host, x, () => { paint(); })));
        paint();
        const close = host.modal({ title: 'Аккаунты', width: 320, body: list });
      });
      const add = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: '+ Добавить' });
      add.addEventListener('click', () => LW.newAccModal(host, () => paintBoard()));
      btns.append(sw, add);
      box.append(btns);
      return box;
    }

    function paintConfig() {
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px', height: '100%', minHeight: '0' } });
      const c = LW.cfg.list().find(x => x.name === LW.cfg.active) || LW.cfg.list()[0];
      box.append(
        h('b', { class: 'ellipsis', style: { fontWeight: '500', fontSize: '13px' }, text: c ? c.name : 'Нет конфига' }),
        h('span', { class: 'mono ellipsis', style: { fontSize: '10px', color: 'var(--faint)' }, text: c ? c.folder + ' · ' + c.on + ' мод. · ' + c.size + ' КБ' : '' }));
      const row = h('div', { style: { display: 'flex', gap: '6px', marginTop: 'auto', flex: '0 0 auto' } });
      const load = h('button', { class: 'btn', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: 'Загрузить' });
      load.addEventListener('click', () => { if (c) { LW.cfg.load(c.id, host); paintBoard(); } });
      const save = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 8px', fontSize: '11px' }, text: 'Сохранить' });
      save.addEventListener('click', () => { if (c) LW.cfg.save(c.id); paintBoard(); host.notify('Конфиг «' + c.name + '» обновлён'); });
      const all = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', width: '26px', padding: '0' }, title: 'Все конфиги' }, iconEl('MORE', 14));
      all.addEventListener('click', () => { const lb = LW.cfgList(host, {}); host.modal({ title: 'Конфиги', width: 380, body: lb }); });
      row.append(load, save, all);
      box.append(row);
      return box;
    }

    function paintQuick() {
      const names = ['Sprint', 'FullBright', 'Zoom', 'FreeLook'];
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '6px' } });
      names.forEach(n => {
        const m = window.Core.mod(n);
        if (!m) return;
        const on = isOn(m);
        const t = h('button', { type: 'button', style: {
          display: 'flex', alignItems: 'center', gap: '8px', height: '32px', flex: '0 0 auto', padding: '0 8px', borderRadius: '6px', cursor: 'pointer',
          border: '1px solid ' + (on ? 'var(--accent)' : 'var(--line)'), background: on ? 'var(--panel-2)' : 'transparent', color: 'var(--text)',
          fontSize: '11px', fontWeight: '500', transition: 'border-color .14s, background .14s',
        } });
        t.append(h('span', { class: 'ic sm', style: { color: on ? 'var(--accent)' : 'var(--faint)' } }), h('span', { class: 'ellipsis', style: { flex: '1', textAlign: 'left' }, text: m.name }), W.keycap(getBind(m) || '—'));
        t.addEventListener('click', () => { toggle(m, host); paintBoard(); });
        box.append(t);
      });
      return box;
    }

    function paintBoard() {
      board.replaceChildren();
      order.forEach(id => board.append(boardCard(id)));
    }
    host.gui.append(board);
    paintBoard();
    host.reload = paintBoard;
    host.openModule = (m) => { if (m) host.notify(m.name + ' — настройки в лаяутах B, D, I, F'); };
  },
});
