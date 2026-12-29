/* Zombie ClickGUI lab — small render helpers reused by multiple layouts:
   configs / themes / accounts / client settings as embeddable blocks. */
(() => {
  const { h, D, iconEl, ic } = window.Core;
  const R = (window.R = {});
  const { LW } = window;

  function hex2rgb(x) { x = String(x || '').replace('#', ''); return [0, 2, 4].map(i => parseInt(x.slice(i, i + 2), 16) || 0); }
  R.rgbToHex = (c) => '#' + c.map(v => Math.max(0, Math.min(255, Math.round(v))).toString(16).padStart(2, '0')).join('');
  R.mix = (a, b, k) => { const A = hex2rgb(a), B = hex2rgb(b); return R.rgbToHex(A.map((v, i) => v * k + B[i] * (1 - k))); };

  /** Theme cards grid. Applies via host.setTheme; returns element with refresh(). */
  R.themeGrid = (host, opts = {}) => {
    const wrap = h('div', { style: { display: 'grid', gridTemplateColumns: `repeat(${opts.cols || 5}, 1fr)`, gap: opts.gap || '10px' } });
    const paint = () => {
      wrap.replaceChildren();
      const q = (opts.query || '').trim().toLowerCase();
      D.themes.concat(opts.custom || []).forEach((t, i) => {
        if (q && !t.name.toLowerCase().includes(q)) return;
        const on = t.name === host.getTheme();
        const card = h('button', { type: 'button', title: t.name, style: {
          display: 'flex', flexDirection: 'column', gap: '6px', padding: '5px', textAlign: 'left', cursor: 'pointer',
          border: '1px solid ' + (on ? 'var(--accent)' : 'var(--line)'), borderRadius: '6px', background: 'var(--panel)',
        } });
        const prev = h('div', { style: { height: opts.h || '46px', borderRadius: '4px', background: t.bg, position: 'relative', overflow: 'hidden', border: '1px solid var(--line)' } });
        prev.innerHTML = `<span style="position:absolute;left:7px;top:7px;width:46%;height:4px;border-radius:2px;background:${t.text};opacity:.85"></span>
          <span style="position:absolute;left:7px;top:15px;width:62%;height:3px;border-radius:2px;background:${t.a2};opacity:.7"></span>
          <span style="position:absolute;left:7px;bottom:7px;width:18px;height:10px;border-radius:3px;background:${t.a1}"></span>
          <span style="position:absolute;right:7px;bottom:7px;width:14px;height:8px;border-radius:4px;background:${t.a1};opacity:.5"></span>`;
        card.append(prev, h('div', { style: { display: 'flex', alignItems: 'center', gap: '5px', padding: '0 1px 1px' } },
          h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '10px', fontWeight: '500', textAlign: 'left' }, text: t.name }),
          h('span', { class: 'mono', style: { fontSize: '8px', color: on ? 'var(--accent)' : 'var(--faint)' }, text: on ? '✓' : (t.dark ? 'тём' : 'свет') })));
        card.addEventListener('click', () => { const idx = D.themes.indexOf(t); if (idx >= 0) host.setTheme(idx); else opts.onCustom && opts.onCustom(t); paint(); opts.onChange && opts.onChange(); });
        wrap.append(card);
      });
      if (!wrap.children.length) wrap.append(h('div', { style: { padding: '16px 4px', color: 'var(--faint)', fontSize: '12px', gridColumn: '1 / -1' }, text: 'Ничего не нашлось.' }));
    };
    paint();
    wrap.refresh = paint;
    return wrap;
  };

  /** Compact theme strip: how many themes fit, rest in a "все темы" modal. */
  R.themeStrip = (host, opts = {}) => {
    const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px', minHeight: '0' } });
    const grid = h('div', { style: { display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '6px' } });
    const slots = (opts.rows || 2) * 2;
    const paint = () => {
      grid.replaceChildren();
      D.themes.slice(0, slots).forEach((t, i) => {
        const on = t.name === host.getTheme();
        const card = h('button', { type: 'button', title: t.name, style: {
          height: '30px', padding: '0 7px', display: 'flex', alignItems: 'center', gap: '6px', textAlign: 'left', cursor: 'pointer',
          border: '1px solid ' + (on ? 'var(--accent)' : 'var(--line)'), borderRadius: '5px', background: t.bg, color: t.text, fontSize: '10px', fontWeight: '500',
        } }, h('span', { style: { width: '7px', height: '14px', borderRadius: '2px', background: t.a1, flex: '0 0 auto' } }),
          h('span', { class: 'ellipsis', style: { flex: '1' }, text: t.name }));
        card.addEventListener('click', () => { host.setTheme(i); paint(); host.notify('Тема: ' + t.name); });
        grid.append(card);
      });
    };
    paint();
    const more = h('button', { class: 'btn ghost', type: 'button', style: { height: '24px', fontSize: '11px', alignSelf: 'flex-start' } }, 'Все ' + D.themes.length + ' тем…');
    more.addEventListener('click', () => {
      const g = R.themeGrid(host, { cols: 4, h: '36px', gap: '8px', onChange: () => { paint(); } });
      const close = host.modal({ title: 'Темы', width: 460, body: g });
    });
    box.append(grid, more);
    return box;
  };

  /** Plain configs header with create button, returns { el, refresh }. */
  R.configs = (host, opts = {}) => {
    const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px' } });
    const bar = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } },
      h('span', { style: { flex: '1', color: 'var(--faint)', fontSize: '11px' }, text: 'ЛКМ — загрузить · ⋯ — меню конфига' }),
      h('button', { class: 'btn on', type: 'button', style: { height: '26px', padding: '0 10px' } }, '+ Создать конфиг'));
    const listBox = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
    const paint = () => { listBox.replaceChildren(LW.cfgList(host, { folderFilter: opts.folderFilter || 'ALL', onChanged: paint })); };
    bar.lastChild.addEventListener('click', () => LW.newCfgModal(host, () => { paint(); opts.onChange && opts.onChange(); }));
    paint();
    box.append(bar, listBox);
    box.refresh = paint;
    return box;
  };

  /** Accounts block with add button. */
  R.accounts = (host, opts = {}) => {
    const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '8px' } });
    const bar = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } },
      h('span', { style: { flex: '1', color: 'var(--faint)', fontSize: '11px' }, text: 'ЛКМ — войти · ПКМ — меню' }),
      h('button', { class: 'btn', type: 'button', style: { height: '26px', padding: '0 10px' } }, '+ Добавить'));
    const listBox = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px', maxWidth: opts.maxWidth || '620px' } });
    const paint = () => {
      listBox.replaceChildren(...LW.acc.list().map(a => LW.accRow(host, a, () => { paint(); opts.onChange && opts.onChange(); })));
    };
    bar.lastChild.addEventListener('click', () => LW.newAccModal(host, () => paint()));
    paint();
    box.append(bar, listBox);
    box.refresh = paint;
    return box;
  };

  /** Client material settings + binds column. */
  R.clientSettings = (host, opts = {}) => {
    const m = LW.clientModule();
    const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '6px' } });
    box.append(
      h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px' } }, h('span', { class: 'ic', style: { color: 'var(--accent)' } }), h('b', { style: { fontWeight: '500', fontSize: '13px' }, text: 'Материал интерфейса' })),
      h('div', { style: { color: 'var(--faint)', fontSize: '11px' }, text: 'Общий материал меню и HUD: жидкое стекло или размытие.' }));
    if (m) box.append(W2(m, host, opts));
    return box;
  };
  function W2(m, host, opts) {
    const el = h('div', { class: 'settings' });
    (opts.limit ? m.settings.slice(0, opts.limit) : m.settings).forEach(s => el.append(window.Core.W.settingRow(m, s, opts)));
    return el;
  }

  /** View switcher chips (used by the "what the screen is for" bar). */
  const STORE = { page: '?', lastModule: 'Trajectories', lastConfig: 'Основной' };
  R.store = STORE;

  /**
   * "Different purpose" switcher: один и тот же лаяут умеет работать как разные экраны.
   * Modes: 'modules' | 'configs' | 'themes' | 'accounts' | 'settings' | 'binds' | 'visuals'
   */
  R.pages = (host, mountPage, opts = {}) => {
    const MODES = [['modules', 'Модули'], ['visuals', 'Визуалы'], ['configs', 'Конфиги'], ['themes', 'Темы'], ['accounts', 'Аккаунты'], ['settings', 'Настройки'], ['binds', 'Бинды']];
    const state = { page: 'modules' };
    const bar = h('div', { style: { display: 'flex', alignItems: 'center', gap: '4px' } });
    const boxEl = h('div', { style: { display: 'flex', flexDirection: 'column', minHeight: '0', flex: '1' } });
    const paintBar = () => {
      bar.replaceChildren();
      MODES.forEach(([id, label]) => {
        const b = h('button', { class: 'chip' + (state.page === id ? ' on' : ''), type: 'button', text: label, style: { height: '26px', fontSize: '11px' } });
        b.addEventListener('click', () => { state.page = id; R.store.page = id; paintBar(); render(); });
        bar.append(b);
      });
    };
    const render = () => { boxEl.replaceChildren(mountPage(state.page)); };
    paintBar(); render();
    const el = h('div', { style: { display: 'contents' } });
    return {
      bar, el: boxEl,
      root: (wrapEl) => { wrapEl.append(bar, boxEl); return wrapEl; },
      refresh: () => { paintBar(); render(); },
      state,
    };
  };

  /** A tabbed "разделы" modal: configs / themes / accounts / settings / binds in a compact dialog. */
  R.pagesModal = (host, startPage = 'configs') => {
    const { h } = window.Core;
    let page = startPage;
    const TABS = [['configs', 'Конфиги'], ['themes', 'Темы'], ['accounts', 'Аккаунты'], ['settings', 'Настройки'], ['binds', 'Бинды']];
    const tabs = h('div', { style: { display: 'flex', gap: '4px', marginBottom: '10px' } });
    const body = h('div', { style: { minHeight: '260px', maxHeight: '360px', overflowY: 'auto' } });
    body.classList.add('scroll');
    const paint = () => {
      tabs.replaceChildren();
      TABS.forEach(([id, label]) => {
        const b = h('button', { class: 'chip' + (id === page ? ' on' : ''), type: 'button', text: label });
        b.addEventListener('click', () => { page = id; paint(); });
        tabs.append(b);
      });
      const content = R.pageContent(host, page, { cols: 4, h: '40px' });
      body.replaceChildren(content || h('div', { style: { color: 'var(--faint)', fontSize: '12px' }, text: 'Раздел пуст.' }));
    };
    paint();
    host.modal({ title: 'Разделы', width: 460, body: h('div', {}, tabs, body) });
  };

  /** Build content for each page id (module settings, configs, themes, accounts, settings, binds). */
  R.pageContent = (host, page, opts = {}) => {
    const { h, D, W, iconEl } = window.Core;
    if (page === 'configs') return R.configs(host, opts);
    if (page === 'themes') return R.themeGrid(host, Object.assign({ cols: 5, h: '44px' }, opts));
    if (page === 'accounts') return R.accounts(host, opts);
    if (page === 'settings') return R.clientSettings(host, opts);
    if (page === 'binds') {
      const box = h('div', { style: { display: 'flex', flexDirection: 'column', gap: '2px' } });
      D.modules.filter(m => window.Core.getBind(m) || opts.all).forEach(m => {
        const row = h('div', { style: { display: 'flex', alignItems: 'center', gap: '8px', height: '30px', padding: '0 4px', cursor: 'pointer' } },
          h('span', { class: 'ellipsis', style: { flex: '1', fontSize: '12px' }, text: m.name }), W.keycap(window.Core.getBind(m)));
        row.addEventListener('click', () => window.Core.captureBind(m, host, () => { row.replaceWith(row.cloneNode(true)); }));
        box.append(row);
      });
      if (!D.modules.some(m => window.Core.getBind(m))) box.append(h('div', { style: { padding: '16px 4px', color: 'var(--faint)', fontSize: '12px' }, text: 'Биндов пока нет.' }));
      return box;
    }
    return null;
  };
})();
