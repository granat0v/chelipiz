/* C · Палитра — командная палитра: сверху одно большое поле, ниже плоский список-результат.
   Interaction model: type + ↑ ↓ + Enter, like a launcher. No mouse needed. */
window.LAYOUTS.push({
  id: 'c-palette', letter: 'C', title: 'Палитра',
  about: 'Как лаунчер: одно поле ввода, под ним список всего, что можно сделать — включить модуль, загрузить конфиг, сменить тему. Работает с клавиатуры: печатай, стрелки, Enter.',
  parts: [['D', 'окно-палитра 560×?'], ['D', 'поле поиска'], ['F', 'плоский список результатов'], ['D', 'подсказки клавиш'], ['U', 'подтверждение ПКМ']],
  meta: '↑ ↓ — выбор · Enter — действие<br>Tab — дополнительное действие (настройки, бинд)<br>Esc — закрыть',
  mount(host) {
    const { h, W, D, iconEl, ic, toggle, isOn, getBind } = window.Core;
    const { LW } = window;
    const state = { query: '', index: 0, results: [], preview: null };

    const scrim = h('div', { class: 'scrim' });
    host.gui.append(scrim);

    const panel = h('div', { style: {
      position: 'absolute', left: '148px', top: '64px', width: '520px', display: 'flex', flexDirection: 'column',
      background: 'var(--panel)', border: '1px solid var(--line-strong)', borderRadius: '10px', overflow: 'hidden',
      boxShadow: '0 40px 90px -30px var(--shadow)', zIndex: '5',
    } });
    const input = h('input', { type: 'text', placeholder: 'Что включить или открыть?', autocomplete: 'off', spellcheck: 'false', 'aria-label': 'Команда',
      style: { flex: '1', background: 'none', border: '0', outline: '0', color: 'var(--text)', font: '400 15px/1 "Plex Sans", sans-serif', height: '48px' } });
    const field = h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', padding: '0 16px', borderBottom: '1px solid var(--line)' } },
      iconEl('SEARCH', 16), input, h('span', { class: 'key', text: 'Esc' }));
    const listEl = h('div', { class: 'scroll', style: { maxHeight: '300px', overflowY: 'auto', padding: '6px' } });
    const help = h('div', { style: { display: 'flex', alignItems: 'center', gap: '14px', height: '30px', padding: '0 16px', borderTop: '1px solid var(--line)', color: 'var(--faint)', fontSize: '10px', fontFamily: '"Plex Mono", monospace' } });
    panel.append(field, listEl, help);
    host.gui.append(panel);
    host.focusSearch = () => input.focus();

    // ---------- actions model
    const CAT_WORD = { COMBAT: 'Бой', MOVEMENT: 'Движение', VISUALS: 'Визуал', PLAYER: 'Игрок', CLIENT: 'Клиент' };
    const NAV = [
      { id: 'nav-configs', label: 'Конфиги', group: 'Перейти', page: 'configs', run: () => window.R.pagesModal(host, 'configs') },
      { id: 'nav-themes', label: 'Темы', group: 'Перейти', page: 'themes', run: () => window.R.pagesModal(host, 'themes') },
      { id: 'nav-accounts', label: 'Аккаунты', group: 'Перейти', page: 'accounts', run: () => window.R.pagesModal(host, 'accounts') },
      { id: 'nav-settings', label: 'Настройки', group: 'Перейти', page: 'settings', run: () => window.R.pagesModal(host, 'settings') },
      { id: 'nav-binds', label: 'Бинды', group: 'Перейти', page: 'binds', run: () => window.R.pagesModal(host, 'binds') },
    ];

    function buildResults() {
      const q = state.query.trim().toLowerCase();
      const out = [];
      const mods = D.modules.filter(m => window.Core.showInList(m));
      const hit = (m) => !q || m.name.toLowerCase().includes(q) || m.desc.toLowerCase().includes(q) || (CAT_WORD[m.cat] || '').toLowerCase().includes(q);
      const toggles = mods.filter(hit);
      if (!q) {
        // default: running modules first, then quick picks
        toggles.filter(m => isOn(m)).forEach(m => out.push(action('Выключить', m)));
        toggles.filter(m => !isOn(m)).slice(0, 6).forEach(m => out.push(action('Включить', m)));
      } else {
        toggles.forEach(m => out.push(action(isOn(m) ? 'Выключить' : 'Включить', m)));
        // setting-level matches
        mods.forEach(m => {
          if (!hit(m)) m.settings.forEach(s => {
            if (s.n.toLowerCase().includes(q)) out.push({ id: 'set-' + m.name + '-' + s.n, kind: 'set', label: 'Настройка', text: s.n, mod: m, group: 'Настройки', run: () => { state.preview = { m, s }; paintPreview(); } });
          });
        });
        NAV.filter(n => n.label.toLowerCase().includes(q)).forEach(n => out.push(Object.assign({ kind: 'nav', text: n.label, icon: 'SETTINGS' }, n)));
        D.themes.filter(t => t.name.toLowerCase().includes(q)).slice(0, 4).forEach(t => {
          const idx = D.themes.indexOf(t);
          out.push({ id: 'theme-' + t.name, kind: 'theme', label: 'Тема', text: t.name, icon: 'PALETTE', group: 'Темы', run: () => { host.setTheme(idx); host.notify('Тема: ' + t.name); } });
        });
        LW.cfg.list().filter(c => c.name.toLowerCase().includes(q)).forEach(c => {
          out.push({ id: 'cfg-' + c.id, kind: 'cfg', label: 'Конфиг', text: c.name, icon: 'FILE', group: 'Конфиги', run: () => { LW.cfg.load(c.id, host); host.notify('Конфиг «' + c.name + '» загружен'); } });
        });
      }
      return out.slice(0, 40);
    }
    function action(verb, m) {
      return {
        id: 'mod-' + m.name, kind: 'mod', mod: m, verb, text: m.name, hint: m.desc,
        icon: 'LAYERS', group: CAT_WORD[m.cat] || m.cat,
        run: () => { toggle(m, host); host.notify(m.name + (isOn(m) ? ' включён' : ' выключен')); },
        alt: () => { state.preview = { m, s: null }; paintPreview(); },
      };
    }

    function paintList() {
      state.results = buildResults();
      if (state.index >= state.results.length) state.index = Math.max(0, state.results.length - 1);
      listEl.replaceChildren();
      if (!state.results.length) {
        listEl.append(h('div', { style: { padding: '18px 10px', color: 'var(--faint)', fontSize: '12px' }, text: 'Ничего не нашлось. Попробуй «esp», «тема», «конфиг» или название модуля.' }));
      }
      let lastGroup = null;
      state.results.forEach((r, i) => {
        if (r.group !== lastGroup) {
          lastGroup = r.group;
          listEl.append(h('div', { style: { padding: '8px 10px 4px', color: 'var(--faint)', fontSize: '10px', fontFamily: '"Plex Mono", monospace' }, text: r.group || '' }));
        }
        const on = i === state.index;
        const row = h('div', { role: 'option', 'aria-selected': String(on), style: {
          display: 'flex', alignItems: 'center', gap: '10px', minHeight: '40px', padding: '6px 10px', borderRadius: '6px', cursor: 'pointer',
          background: on ? 'var(--panel-2)' : 'transparent', transition: 'background .12s',
        } });
        row.append(iconEl(r.icon || 'LAYERS', 14));
        if (r.kind === 'mod') {
          row.append(h('div', { style: { flex: '1', minWidth: '0', display: 'flex', flexDirection: 'column', gap: '1px' } },
            h('span', { class: 'ellipsis', style: { fontWeight: '500', fontSize: '13px' }, text: r.mod.name }),
            h('span', { class: 'ellipsis', style: { color: 'var(--faint)', fontSize: '11px' }, text: r.mod.desc })));
          if (getBind(r.mod)) row.append(W.keycap(getBind(r.mod)));
          row.append(h('span', { class: 'count', style: { color: isOn(r.mod) ? 'var(--good)' : 'var(--faint)' }, text: r.verb }));
        } else {
          const lab = h('span', { style: { fontWeight: '500', fontSize: '13px', flex: '1' }, text: r.text });
          row.append(lab);
          if (r.kind === 'set') row.append(h('span', { class: 'count', text: r.mod.name }));
          if (r.kind === 'theme') row.append(h('span', { class: 'count', text: r.hint || '' }));
          row.append(h('span', { class: 'count', text: r.label }));
        }
        row.addEventListener('mousemove', () => { if (state.index !== i) { state.index = i; paintList(); } });
        row.addEventListener('click', () => run(r, false));
        row.addEventListener('contextmenu', (e) => { e.preventDefault(); e.stopPropagation(); run(r, true); });
        listEl.append(row);
      });
      const cur = state.results[state.index];
      help.innerHTML = '';
      help.append(
        h('span', { text: '↑↓ выбор' }),
        h('span', { text: 'Enter — основное' }),
        h('span', { text: 'Tab или ПКМ — свойства' }),
        h('span', { style: { marginLeft: 'auto', color: 'var(--dim)' }, text: cur ? cur.verb || cur.label : '' }));
    }

    function run(r, alt) {
      if (!r) return;
      if (alt && r.alt) return r.alt();
      if (alt && r.kind === 'mod') { state.preview = { m: r.mod, s: null }; return paintPreview(); }
      r.run && r.run();
      paintList();
    }

    // tab cycles in the palette opens module properties modal
    input.addEventListener('keydown', (e) => {
      if (e.key === 'ArrowDown') { e.preventDefault(); state.index = Math.min(state.results.length - 1, state.index + 1); paintList(); }
      else if (e.key === 'ArrowUp') { e.preventDefault(); state.index = Math.max(0, state.index - 1); paintList(); }
      else if (e.key === 'Enter') { e.preventDefault(); const r = state.results[state.index]; if (r) run(r, false); }
      else if (e.key === 'Tab') { e.preventDefault(); const r = state.results[state.index]; if (r) { if (r.kind === 'mod') { state.preview = { m: r.mod, s: null }; paintPreview(); } else run(r, true); } }
      e.stopPropagation();
    });
    input.addEventListener('input', () => { state.query = input.value; state.index = 0; paintList(); });

    // ---------- properties panel (next to the palette)
    function paintPreview() {
      if (host._pv) { host._pv.close(); host._pv = null; }
      if (!state.preview) return;
      const m = state.preview.m;
      const body = h('div', { class: 'scroll', style: { flex: '1', padding: '4px 16px 12px', overflowY: 'auto', minHeight: '0' } },
        h('div', { style: { color: 'var(--dim)', fontSize: '11px', lineHeight: '1.5', padding: '10px 0 4px' }, text: m.desc }),
        W.settings(m, { modeChips: true, stacked: true }));
      host._pv = host.win({ title: m.name, icon: ic('ic'), x: 684, y: 64, w: 264, h: 380, bodyEl: body,
        headExtra: W.switchEl(isOn(m), (v) => { toggle(m, host, v); paintList(); paintPreview(); }), onClose: () => { host._pv = null; } });
    }

    paintList();
    setTimeout(() => { input.focus(); }, 0);
    host.reload = () => paintList();
  },
});
