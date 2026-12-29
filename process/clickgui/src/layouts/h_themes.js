/* H · Студия — редактор темы: слева выбор готовой темы и карточка «превью», справа имена цветовых слотов,
   снизу ползунки-микшер. Ползунок красит превью и всё меню сразу. */
window.LAYOUTS.push({
  id: 'h-studio', letter: 'H', title: 'Студия',
  about: 'Редактор темы: готовые темы списком, большое превью из своего же интерфейса и ползунки для цвета фона, текста и двух акцентов. Крутишь ползунок — меняется всё меню вокруг.',
  parts: [['E', 'окно 900×508'], ['C', 'список готовых тем'], ['F', 'превью на своём UI'], ['D', 'ползунки цвета'], ['B', 'сохранение своей темы']],
  meta: 'клик по теме — применить<br>ползунок — покрасить вживую<br>«Сохранить тему» — в список',
  mount(host) {
    const { h, D, iconEl, icon, ic } = window.Core;
    const { LW } = window;
    const scrim = h('div', { class: 'scrim soft' });
    host.gui.append(scrim);

    const state = { query: '', filter: 'all', active: host.getTheme() };
    const custom = [];   // saved custom themes

    function hexToRgb(x) { x = String(x).replace('#', ''); return [0, 2, 4].map(i => parseInt(x.slice(i, i + 2), 16) || 0); }
    function rgbToHex(c) { return '#' + c.map(v => Math.max(0, Math.min(255, Math.round(v))).toString(16).padStart(2, '0')).join(''); }
    function mix(a, b, k) { const A = hexToRgb(a), B = hexToRgb(b); return rgbToHex(A.map((v, i) => v * k + B[i] * (1 - k))); }

    const win = h('div', { style: {
      position: 'absolute', left: '30px', top: '16px', width: '900px', height: '508px', display: 'flex', flexDirection: 'column',
      background: 'var(--panel)', border: '1px solid var(--line-strong)', borderRadius: '8px', overflow: 'hidden',
      boxShadow: '0 30px 80px -30px var(--shadow)', zIndex: '5',
    } });
    const body = h('div', { style: { flex: '1', minHeight: '0', display: 'flex' } });
    win.append(
      h('div', { style: { display: 'flex', alignItems: 'center', gap: '12px', height: '46px', flex: '0 0 auto', padding: '0 16px', borderBottom: '1px solid var(--line)' } },
        h('span', { class: 'ic lg', style: { background: 'var(--accent)' } }),
        h('b', { style: { fontSize: '14px', fontWeight: '500' }, text: 'Студия темы' }),
        h('span', { class: 'count', text: 'тема применяется сразу' }),
        h('button', { class: 'btn', type: 'button', style: { marginLeft: 'auto', height: '28px' }, onClick: () => openSave() }, 'Сохранить тему')),
      body);
    host.gui.append(win);

    // ---------- left: theme list
    function themeList() {
      const listEl = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
      const paint = () => {
        listEl.replaceChildren();
        const q = state.query.trim().toLowerCase();
        D.themes.concat(custom).forEach((t) => {
          if (q && !t.name.toLowerCase().includes(q)) return;
          if (state.filter === 'dark' && !t.dark) return;
          if (state.filter === 'light' && t.dark) return;
          const on = t.name === state.active;
          const row = h('button', { type: 'button', style: {
            display: 'flex', alignItems: 'center', gap: '9px', height: '34px', padding: '0 8px', border: '1px solid transparent', borderRadius: '5px',
            background: on ? 'var(--panel-2)' : 'transparent', cursor: 'pointer', textAlign: 'left', color: on ? 'var(--text)' : 'var(--dim)',
          } });
          const sw = h('span', { style: { display: 'flex', gap: '2px', flex: '0 0 auto' } });
          [t.bg, t.a1, t.a2].forEach(col => sw.append(h('span', { style: { width: '10px', height: '16px', borderRadius: '2px', background: col, border: '1px solid var(--line)' } })));
          row.append(sw, h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px', fontWeight: '500' }, text: t.name }),
            h('span', { class: 'mono', style: { fontSize: '9px', color: 'var(--faint)' }, text: t.dark ? 'тём' : 'свет' }));
          row.addEventListener('click', () => { state.active = t.name; applyStandalone(t); paint(); paintPreview(); });
          listEl.append(row);
        });
        if (!listEl.children.length) listEl.append(h('div', { style: { padding: '16px 8px', color: 'var(--faint)', fontSize: '12px' }, text: 'Ничего не нашлось.' }));
      };
      paint();
      return { el: listEl, paint };
    }
    const list = themeList();

    const search = h('div', { class: 'field', style: { height: '28px', marginBottom: '8px' } }, iconEl('SEARCH', 12),
      h('input', { type: 'search', placeholder: 'Найти тему', 'aria-label': 'Поиск темы' }));
    search.querySelector('input').addEventListener('input', (e) => { state.query = e.target.value; list.paint(); });

    const seg = h('div', { style: { display: 'flex', gap: '4px', marginBottom: '8px' } });
    [['all', 'Все'], ['dark', 'Тёмные'], ['light', 'Светлые']].forEach(([id, label]) => {
      const b = h('button', { class: 'chip' + (id === 'all' ? ' on' : ''), type: 'button', text: label });
      b.addEventListener('click', () => {
        state.filter = id; seg.querySelectorAll('.chip').forEach(x => x.classList.remove('on')); b.classList.add('on');
        list.paint();
      });
      seg.append(b);
    });

    const left = h('div', { style: { width: '218px', flex: '0 0 auto', borderRight: '1px solid var(--line)', padding: '12px 12px 0', display: 'flex', flexDirection: 'column', minHeight: '0' } },
      search, seg, h('div', { class: 'scroll', style: { flex: '1', overflowY: 'auto', paddingBottom: '10px' } }, list.el));

    // ---------- right: preview + mixers
    const preview = h('div', { style: { flex: '1', minHeight: '0', display: 'flex', flexDirection: 'column', padding: '14px 16px' } });
    body.append(left, preview);

    const sliders = {};
    function slot(label, key) {
      const s = { label, key };
      const valEl = h('span', { style: { fontFamily: '"Plex Mono", monospace', fontSize: '10px', color: 'var(--faint)', minWidth: '56px', textAlign: 'right' } });
      const inp = h('input', { class: 'range', type: 'range', min: 0, max: 100, step: 1, value: '100', 'aria-label': label });
      inp.style.setProperty('--p', '100%');
      inp.addEventListener('input', () => {
        state[key] = Number(inp.value);
        applyMix();
        valEl.textContent = state[key] + '%';
        paintPreview();
      });
      s.valEl = valEl; s.inp = inp;
      return h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px', height: '30px' } },
        h('span', { style: { fontSize: '12px', color: 'var(--dim)', width: '112px', flex: '0 0 auto' }, text: label }), inp, valEl);
    }

    // slider model: all sliders are positions inside the active theme's two-color ramp
    function applyMix() {
      const base = D.themes.find(t => t.name === state.active) || D.themes[0];
      const text = mix(base.text, base.a2, 1 - state.text / 100);
      const accent = mix(base.a1, base.text, 1 - state.a1 / 100);
      const accent2 = mix(base.a2, base.bg, 1 - state.a2 / 100);
      const el = host.screen;
      el.style.setProperty('--bg', base.bg);
      el.style.setProperty('--panel', base.bg);
      el.style.setProperty('--text', text);
      el.style.setProperty('--dim', mix(text, base.bg, 0.62));
      el.style.setProperty('--faint', mix(text, base.bg, 0.4));
      el.style.setProperty('--accent', accent);
      el.style.setProperty('--accent-2', accent2);
      el.style.setProperty('--line', mix(text, base.bg, 0.16));
      el.style.setProperty('--line-strong', mix(text, base.bg, 0.3));
      el.style.setProperty('--panel-2', mix(base.bg, text, 0.06));
      el.style.setProperty('--well', mix(base.bg, text, 0.03));
    }
    function applyStandalone(t) {
      // cancel any live mix and hand the theme back to the app
      const idx = D.themes.indexOf(t);
      if (idx >= 0) host.setTheme(idx);
      else {
        // custom theme: apply tokens directly & sync the app's current theme id is not possible -> keep on screen
        const el = host.screen;
        el.classList.toggle('light', !t.dark);
        el.style.setProperty('--bg', t.bg); el.style.setProperty('--panel', t.bg); el.style.setProperty('--panel-2', mix(t.bg, t.text, 0.06));
        el.style.setProperty('--well', mix(t.bg, t.text, 0.03)); el.style.setProperty('--text', t.text);
        el.style.setProperty('--accent', t.a1); el.style.setProperty('--accent-2', t.a2);
        el.style.setProperty('--dim', mix(t.text, t.bg, 0.62)); el.style.setProperty('--faint', mix(t.text, t.bg, 0.4));
        el.style.setProperty('--line', mix(t.text, t.bg, 0.16)); el.style.setProperty('--line-strong', mix(t.text, t.bg, 0.3));
      }
      const base = D.themes.find(x => x.name === state.active) || D.themes[0];
      state.bg = 100; state.text = 100; state.a1 = 100; state.a2 = 100;
      Object.values(sliders).forEach(s => { s.inp.value = 100; s.inp.style.setProperty('--p', '100%'); s.valEl.textContent = '100%'; });
    }

    function paintPreview() {
      preview.replaceChildren();
      const t = D.themes.find(x => x.name === state.active) || D.themes[0];
      const head = h('div', { style: { display: 'flex', alignItems: 'center', gap: '10px' } },
        h('b', { style: { fontSize: '13px', fontWeight: '500', flex: '1' }, text: t.name }),
        h('span', { class: 'count', text: t.dark ? 'тёмная тема' : 'светлая тема' }),
        h('span', { class: 'count', text: 'готовых тем: ' + (D.themes.length + custom.length) }));

      // mock window that uses the app's own tokens
      const mock = h('div', { style: {
        marginTop: '12px', height: '188px', flex: '0 0 auto', display: 'flex', overflow: 'hidden',
        background: 'var(--bg)', border: '1px solid var(--line)', borderRadius: '6px',
      } });
      const side = h('div', { style: { width: '96px', borderRight: '1px solid var(--line)', padding: '10px 8px', display: 'flex', flexDirection: 'column', gap: '4px' } });
      ['esp', 'chams', 'trails', 'zoom'].forEach((n, i) => side.append(h('div', { style: {
        height: '26px', borderRadius: '4px', padding: '0 8px', display: 'flex', alignItems: 'center', gap: '6px',
        background: i === 0 ? 'var(--panel-2)' : 'transparent', color: i === 0 ? 'var(--text)' : 'var(--dim)', fontSize: '11px', fontWeight: '500',
      } }, h('span', { class: 'ic sm', style: { color: i === 0 ? 'var(--accent)' : 'var(--faint)' } }), n)));
      const main = h('div', { style: { flex: '1', padding: '10px 12px', display: 'flex', flexDirection: 'column', gap: '8px', minWidth: '0' } });
      const field = h('div', { class: 'field', style: { height: '26px' } }, iconEl('SEARCH', 12), h('span', { style: { color: 'var(--faint)', fontSize: '11px' }, text: 'Поиск по модулям' }));
      const card = h('div', { style: { flex: '1', padding: '10px 12px', background: 'var(--panel-2)', borderRadius: '6px', display: 'flex', flexDirection: 'column', gap: '8px' } });
      card.append(
        h('div', { style: { display: 'flex', justifyContent: 'space-between', alignItems: 'center' } },
          h('span', { style: { fontWeight: '500', fontSize: '12px' }, text: 'ESP' }), h('span', { class: 'sw on', style: { pointerEvents: 'none' } }, h('i'))),
        (() => { const r = h('input', { class: 'range', type: 'range', min: 0, max: 100, value: 64, 'aria-label': 'Дальность' });
          r.style.setProperty('--p', '64%'); r.style.pointerEvents = 'none'; return h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } }, h('span', { style: { fontSize: '11px', color: 'var(--dim)' }, text: 'Дальность' }), r); })(),
        h('div', { style: { display: 'flex', gap: '6px' } },
          h('button', { class: 'btn on', type: 'button', style: { height: '24px', padding: '0 10px', pointerEvents: 'none' } }, 'Готово'),
          h('button', { class: 'btn', type: 'button', style: { height: '24px', padding: '0 10px', pointerEvents: 'none' } }, 'Плитка'),
          h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', padding: '0 10px', pointerEvents: 'none' } }, 'Сброс')));
      main.append(field, card);
      mock.append(side, main);

      // mixers
      const mixer = h('div', { style: { marginTop: '14px', paddingTop: '10px', borderTop: '1px solid var(--line)', flex: '1', minHeight: '0' } },
        h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', marginBottom: '6px' } },
          h('b', { style: { fontWeight: '500', fontSize: '12px' }, text: 'Подстроить цвета' }),
          h('span', { class: 'count', text: '100% — как в теме' })));
      if (!sliders.bg) {
        sliders.bg = slot('Текст', 'text'); sliders.a1 = slot('Акцент', 'a1'); sliders.a2 = slot('Второй цвет', 'a2');
      }
      mixer.append(sliders.bg, sliders.a1, sliders.a2);
      mixer.append(h('div', { style: { marginTop: '6px', color: 'var(--faint)', fontSize: '11px', lineHeight: '1.5' },
        text: 'Подстроенные цвета держатся, пока открыта студия. Нажми «Сохранить тему», чтобы положить их в список.' }));

      preview.append(head, mock, mixer);
    }

    function openSave() {
      const t = D.themes.find(x => x.name === state.active) || D.themes[0];
      const inp = h('input', { class: 'field', style: { width: '100%', padding: '0 10px' }, value: t.name + ' — своя' });
      const close = host.modal({ title: 'Сохранить тему', width: 320, body: inp, actions: [
        { label: 'Отмена', action: () => close() },
        { label: 'Сохранить', primary: true, action: () => {
          const text = mix(t.text, t.a2, 1 - (state.text || 100) / 100);
          const accent = mix(t.a1, t.text, 1 - (state.a1 || 100) / 100);
          const accent2 = mix(t.a2, t.bg, 1 - (state.a2 || 100) / 100);
          const nt = { name: inp.value.trim() || 'Своя тема', dark: t.dark, bg: t.bg, text, a1: accent, a2: accent2 };
          custom.push(nt); state.active = nt.name; close(); applyStandalone(nt); list.paint(); paintPreview();
          host.notify('Тема «' + nt.name + '» добавлена в список');
        } } ] });
      setTimeout(() => { inp.focus(); inp.select(); }, 30);
    }

    // init slider state & preview
    state.text = 100; state.a1 = 100; state.a2 = 100;
    list.paint(); paintPreview();
    host.reload = () => { list.paint(); paintPreview(); };
  },
});
